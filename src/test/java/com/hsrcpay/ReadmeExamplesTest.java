package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hsrcpay.model.Card;
import com.hsrcpay.model.ConfirmedPayment;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.Customer;
import com.hsrcpay.model.Payment;
import com.hsrcpay.model.PaymentMethodInput;
import com.hsrcpay.param.ConfirmPayment;
import com.hsrcpay.param.CreatePayment;
import com.hsrcpay.param.ListCustomers;
import com.hsrcpay.testing.MockServer;
import com.hsrcpay.testing.Samples;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** The README examples, run against the mock server so they stay correct. */
class ReadmeExamplesTest {
  private MockServer server;

  @BeforeEach
  void start() {
    server = new MockServer();
  }

  @AfterEach
  void stop() {
    server.close();
  }

  @Test
  void quickStart() {
    server.data(Samples.json(Payment.class).toString());
    server.data(Samples.json(ConfirmedPayment.class).toString());
    HsrcpayClient client = HsrcpayClient.builder("sk_test_example").baseUrl(server.url()).build();

    Payment payment =
        client
            .payments()
            .create(CreatePayment.builder().amount(2500L).currency(Currency.USD).build())
            .execute();

    Card card =
        Card.builder()
            .name("Ada Lovelace")
            .pan("4242424242424242")
            .month("12")
            .year("2030")
            .cvv("123")
            .build();
    ConfirmedPayment confirmed =
        client
            .payments()
            .confirm(payment.id(), ConfirmPayment.builder(PaymentMethodInput.card(card)).build())
            .idempotencyKey("confirm-" + payment.id())
            .execute();

    assertEquals("s", confirmed.payment().id());
    assertEquals("confirm-s", server.last().header("Idempotency-Key"));
  }

  @Test
  void callsAndPages() {
    server.data(Samples.json(Payment.class).toString());
    server.reply(
        200,
        "{\"data\":["
            + Samples.json(Customer.class)
            + "],\"total\":1,\"page\":1,\"limit\":50,"
            + "\"pages\":1}");
    HsrcpayClient client =
        HsrcpayClient.builder("sk_test_example")
            .baseUrl(server.url())
            .timeout(Duration.ofSeconds(20))
            .maxRetries(3)
            .build();

    client.payments().retrieve("pmt_1").timeout(Duration.ofSeconds(5)).maxRetries(0).execute();
    Page<Customer> customers =
        client.customers().list(ListCustomers.builder().limit(50).build()).execute();
    assertEquals(1, customers.data().size());
    assertTrue(!customers.hasNext());
    assertEquals("limit=50", server.last().query());
  }
}
