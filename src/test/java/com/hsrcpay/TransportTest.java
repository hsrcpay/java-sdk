package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hsrcpay.model.ConfirmedPayment;
import com.hsrcpay.model.PaymentMethodInput;
import com.hsrcpay.model.Refund;
import com.hsrcpay.param.ConfirmPayment;
import com.hsrcpay.param.CreateCustomer;
import com.hsrcpay.param.SavePolicy;
import com.hsrcpay.testing.MockServer;
import com.hsrcpay.testing.Samples;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Retries, headers, timeouts and error mapping, on the wire. */
class TransportTest {
  private static final String REFUND = Samples.json(Refund.class).toString();

  private MockServer server;
  private TestClients clients;

  @BeforeEach
  void start() {
    server = new MockServer();
    clients = new TestClients();
  }

  @AfterEach
  void stop() {
    server.close();
  }

  private static String error(String message, String code) {
    return "{\"success\":false,\"message\":\""
        + message
        + "\",\"error\":{\"message\":\""
        + message
        + "\",\"code\":4001,\"details\":{\"code\":\""
        + code
        + "\"}}}";
  }

  @Test
  void sendsTheStandardHeaders() {
    server.data(REFUND);
    clients.client(server).refunds().retrieve("re_test_1").execute();

    MockServer.Recorded request = server.only();
    assertEquals("GET", request.method());
    assertEquals("/v1/refunds/re_test_1", request.path());
    assertEquals("Bearer " + TestClients.SECRET_KEY, request.header("Authorization"));
    assertEquals("application/json", request.header("Accept"));
    assertEquals("hsrcpay-java/" + Version.SDK_VERSION, request.header("User-Agent"));
    assertNull(request.header("Content-Type"));
    assertNull(request.header("Idempotency-Key"));
  }

  @Test
  void retriesAGetOnRetryableStatusesWithBackoff() {
    server.reply(503, "{}").reply(429, "{}").data(REFUND);
    Refund refund =
        clients
            .builder(server)
            .retryDelay(Duration.ofMillis(100))
            .build()
            .refunds()
            .retrieve("re_1")
            .execute();

    assertNotNull(refund);
    assertEquals(3, server.requests().size());
    assertEquals(2, clients.sleeps.size());
    // retryDelay * 2^attempt plus up to one retryDelay of jitter
    assertTrue(clients.sleeps.get(0).compareTo(Duration.ofMillis(100)) >= 0);
    assertTrue(clients.sleeps.get(0).compareTo(Duration.ofMillis(200)) < 0);
    assertTrue(clients.sleeps.get(1).compareTo(Duration.ofMillis(200)) >= 0);
    assertTrue(clients.sleeps.get(1).compareTo(Duration.ofMillis(300)) < 0);
  }

  @Test
  void stopsAfterTheRetryBudget() {
    server.reply(502, "{}").reply(502, "{}").reply(502, "{}").reply(502, "{}");
    HsrcpayApiException error =
        assertThrows(
            HsrcpayApiException.class,
            () -> clients.client(server).refunds().retrieve("re_1").execute());

    assertEquals(502, error.status());
    assertEquals(ErrorKind.SERVER, error.kind());
    assertTrue(error.isRetryable());
    assertEquals(3, server.requests().size(), "first attempt plus the default 2 retries");
  }

  @Test
  void doesNotRetryOtherStatuses() {
    server.reply(500, error("boom", "internal")).data(REFUND);
    assertThrows(
        HsrcpayApiException.class,
        () -> clients.client(server).refunds().retrieve("re_1").execute());
    assertEquals(1, server.requests().size());
  }

  @Test
  void maxRetriesZeroTurnsRetriesOff() {
    server.reply(503, "{}").data(REFUND);
    assertThrows(
        HsrcpayApiException.class,
        () -> clients.builder(server).maxRetries(0).build().refunds().retrieve("re_1").execute());
    assertEquals(1, server.requests().size());
  }

  @Test
  void perCallMaxRetriesOverridesTheClient() {
    server.reply(503, "{}").reply(503, "{}").reply(503, "{}").reply(503, "{}").data(REFUND);
    clients.client(server).refunds().retrieve("re_1").maxRetries(4).execute();
    assertEquals(5, server.requests().size());
  }

  @Test
  void neverRetriesAPostWithoutAnIdempotentEndpoint() {
    server.reply(503, "{}").data(Samples.json(com.hsrcpay.model.Customer.class).toString());
    HsrcpayClient client = clients.client(server);
    assertThrows(
        HsrcpayApiException.class,
        () ->
            client
                .customers()
                .create(CreateCustomer.builder("Ada").build())
                .idempotencyKey("key-1")
                .execute());
    assertEquals(1, server.requests().size());
    assertEquals("key-1", server.only().header("Idempotency-Key"));
  }

  @Test
  void retriesConfirmOnlyWithAnIdempotencyKey() {
    String confirmed = Samples.json(ConfirmedPayment.class).toString();
    ConfirmPayment params = ConfirmPayment.builder(PaymentMethodInput.saved("pm_test_1")).build();
    HsrcpayClient client = clients.client(server);

    server.reply(503, "{}").data(confirmed);
    assertThrows(
        HsrcpayApiException.class, () -> client.payments().confirm("pmt_1", params).execute());
    assertEquals(1, server.requests().size());

    server.reset();
    server.reply(503, "{}").data(confirmed);
    ConfirmedPayment result =
        client.payments().confirm("pmt_1", params).idempotencyKey("confirm-pmt_1").execute();
    assertNotNull(result);
    List<MockServer.Recorded> requests = server.requests();
    assertEquals(2, requests.size());
    assertEquals("confirm-pmt_1", requests.get(0).header("Idempotency-Key"));
    assertEquals("confirm-pmt_1", requests.get(1).header("Idempotency-Key"));
    assertEquals(requests.get(0).body(), requests.get(1).body());
  }

