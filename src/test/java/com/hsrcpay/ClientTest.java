package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hsrcpay.models.AccountRequirementListResult;
import com.hsrcpay.models.CardData;
import com.hsrcpay.models.CardLookupParams;
import com.hsrcpay.models.CreateCustomerParams;
import com.hsrcpay.models.Customer;
import com.hsrcpay.models.ListCustomersParams;
import com.hsrcpay.models.RetrievePaymentParams;
import com.hsrcpay.models.UpdateCustomerParams;
import com.hsrcpay.testing.MockServer;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Keys, headers, retries, timeouts, errors and pages, on the wire. */
class ClientTest {
  private static final String CUSTOMER = "{\"id\":\"cus_1\",\"name\":\"Ada\"}";

  private MockServer server;
  private HsrcpayClient client;

  @BeforeEach
  void start() {
    server = new MockServer();
    client = builder().build();
  }

  @AfterEach
  void stop() {
    server.close();
  }

  private HsrcpayClient.Builder builder() {
    return HsrcpayClient.builder()
        .apiKey("sk_test_123")
        .baseUrl(server.url())
        .retryDelay(Duration.ofMillis(1));
  }

  @Test
  void refusesTheWrongKey() {
    for (String key : List.of("", "  ", "pk_test_abc", "abc")) {
      assertThrows(ValidationException.class, () -> HsrcpayClient.builder().apiKey(key).build());
    }
    ValidationException error =
        assertThrows(
            ValidationException.class,
            () -> HsrcpayPublicClient.builder().publishableKey("sk_test_abc").build());
    assertTrue(error.getMessage().contains("Never use a secret key"), error.getMessage());
    assertFalse(error.getMessage().contains("sk_test_abc"));
    assertThrows(
        ValidationException.class, () -> HsrcpayClient.withAccessToken("sk_test_abc").build());
  }

  @Test
  void sendsTheStandardHeaders() {
    server.data(CUSTOMER);
    client
        .customers()
        .retrieve("a/b", null, RequestOptions.builder().header("X-Trace", "abc").build());
    MockServer.Recorded request = server.only();
    assertEquals("/v1/customers/a%2Fb", request.path());
    assertEquals("Bearer sk_test_123", request.header("Authorization"));
    assertEquals("hsrcpay-java/" + HttpTransport.VERSION, request.header("User-Agent"));
    assertEquals(HttpTransport.API_VERSION, request.header("Hsrcpay-Version"));
    assertEquals("abc", request.header("X-Trace"));
    assertNull(request.header("Content-Type"));
    assertNull(request.header("Idempotency-Key"));
  }

  @Test
  void anEmptyIdIsRefusedBeforeSending() {
    assertThrows(ValidationException.class, () -> client.customers().retrieve(" "));
    assertTrue(server.requests().isEmpty());
  }

  @Test
  void retriesReads() {
    server.reply(503, "{}").reply(429, "{}", Map.of("Retry-After", "0")).data(CUSTOMER);
    assertEquals("cus_1", client.customers().retrieve("cus_1").id());
    assertEquals(3, server.requests().size());
  }

  @Test
  void stopsAfterTheRetryBudget() {
    server.reply(502, "{}").reply(502, "{}").reply(502, "{}").reply(502, "{}");
    InternalServerException error =
        assertThrows(InternalServerException.class, () -> client.customers().retrieve("cus_1"));
    assertEquals(ErrorKind.SERVER, error.kind());
    assertTrue(ErrorKind.isRetryable(error));
    assertEquals(3, server.requests().size());
  }

  @Test
  void aLongRetryAfterIsReported() {
    server.reply(503, "{}", Map.of("Retry-After", "600"));
    ApiException error =
        assertThrows(ApiException.class, () -> client.customers().retrieve("cus_1"));
    assertEquals(Duration.ofMinutes(10), error.retryAfter().orElseThrow());
    assertEquals(1, server.requests().size());
  }

  @Test
  void aPostIsRetriedWithOneKey() {
    server.reply(503, "{}").data(CUSTOMER).data(CUSTOMER);
    CreateCustomerParams params = CreateCustomerParams.builder().name("Ada").build();
    client.customers().create(params);
    List<MockServer.Recorded> requests = server.requests();
    String key = requests.get(0).header("Idempotency-Key");
    assertTrue(key.startsWith("hsrc_"));
    assertEquals(key, requests.get(1).header("Idempotency-Key"));

    client.customers().create(params, RequestOptions.builder().idempotencyKey("k1").build());
    assertEquals("k1", server.last().header("Idempotency-Key"));
  }

  @Test
  void aPatchIsSentOnce() {
    server.reply(503, "{}");
    UpdateCustomerParams params = UpdateCustomerParams.builder().name("A").build();
    assertThrows(ApiException.class, () -> client.customers().update("cus_1", params));
    assertEquals(1, server.requests().size());
  }

