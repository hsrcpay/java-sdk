package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.hsrcpay.models.CardData;
import com.hsrcpay.models.ConfirmPaymentParams;
import com.hsrcpay.models.CreatePaymentParams;
import com.hsrcpay.models.Currency;
import com.hsrcpay.models.NewPaymentMethod;
import com.hsrcpay.models.NewPaymentMethodType;
import com.hsrcpay.models.Payment;
import com.hsrcpay.models.PaymentConfirmResult;
import com.hsrcpay.models.PaymentStatus;
import com.hsrcpay.testing.MockServer;
import org.junit.jupiter.api.Test;

/** The README quick start, run against the mock server so it stays correct. */
class ReadmeExamplesTest {
  @Test
  void quickStart() {
    try (MockServer server = new MockServer()) {
      server.data("{\"id\":\"pay_1\",\"status\":\"REQUIRES_PAYMENT_METHOD\"}");
      server.data("{\"payment\":{\"id\":\"pay_1\",\"status\":\"SUCCEEDED\"}}");
      HsrcpayClient client =
          HsrcpayClient.builder().apiKey("sk_test_example").baseUrl(server.url()).build();
      Payment payment =
          client
              .payments()
              .create(CreatePaymentParams.builder().amount(2500L).currency(Currency.USD).build());
      NewPaymentMethod card =
          NewPaymentMethod.builder()
              .type(NewPaymentMethodType.CARD)
              .data(
                  CardData.builder()
                      .name("Ada Lovelace")
                      .pan("4242424242424242")
                      .month("12")
                      .year("2030")
                      .cvv("123")
                      .build())
              .build();
      PaymentConfirmResult confirmed =
          client
              .payments()
              .confirm(
                  payment.id(),
                  ConfirmPaymentParams.builder().paymentMethod(card).build(),
                  RequestOptions.builder().idempotencyKey("confirm-" + payment.id()).build());
      assertEquals(PaymentStatus.SUCCEEDED, confirmed.payment().status());
      assertEquals("confirm-pay_1", server.last().header("Idempotency-Key"));
    }
  }
}