  @Test
  void routingPolicySaveIsSentOnce() {
    server.reply(503, "{}");
    SavePolicy params = (SavePolicy) Samples.params(SavePolicy.class);
    assertThrows(
        HsrcpayApiException.class,
        () -> clients.client(server).routingPolicy().save(params).execute());
    assertEquals(1, server.requests().size());
    assertEquals("PUT", server.only().method());
  }

  @Test
  void honorsRetryAfter() {
    server.reply(429, "{}", Map.of("Retry-After", "2")).data(REFUND);
    clients.client(server).refunds().retrieve("re_1").execute();
    assertEquals(List.of(Duration.ofSeconds(2)), clients.sleeps);
  }

  @Test
  void returnsTheErrorWhenRetryAfterIsTooLong() {
    server.reply(429, error("slow down", "rate_limited"), Map.of("Retry-After", "30"));
    HsrcpayApiException error =
        assertThrows(
            HsrcpayApiException.class,
            () -> clients.client(server).refunds().retrieve("re_1").execute());
    assertEquals(1, server.requests().size());
    assertEquals(Duration.ofSeconds(30), error.retryAfter());
    assertEquals(ErrorKind.RATE_LIMITED, error.kind());
    assertTrue(clients.sleeps.isEmpty());
  }

  @Test
  void validatesTheIdempotencyKeyBeforeSending() {
    HsrcpayClient client = clients.client(server);
    assertThrows(
        HsrcpayValidationException.class,
        () -> client.refunds().retrieve("re_1").idempotencyKey("").execute());
    assertThrows(
        HsrcpayValidationException.class,
        () -> client.refunds().retrieve("re_1").idempotencyKey(" padded ").execute());
    assertThrows(
        HsrcpayValidationException.class,
        () -> client.refunds().retrieve("re_1").idempotencyKey("x".repeat(256)).execute());
    assertThrows(
        HsrcpayValidationException.class,
        () -> client.refunds().retrieve("re_1").idempotencyKey("tab\there").execute());
    assertTrue(server.requests().isEmpty());
  }

  @Test
  void timesOutEachAttempt() {
    server.replyAfter(Duration.ofSeconds(2), 200, "{\"data\":" + REFUND + "}");
    HsrcpayTimeoutException error =
        assertThrows(
            HsrcpayTimeoutException.class,
            () ->
                clients
                    .client(server)
                    .refunds()
                    .retrieve("re_1")
                    .timeout(Duration.ofMillis(200))
                    .maxRetries(0)
                    .execute());
    assertEquals(ErrorKind.TIMEOUT, error.kind());
    assertEquals(Duration.ofMillis(200), error.timeout());
    assertTrue(error.isRetryable());
  }

  @Test
  void retriesNetworkFailuresThenReportsThem() {
    String url = server.url();
    server.close();
    HsrcpayClient client =
        HsrcpayClient.builder(TestClients.SECRET_KEY)
            .baseUrl(url)
            .sleeper(clients.sleeps::add)
            .build();
    HsrcpayConnectionException error =
        assertThrows(
            HsrcpayConnectionException.class, () -> client.refunds().retrieve("re_1").execute());
    assertEquals(ErrorKind.NETWORK, error.kind());
    assertEquals(2, clients.sleeps.size());
  }

  @Test
  void capturesTheRequestId() {
    server.reply(
        404, error("Refund not found", "refund_not_found"), Map.of("x-request-id", "req_9"));
    HsrcpayApiException error =
        assertThrows(
            HsrcpayApiException.class,
            () -> clients.client(server).refunds().retrieve("re_1").execute());
    assertEquals("req_9", error.requestId());
    assertEquals(ErrorKind.NOT_FOUND, error.kind());
    assertFalse(error.isRetryable());
    assertEquals(
        "API error 404: Refund not found (refund_not_found) [request req_9]", error.getMessage());
  }

  @Test
  void reportsAResponseThatDoesNotMatch() {
    server.reply(200, "{\"success\":true}");
    HsrcpayResponseException error =
        assertThrows(
            HsrcpayResponseException.class,
            () -> clients.client(server).refunds().retrieve("re_1").execute());
    assertEquals(ErrorKind.RESPONSE_MISMATCH, error.kind());
  }

  @Test
  void executeAsyncReturnsTheResult() {
    server.data(REFUND);
    Refund refund = clients.client(server).refunds().retrieve("re_1").executeAsync().join();
    assertNotNull(refund);
  }

  @Test
  void executeAsyncRetries() {
    server.reply(503, "{}").data(REFUND);
    Refund refund =
        clients
            .builder(server)
            .retryDelay(Duration.ZERO)
            .build()
            .refunds()
            .retrieve("re_1")
            .executeAsync()
            .join();
    assertNotNull(refund);
    assertEquals(2, server.requests().size());
  }

  @Test
  void executeAsyncFailsWithTheApiError() {
    server.reply(401, error("Invalid API key", "invalid_api_key"));
    CompletionException wrapper =
        assertThrows(
            CompletionException.class,
            () -> clients.client(server).refunds().retrieve("re_1").executeAsync().join());
    HsrcpayApiException error = assertInstanceOf(HsrcpayApiException.class, wrapper.getCause());
    assertEquals(ErrorKind.AUTHENTICATION, error.kind());
  }

  @Test
  void executeAsyncFailsFastOnInvalidArguments() {
    CompletionException wrapper =
        assertThrows(
            CompletionException.class,
            () -> clients.client(server).refunds().retrieve(" ").executeAsync().join());
    assertInstanceOf(HsrcpayValidationException.class, wrapper.getCause());
    assertTrue(server.requests().isEmpty());
  }
}
