package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.fasterxml.jackson.databind.JsonNode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Test;

class WebhookTest {
  private static final String SECRET = "whsec_test_secret";
  private static final String BODY = "{\"id\":\"evt_1\"}";
  // HMAC-SHA256 of BODY with SECRET, computed independently.
  private static final String SIGNATURE =
      "sha256=380777b35ab0a07f6c5ec65d240df1a0e04d61340568bddfa3a80372e9e24baf";

  private static String sign(String body) throws Exception {
    Mac mac = Mac.getInstance("HmacSHA256");
    mac.init(new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
    StringBuilder hex = new StringBuilder("sha256=");
    for (byte b : mac.doFinal(body.getBytes(StandardCharsets.UTF_8))) {
      hex.append(String.format("%02x", b));
    }
    return hex.toString();
  }

  private static void refused(String body, String signature, String secret) {
    WebhookSignatureException error =
        assertThrows(
            WebhookSignatureException.class,
            () -> Webhook.verifySignature(body, signature, secret));
    assertEquals(ErrorKind.WEBHOOK_SIGNATURE, ErrorKind.of(error));
  }

  @Test
  void acceptsTheApiSignature() {
    Webhook.verifySignature(BODY, SIGNATURE, SECRET);
    Webhook.verifySignature(BODY, SIGNATURE, List.of("whsec_old", SECRET));
    assertEquals(SIGNATURE, Webhook.signature(Map.of("x-hsrcpay-signature", List.of(SIGNATURE))));
  }

  @Test
  void rejectsEverythingElse() {
    refused(BODY, null, SECRET);
    refused(BODY, "", SECRET);
    refused(BODY, SIGNATURE.substring(7), SECRET);
    refused(BODY, SIGNATURE.toUpperCase(), SECRET);
    refused(BODY, SIGNATURE.substring(0, 20), SECRET);
    refused(BODY + " ", SIGNATURE, SECRET);
    refused(BODY, SIGNATURE, SECRET + "x");
    refused(BODY, "sha256=zz", SECRET);
    refused(BODY, SIGNATURE, "");
  }

  @Test
  void checksTheAgeOfATimestampedSignature() throws Exception {
    long at = 1_780_000_000L;
    String signature = "t=" + at + ",v1=" + sign(at + "." + BODY).substring(7);
    Webhook.verifySignature(BODY, signature, List.of(SECRET), 300, at + 299);
    assertThrows(
        WebhookSignatureException.class,
        () -> Webhook.verifySignature(BODY, signature, List.of(SECRET), 300, at + 301));
  }

  @Test
  void constructsTheEvent() throws Exception {
    String body =
        "{\"id\":\"evt_1\",\"event\":\"payment.succeeded\",\"data\":{\"object\":{\"amount\":2500}}}";
    JsonNode event = Webhook.constructEvent(body, sign(body), SECRET);
    assertEquals("payment.succeeded", event.path("event").asText());
    assertEquals(2500, event.at("/data/object/amount").asInt());
  }

  @Test
  void constructEventChecksTheSignatureFirst() throws Exception {
    assertThrows(
        WebhookSignatureException.class, () -> Webhook.constructEvent(BODY, "sha256=00", SECRET));
    String text = sign("no json");
    assertThrows(HsrcpayException.class, () -> Webhook.constructEvent("no json", text, SECRET));
  }
}
