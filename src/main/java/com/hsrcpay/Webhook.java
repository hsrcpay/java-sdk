package com.hsrcpay;

import com.hsrcpay.internal.Json;
import com.hsrcpay.model.WebhookEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.jspecify.annotations.Nullable;

/**
 * Checks and reads webhook deliveries.
 *
 * <p>Every delivery carries {@value #SIGNATURE_HEADER}: {@code sha256=} followed by the lowercase
 * hex HMAC-SHA256 of the raw body, keyed with the webhook secret. Check it with {@link
 * #constructEvent} on the exact bytes you received, before any JSON parsing, then answer with a 2xx
 * status. The scheme has no timestamp, so it cannot limit replays: ignore an event whose {@code id}
 * you already handled.
 *
 * <pre>{@code
 * byte[] body = request.getInputStream().readAllBytes();
 * String header = request.getHeader(Webhook.SIGNATURE_HEADER);
 * WebhookEvent event = Webhook.constructEvent(body, header, secret);
 * }</pre>
 */
public final class Webhook {
  /** The header that carries the signature of every delivery. */
  public static final String SIGNATURE_HEADER = "X-Hsrcpay-Signature";

  private static final String SIGNATURE_PREFIX = "sha256=";

  private Webhook() {}

  /**
   * Checks the {@value #SIGNATURE_HEADER} value of a delivery against the raw body and the webhook
   * secret. The comparison runs in constant time.
   *
   * @param payload the body exactly as received: parsing and re-serializing the JSON changes the
   *     bytes
   * @param signature the header value, or {@code null} when it is missing
   * @param secret the raw signing secret of {@code webhooks().secret(...)}
   * @return {@code false} when the header is missing or does not match
   * @throws HsrcpayValidationException when {@code secret} is empty
   */
  public static boolean verifySignature(byte[] payload, @Nullable String signature, String secret) {
    if (secret == null || secret.isEmpty()) {
      throw new HsrcpayValidationException("the webhook secret is empty");
    }
    if (signature == null) {
      return false;
    }
    String value = signature.strip();
    if (!value.startsWith(SIGNATURE_PREFIX)) {
      return false;
    }
    byte[] expected = decodeLowercaseHex(value.substring(SIGNATURE_PREFIX.length()));
    if (expected == null) {
      return false;
    }
    byte[] actual;
    try {
      Mac mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
      actual = mac.doFinal(payload);
    } catch (NoSuchAlgorithmException | InvalidKeyException e) {
      throw new IllegalStateException("HmacSHA256 is not available", e);
    }
    return MessageDigest.isEqual(actual, expected);
  }

  /**
   * The {@code String} form of {@link #verifySignature(byte[], String, String)}; the body is read
   * as UTF-8.
   *
   * @param payload the body exactly as received
   * @param signature the header value, or {@code null}
   * @param secret the raw signing secret
   * @return {@code false} when the header is missing or does not match
   */
  public static boolean verifySignature(String payload, @Nullable String signature, String secret) {
    return verifySignature(payload.getBytes(StandardCharsets.UTF_8), signature, secret);
  }

  /**
   * Verifies the signature of a delivery, then parses its body.
   *
   * @param payload the body exactly as received
   * @param signature the header value, or {@code null}
   * @param secret the raw signing secret
   * @return the event
   * @throws WebhookSignatureException when the header is missing or does not match
   * @throws HsrcpayResponseException when the body is not an event envelope
   * @throws HsrcpayValidationException when {@code secret} is empty
   */
  public static WebhookEvent constructEvent(
      byte[] payload, @Nullable String signature, String secret) {
    if (!verifySignature(payload, signature, secret)) {
      throw new WebhookSignatureException();
    }
    try {
      return Json.MAPPER.readValue(payload, WebhookEvent.class);
    } catch (IOException e) {
      throw new HsrcpayResponseException("the webhook body is not an event: " + e.getMessage(), e);
    }
  }

  /**
   * The {@code String} form of {@link #constructEvent(byte[], String, String)}; the body is read as
   * UTF-8.
   *
   * @param payload the body exactly as received
   * @param signature the header value, or {@code null}
   * @param secret the raw signing secret
   * @return the event
   */
  public static WebhookEvent constructEvent(
      String payload, @Nullable String signature, String secret) {
    return constructEvent(payload.getBytes(StandardCharsets.UTF_8), signature, secret);
  }

  /** Decodes lowercase hex, as the API sends it. Anything else is {@code null}. */
  private static byte @Nullable [] decodeLowercaseHex(String hex) {
    if (hex.isEmpty() || hex.length() % 2 != 0) {
      return null;
    }
    byte[] out = new byte[hex.length() / 2];
    for (int i = 0; i < out.length; i++) {
      int high = nibble(hex.charAt(2 * i));
      int low = nibble(hex.charAt(2 * i + 1));
      if (high < 0 || low < 0) {
        return null;
      }
      out[i] = (byte) (high << 4 | low);
    }
    return out;
  }

  private static int nibble(char c) {
    if (c >= '0' && c <= '9') {
      return c - '0';
    }
    if (c >= 'a' && c <= 'f') {
      return c - 'a' + 10;
    }
    return -1;
  }
}
