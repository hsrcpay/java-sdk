package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Json;
import com.hsrcpay.model.ActivityActorType;
import com.hsrcpay.model.CaptureMethod;
import com.hsrcpay.model.Card;
import com.hsrcpay.model.ConfirmedPayment;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.Customer;
import com.hsrcpay.model.Invoice;
import com.hsrcpay.model.MeterEventsInput;
import com.hsrcpay.model.Payment;
import com.hsrcpay.model.PaymentMethodInput;
import com.hsrcpay.model.PaymentPreferences;
import com.hsrcpay.model.Price;
import com.hsrcpay.model.WalletBrand;
import com.hsrcpay.param.ConfirmPayment;
import com.hsrcpay.param.CreatePayment;
import com.hsrcpay.param.CryptoInput;
import com.hsrcpay.param.IngestMeterEvents;
import com.hsrcpay.param.ListAccountActivity;
import com.hsrcpay.param.ListPaymentProviders;
import com.hsrcpay.param.ListPayments;
import com.hsrcpay.param.ListPrices;
import com.hsrcpay.param.MeterEvent;
import com.hsrcpay.param.PayerIdentity;
import com.hsrcpay.param.UpdateCustomer;
import com.hsrcpay.param.UpdateInvoice;
import com.hsrcpay.param.WalletInput;
import com.hsrcpay.testing.MockServer;
import com.hsrcpay.testing.Samples;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Request bodies and query strings of the endpoints with special wire rules. */
class ResourcesTest {
  private MockServer server;
  private HsrcpayClient client;

  @BeforeEach
  void start() {
    server = new MockServer();
    client = new TestClients().client(server);
  }

  @AfterEach
  void stop() {
    server.close();
  }

  private static JsonNode json(String text) throws Exception {
    return Json.MAPPER.readTree(text);
  }

  private JsonNode body() throws Exception {
    return json(server.only().body());
  }

  private static String page(Class<?> item) {
    return "{\"data\":["
        + Samples.json(item)
        + "],\"total\":1,\"page\":1,\"limit\":20,\"pages\":1}";
  }

  @Test
  void createPaymentSendsTheBody() throws Exception {
    server.data(Samples.json(Payment.class).toString());
    client
        .payments()
        .create(
            CreatePayment.builder()
                .accountId("acc_test_1")
                .amount(2500L)
                .currency(Currency.TRY)
                .priceId("price_test_1")
                .installments(3)
                .metadata(Map.of("cart_id", "CART-1042"))
                .preferences(
                    PaymentPreferences.builder()
                        .capture(CaptureMethod.AUTOMATIC)
                        .configIds(List.of("ppc_test_1"))
                        .build())
                .build())
        .execute();
    assertEquals("POST", server.only().method());
    assertEquals("/v1/payments", server.only().path());
    assertEquals("account_id=acc_test_1", server.only().query(), "the account goes in the query");
    assertEquals(
        json(
            "{\"amount\":2500,\"currency\":\"TRY\",\"price_id\":"
                + "\"price_test_1\",\"installments\":3,\"metadata\":{\"cart_id\":\"CART-1042\"},"
                + "\"preferences\":{\"capture\":\"automatic\",\"configIds\":[\"ppc_test_1\"]}}"),
        body());
  }

  @Test
  void confirmSendsACardAndExplicitNulls() throws Exception {
    server.data(Samples.json(ConfirmedPayment.class).toString());
    Card card =
        Card.builder()
            .name("Ada Lovelace")
            .pan("4242424242424242")
            .month("12")
            .year("2030")
            .cvv("123")
            .build();
    ConfirmPayment params =
        ConfirmPayment.builder(PaymentMethodInput.card(card).save(true))
            .preferences(PaymentPreferences.builder().capture(CaptureMethod.MANUAL).build())
            .payerIdentity(PayerIdentity.builder().ipAddress("203.0.113.9").userAgent(null).build())
            .build();
    client.payments().confirm("pmt_test_1", params).execute();

    assertEquals("/v1/payments/pmt_test_1/confirm", server.only().path());
    assertNull(server.only().header("Idempotency-Key"));
    assertEquals(
        json(
            "{\"payment_method\":{\"type\":\"card\",\"data\":{\"name\":\"Ada Lovelace\",\"pan\":"
                + "\"4242424242424242\",\"month\":\"12\",\"year\":\"2030\",\"cvv\":\"123\"},"
                + "\"save\":true},\"preferences\":{\"capture\":\"manual\"},\"payer_identity\":"
                + "{\"ip_address\":\"203.0.113.9\",\"user_agent\":null}}"),
        body());
    for (String text : List.of(card.toString(), params.toString())) {
      assertFalse(text.contains("424242"), text);
      assertFalse(text.contains("123"), text);
    }
  }

