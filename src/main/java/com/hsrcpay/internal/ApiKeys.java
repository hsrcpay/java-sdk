package com.hsrcpay.internal;

import com.hsrcpay.HsrcpayValidationException;
import com.hsrcpay.KeyKind;
import org.jspecify.annotations.Nullable;

/** Checks and masks API keys. Internal: not part of the public API. */
public final class ApiKeys {
  private ApiKeys() {}

  /**
   * Trims the key and checks that it is the kind of key the client needs.
   *
   * @param apiKey the key as given
   * @param expected the kind the client needs
   * @param client the client name, for the message
   * @return the trimmed key
   * @throws HsrcpayValidationException when the key is empty, malformed or of the other kind
   */
  public static String validate(@Nullable String apiKey, KeyKind expected, String client) {
    String key = checkToken(apiKey, "apiKey");
    KeyKind kind = KeyKind.detect(key);
    if (kind == expected) {
      return key;
    }
    if (expected == KeyKind.SECRET) {
      throw new HsrcpayValidationException(
          kind == KeyKind.PUBLISHABLE
              ? client + " needs a secret key (sk_...). This is a publishable key."
              : client + " needs a secret API key (sk_live_... or sk_test_...)");
    }
    throw new HsrcpayValidationException(
        kind == KeyKind.SECRET
            ? client
                + " needs a publishable key (pk_...). Never use a secret key (sk_...) in"
                + " client-side code."
            : client + " needs a publishable API key (pk_live_... or pk_test_...)");
  }

  /**
   * Trims a bearer credential and checks that it can travel in a header.
   *
   * @param token the credential as given
   * @param name the argument name, for the message
   * @return the trimmed credential
   * @throws HsrcpayValidationException when it is empty or holds characters a header cannot
   */
  public static String checkToken(@Nullable String token, String name) {
    String key = token == null ? "" : token.strip();
    if (key.isEmpty()) {
      throw new HsrcpayValidationException(name + " is required");
    }
    // The key travels in a header, so it must be printable ASCII without spaces.
    for (int i = 0; i < key.length(); i++) {
      char c = key.charAt(i);
      if (c <= 0x20 || c > 0x7e) {
        throw new HsrcpayValidationException(
            name + " contains characters that are not allowed in an API key");
      }
    }
    return key;
  }

  /**
   * The kind and mode of a key, never the key itself.
   *
   * @param apiKey the key
   * @return for example {@code sk_test_***}
   */
  public static String masked(String apiKey) {
    KeyKind kind = KeyKind.detect(apiKey);
    if (kind == null) {
      return "***";
    }
    String prefix = kind == KeyKind.SECRET ? "sk_" : "pk_";
    return prefix + (KeyKind.isTestKey(apiKey) ? "test" : "live") + "_***";
  }
}
