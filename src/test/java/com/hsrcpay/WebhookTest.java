package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hsrcpay.model.WebhookEvent;
import java.nio.charset.StandardCharsets;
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

  @Test
  void acceptsTheApiSignature() {
    assertEquals("X-Hsrcpay-Signature", Webhook.SIGNATURE_HEADER);
    assertTrue(Webhook.verifySignature(BODY, SIGNATURE, SECRET));
    assertTrue(Webhook.verifySignature(BODY.getBytes(StandardCharsets.UTF_8), SIGNATURE, SECRET));
    assertTrue(Webhook.verifySignature(BODY, "  " + SIGNATURE + " ", SECRET));
  }

  @Test
  void rejectsEverythingElse() {
    assertFalse(Webhook.verifySignature(BODY, null, SECRET));
    assertFalse(Webhook.verifySignature(BODY, "", SECRET));
    assertFalse(Webhook.verifySignature(BODY, SIGNATURE.substring(7), SECRET), "no prefix");
    assertFalse(Webhook.verifySignature(BODY, SIGNATURE.toUpperCase(), SECRET), "uppercase hex");
    assertFalse(Webhook.verifySignature(BODY, SIGNATURE.substring(0, 20), SECRET), "truncated");
    assertFalse(Webhook.verifySignature(BODY + " ", SIGNATURE, SECRET), "body changed");
    assertFalse(Webhook.verifySignature(BODY, SIGNATURE, SECRET + "x"), "other secret");
    assertFalse(Webhook.verifySignature(BODY, "sha256=zz", SECRET), "not hex");
  }

  @Test
  void rejectsAnEmptySecret() {
    assertThrows(
        HsrcpayValidationException.class, () -> Webhook.verifySignature(BODY, SIGNATURE, ""));
  }

  @Test
  void constructsTheEvent() throws Exception {
    String body =
        "{\"id\":\"evt_1\",\"event\":\"payment.succeeded\",\"metadata\":{\"accountId\":\"acc_1\","
            + "\"subjectId\":\"pmt_1\",\"subjectType\":\"payment\"},\"createdAt\":"
            + "\"2026-06-13T09:09:18.120Z\",\"sandboxMode\":true,\"data\":{\"object\":{\"id\":"
            + "\"pmt_1\",\"amount\":2500}}}";
    WebhookEvent event = Webhook.constructEvent(body, sign(body), SECRET);
    assertEquals("evt_1", event.id());
    assertEquals("payment.succeeded", event.event());
    assertEquals("acc_1", event.metadata().accountId());
    assertTrue(event.sandboxMode());
    assertEquals(2500, event.data().object().get("amount").asInt());
  }

  @Test
  void constructEventChecksTheSignatureFirst() {
    WebhookSignatureException error =
        assertThrows(
            WebhookSignatureException.class,
            () -> Webhook.constructEvent(BODY, "sha256=00", SECRET));
    assertEquals(ErrorKind.WEBHOOK_SIGNATURE, error.kind());
  }

  @Test
  void constructEventRejectsABodyThatIsNotAnEvent() {
    assertThrows(
        HsrcpayResponseException.class, () -> Webhook.constructEvent(BODY, SIGNATURE, SECRET));
  }
}
