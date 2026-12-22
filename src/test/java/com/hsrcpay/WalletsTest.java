package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hsrcpay.models.CreateWalletHoldParams;
import com.hsrcpay.models.CreditWalletParams;
import com.hsrcpay.models.Currency;
import com.hsrcpay.models.RefundPaymentParams;
import com.hsrcpay.models.UseCheckoutWalletParams;
import com.hsrcpay.models.Wallet;
import com.hsrcpay.models.WalletStatus;
import com.hsrcpay.testing.MockServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WalletsTest {
  private MockServer server;
  private HsrcpayClient client;

  @BeforeEach
  void start() {
    server = new MockServer();
    client = HsrcpayClient.builder().apiKey("sk_test_1").baseUrl(server.url()).build();
  }

  @AfterEach
  void stop() {
    server.close();
  }

  @Test
  void decodesAWallet() {
    server.data(
        "{\"id\":\"wal_1\",\"customer_id\":\"cus_1\",\"currency\":\"TRY\",\"name\":null,"
            + "\"status\":\"active\",\"balance\":\"5000\",\"available\":\"4000\",\"sequence\":3,"
            + "\"a_new_field\":1}");
    Wallet wallet = client.wallets().retrieve("wal_1");
    assertEquals(WalletStatus.of("active"), wallet.status());
    assertEquals(Currency.TRY, wallet.currency());
    assertEquals("4000", wallet.available());
    assertNull(wallet.name());
  }

  @Test
  void refusesAmountsThatAreNotPositive() {
    CreditWalletParams credit = CreditWalletParams.builder().amount(0L).idempotencyKey("k").build();
    CreateWalletHoldParams hold =
        CreateWalletHoldParams.builder().amount(-1L).idempotencyKey("k").build();
    RefundPaymentParams refund = RefundPaymentParams.builder().amount(0L).build();
    CreditWalletParams noKey = CreditWalletParams.builder().amount(100L).build();
    assertThrows(ValidationException.class, () -> client.wallets().credit("wal_1", credit));
    assertThrows(ValidationException.class, () -> client.wallets().holds().create("wal_1", hold));
    assertThrows(ValidationException.class, () -> client.payments().refund("pay_1", refund));
    assertThrows(ValidationException.class, () -> client.wallets().credit("wal_1", noKey));
    assertTrue(server.requests().isEmpty());
  }

  @Test
  void aPublicClientUsesASessionWallet() {
    HsrcpayPublicClient browser =
        HsrcpayPublicClient.builder().publishableKey("pk_test_1").baseUrl(server.url()).build();
    server.data("{\"id\":\"cs_1\"}").data("{\"id\":\"cs_1\"}");
    browser
        .checkoutSessions()
        .useWallet(
            "tok_1", UseCheckoutWalletParams.builder().walletId("wal_1").confirm(true).build());
    assertEquals("/v1/checkout-sessions/token/tok_1/wallet", server.last().path());
    assertEquals("{\"wallet_id\":\"wal_1\",\"confirm\":true}", server.last().body());
    browser
        .checkoutSessions()
        .useWallet("tok_1", UseCheckoutWalletParams.builder().walletId(null).build());
    assertEquals("{\"wallet_id\":null}", server.last().body());
  }
}