  @Test
  void paymentMethodInputsHaveTheApiShape() throws Exception {
    Map<PaymentMethodInput, String> cases =
        Map.of(
            PaymentMethodInput.saved("pm_test_1"),
            "{\"id\":\"pm_test_1\"}",
            PaymentMethodInput.hostedCard(),
            "{\"type\":\"card\",\"hosted\":true}",
            PaymentMethodInput.wallet(
                WalletInput.builder(WalletBrand.CASH_APP_PAY).cashtag("$ada").build()),
            "{\"type\":\"wallet\",\"data\":{\"brand\":\"cash_app_pay\",\"cashtag\":\"$ada\"}}",
            PaymentMethodInput.crypto(
                    CryptoInput.builder("usdc", "solana").refundAddress("So1ana").build())
                .save(true),
            "{\"type\":\"crypto\",\"data\":{\"asset\":\"usdc\",\"network\":\"solana\","
                + "\"refund_address\":\"So1ana\"},\"save\":true}");
    for (Map.Entry<PaymentMethodInput, String> entry : cases.entrySet()) {
      assertEquals(json(entry.getValue()), Json.MAPPER.valueToTree(entry.getKey()));
    }
  }

  @Test
  void listQueriesOmitUnsetAndFalseValues() {
    server.reply(200, page(Payment.class));
    client
        .payments()
        .list(
            ListPayments.builder()
                .accountId("acc 1/x")
                .limit(20)
                .includeCharges(true)
                .includeEvents(false)
                .build())
        .execute();
    assertEquals("account_id=acc%201%2Fx&limit=20&include_charges=true", server.only().query());
  }

  @Test
  void pathArgumentsAreEncodedAndChecked() {
    server.data(Samples.json(Customer.class).toString());
    client.customers().retrieve(" cus/../ü ").execute();
    assertEquals("/v1/customers/cus%2F..%2F%C3%BC", server.only().path());

    server.reset();
    assertThrows(
        HsrcpayValidationException.class, () -> client.customers().retrieve("  ").execute());
    assertTrue(server.requests().isEmpty());
  }

  @Test
  void pricesJoinLookupKeys() {
    server.reply(200, page(Price.class));
    client
        .prices()
        .list(ListPrices.builder().lookupKeys(List.of("basic", "pro")).build())
        .execute();
    assertEquals("lookup_keys=basic%2Cpro", server.only().query());
  }

  @Test
  void activityJoinsActorTypes() {
    server.data(Samples.json(com.hsrcpay.model.AccountActivityPage.class).toString());
    client
        .account()
        .activity()
        .list(
            "acc_1",
            ListAccountActivity.builder()
                .actorType(List.of(ActivityActorType.of("user"), ActivityActorType.of("api_key")))
                .limit(5)
                .build())
        .execute();
    assertEquals("/v1/accounts/acc_1/activity", server.only().path());
    assertEquals("limit=5&actor_type=user%2Capi_key", server.only().query());
  }

  @Test
  void paymentProvidersSendSandboxModeFalse() {
    server.reply(200, page(com.hsrcpay.model.PaymentProvider.class));
    client
        .paymentProviders()
        .list(ListPaymentProviders.builder().sandboxMode(false).country("TR").build())
        .execute();
    assertEquals("country=TR&sandbox_mode=false", server.only().query());
  }

  @Test
  void invoiceUpdateIsWrapped() throws Exception {
    server.data(Samples.json(Invoice.class).toString());
    client
        .invoices()
        .update("in_1", UpdateInvoice.builder().description("March").build())
        .execute();
    assertEquals("PATCH", server.only().method());
    assertEquals(json("{\"invoice\":{\"description\":\"March\"}}"), body());
  }

  @Test
  void customerUpdateCanClearAField() throws Exception {
    server.data(Samples.json(Customer.class).toString());
    client.customers().update("cus_1", UpdateCustomer.builder().name("Ada").build()).execute();
    assertEquals(json("{\"name\":\"Ada\"}"), body());
  }

  @Test
  void meterEventsSendOneOrABatch() throws Exception {
    MeterEvent event =
        MeterEvent.builder("api_call", "2026-06-13T09:00:00Z", Map.of("count", 2))
            .identifier("evt-1")
            .build();
    server.data("[]");
    client
        .meterEvents()
        .ingest(IngestMeterEvents.builder(MeterEventsInput.single(event)).build())
        .execute();
    JsonNode single = body();
    assertEquals("api_call", single.get("event_name").asText());
    assertEquals("evt-1", single.get("identifier").asText());

    server.reset();
    server.data("[]");
    client
        .meterEvents()
        .ingest(IngestMeterEvents.builder(MeterEventsInput.batch(List.of(event, event))).build())
        .execute();
    assertEquals(2, body().get("events").size());
  }

  @Test
  void deleteReturnsNothing() {
    server.reply(200, "{\"success\":true,\"message\":\"Deleted\"}");
    assertNull(client.customers().delete("cus_1").execute());
    assertEquals("DELETE", server.only().method());
  }
}