  @Test
  void mapsAnApiError() {
    server.reply(
        409,
        "{\"success\":false,\"error\":{\"message\":\"Busy\",\"details\":{\"code\":\"customer_busy\"}}}",
        Map.of("X-Request-Id", "req_9"));
    ConflictException error =
        assertThrows(ConflictException.class, () -> client.customers().delete("cus_1"));
    assertEquals(409, error.status());
    assertEquals("customer_busy", error.errorCode().orElseThrow());
    assertEquals("req_9", error.requestId().orElseThrow());
    assertFalse(ErrorKind.isRetryable(error));
  }

  @Test
  void timesOutEachAttempt() {
    server.replyAfter(Duration.ofSeconds(2), 200, "{}");
    RequestOptions options =
        RequestOptions.builder().timeout(Duration.ofMillis(100)).maxRetries(0).build();
    TimeoutException error =
        assertThrows(
            TimeoutException.class, () -> client.customers().retrieve("cus_1", null, options));
    assertEquals(ErrorKind.TIMEOUT, ErrorKind.of(error));
  }

  @Test
  void reportsNetworkFailures() {
    server.close();
    ConnectionException error =
        assertThrows(ConnectionException.class, () -> client.customers().retrieve("cus_1"));
    assertEquals(ErrorKind.NETWORK, ErrorKind.of(error));
  }

  @Test
  void walksEveryPage() {
    server.reply(
        200,
        "{\"data\":[{\"id\":\"c1\"},{\"id\":\"c2\"}],\"total\":3,\"page\":1,\"limit\":2,\"pages\":2}");
    server.reply(
        200, "{\"data\":[{\"id\":\"c3\"}],\"total\":3,\"page\":2,\"limit\":2,\"pages\":2}");
    List<String> ids = new ArrayList<>();
    for (Customer customer :
        client.customers().list(ListCustomersParams.builder().limit(2.0).build())) {
      ids.add(customer.id());
    }
    assertEquals(List.of("c1", "c2", "c3"), ids);
    assertTrue(server.last().query().contains("page=2"));
  }

  @Test
  void givesTheResponse() {
    server.reply(200, "{\"data\":" + CUSTOMER + "}", Map.of("X-Request-Id", "req_1"));
    AtomicReference<ResponseInfo> info = new AtomicReference<>();
    client
        .customers()
        .retrieve("cus_1", null, RequestOptions.builder().onResponse(info::set).build());
    assertEquals("req_1", info.get().requestId());
  }

  @Test
  void aFalseFlagIsSent() {
    server.data("{\"id\":\"pay_1\"}");
    client
        .payments()
        .retrieve("pay_1", RetrievePaymentParams.builder().includeCharges(false).build());
    assertEquals("include_charges=false", server.only().query());
  }

  @Test
  void aNullClearsACustomerField() {
    server.data(CUSTOMER);
    client.customers().update("cus_1", UpdateCustomerParams.builder().phone(null).build());
    assertEquals("{\"phone\":null}", server.only().body());
  }

  @Test
  void aFullCardNumberIsRefusedWithoutRepeatingIt() {
    CardLookupParams params = CardLookupParams.builder().bin("4242424242424242").build();
    ValidationException error =
        assertThrows(ValidationException.class, () -> client.payments().lookupCard(params));
    assertTrue(error.getMessage().contains("bin: must match"), error.getMessage());
    assertFalse(error.toString().contains("4242"), error.toString());
    assertTrue(server.requests().isEmpty());
  }

  @Test
  void readsTheRequirementsOfAnAccount() {
    String fields =
        "\"id\":\"req_1\",\"account_id\":\"acc_1\",\"kind\":\"company_documents\",\"kyc\":true,"
            + "\"subject\":{\"type\":\"account\",\"id\":\"acc_1\"},\"asks\":[\"registration\"],"
            + "\"effects\":[{\"id\":\"eff_1\",\"stop\":\"payments.create\",\"when\":null,"
            + "\"from\":\"2026-07-13T09:09:18.120Z\",\"in_force\":false}],\"status\":\"open\"";
    server.data("[{" + fields + ",\"can_submit\":true}]");
    server.data(
        "{"
            + fields
            + ",\"can_submit\":true,\"documents\":[{\"id\":\"doc_1\",\"size_bytes\":42}]}");
    server.data("{" + fields.replace("open", "pending_review") + "}");

    AccountRequirementsService requirements = client.account().requirements();
    AccountRequirementListResult listed = requirements.list("acc_1").get(0);
    assertEquals("company_documents", listed.kind());
    assertEquals("payments.create", listed.effects().get(0).stop());
    assertTrue(listed.canSubmit());
    assertEquals(42, requirements.retrieve("acc_1", "req_1").documents().get(0).sizeBytes());
    assertEquals("pending_review", requirements.submit("acc_1", "req_1").status());
    assertTrue(server.last().header("Idempotency-Key").startsWith("hsrc_"));
  }

  @Test
  void paramsDoNotPrintTheirValues() {
    CardData card = CardData.builder().name("Ada").pan("4242424242424242").cvv("123").build();
    assertEquals("CardData[name, pan, cvv]", card.toString());
  }
}
