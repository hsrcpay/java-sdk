package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import org.junit.jupiter.api.Test;

/** Key checks, settings checks and what the clients print. */
class ClientTest {
  @Test
  void secretClientNeedsASecretKey() {
    assertTrue(HsrcpayClient.create("sk_test_abc").isTestMode());
    assertFalse(HsrcpayClient.create("sk_live_abc").isTestMode());
    assertEquals(
        "invalid arguments: HsrcpayClient needs a secret key (sk_...). This is a publishable key.",
        assertThrows(HsrcpayValidationException.class, () -> HsrcpayClient.create("pk_test_abc"))
            .getMessage());
    assertThrows(HsrcpayValidationException.class, () -> HsrcpayClient.create("nonsense"));
    assertThrows(HsrcpayValidationException.class, () -> HsrcpayClient.create(""));
    assertThrows(HsrcpayValidationException.class, () -> HsrcpayClient.create(null));
    assertThrows(HsrcpayValidationException.class, () -> HsrcpayClient.create("sk_test_a b"));
  }

  @Test
  void publicClientRefusesASecretKey() {
    assertTrue(HsrcpayPublicClient.create("pk_test_abc").isTestMode());
    HsrcpayValidationException error =
        assertThrows(
            HsrcpayValidationException.class, () -> HsrcpayPublicClient.create("sk_test_abc"));
    assertTrue(error.getMessage().contains("Never use a secret key"));
  }

  @Test
  void keysAreTrimmedAndFoundAfterAPrefix() {
    assertTrue(HsrcpayClient.create("  sk_test_abc \n").isTestMode());
    assertTrue(HsrcpayClient.create("acct1_sk_test_abc").isTestMode());
    assertThrows(
        HsrcpayValidationException.class,
        () -> HsrcpayClient.create("x".repeat(40) + "sk_test_abc"),
        "the prefix must be in the first 32 characters");
  }

  @Test
  void accessTokenClientsAcceptAnyToken() {
    HsrcpayClient client = HsrcpayClient.withAccessToken("eyJhbGciOi.payload.sig").build();
    assertFalse(client.isTestMode());
    assertThrows(
        HsrcpayValidationException.class, () -> HsrcpayClient.withAccessToken(" ").build());
  }

  @Test
  void neverPrintsTheKey() {
    String key = "sk_test_51SuperSecretValue";
    HsrcpayClient client = HsrcpayClient.create(key);
    assertFalse(client.toString().contains("SuperSecret"), client.toString());
    assertTrue(client.toString().contains("sk_test_***"));
    assertFalse(HsrcpayClient.builder(key).toString().contains("SuperSecret"));
    assertTrue(HsrcpayPublicClient.create("pk_live_xyz").toString().contains("pk_live_***"));
  }

  @Test
  void normalizesTheBaseUrl() {
    assertEquals("https://api.hsrcpay.com", HsrcpayClient.create("sk_test_a").baseUrl());
    assertEquals(
        "http://localhost:8080",
        HsrcpayClient.builder("sk_test_a").baseUrl(" http://localhost:8080/ ").build().baseUrl());
    for (String bad :
        new String[] {"api.hsrcpay.com", "ftp://x.com", "https://x.com?a=1", "https://x.com#f"}) {
      assertThrows(
          HsrcpayValidationException.class,
          () -> HsrcpayClient.builder("sk_test_a").baseUrl(bad).build(),
          bad);
    }
  }

  @Test
  void checksTheSettings() {
    assertThrows(
        HsrcpayValidationException.class,
        () -> HsrcpayClient.builder("sk_test_a").timeout(Duration.ZERO).build());
    assertThrows(
        HsrcpayValidationException.class,
        () -> HsrcpayClient.builder("sk_test_a").maxRetries(-1).build());
    assertThrows(
        HsrcpayValidationException.class,
        () -> HsrcpayClient.builder("sk_test_a").retryDelay(Duration.ofMillis(-1)).build());
  }

  @Test
  void callsPrintOnlyTheRoute() {
    String text =
        HsrcpayClient.create("sk_test_a")
            .customers()
            .create(com.hsrcpay.param.CreateCustomer.builder("Secret Name").build())
            .toString();
    assertFalse(text.contains("Secret Name"), text);
    assertTrue(text.contains("/v1/customers"), text);
  }
}
