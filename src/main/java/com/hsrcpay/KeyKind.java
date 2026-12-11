package com.hsrcpay;

import org.jspecify.annotations.Nullable;

/** The two kinds of HSRCPay API key. */
public enum KeyKind {
  /** {@code sk_live_...} or {@code sk_test_...}: server side, the full account API. */
  SECRET,
  /** {@code pk_live_...} or {@code pk_test_...}: browsers and mobile apps, hosted checkout only. */
  PUBLISHABLE;

  /** The API recognises a key by {@code sk_} or {@code pk_} within its first 32 characters. */
  private static final int PREFIX_WINDOW = 32;

  /**
   * Detects the kind of an API key.
   *
   * @param apiKey the key
   * @return the kind, or {@code null} when the value is not an HSRCPay API key
   */
  public static @Nullable KeyKind detect(String apiKey) {
    int end = Math.min(apiKey.length(), PREFIX_WINDOW);
    String head = apiKey.substring(0, end);
    if (head.contains("sk_")) {
      return SECRET;
    }
    if (head.contains("pk_")) {
      return PUBLISHABLE;
    }
    return null;
  }

  /**
   * Whether a key selects the sandbox. Sandbox keys carry {@code _test_}; there is no separate host
   * or option.
   *
   * @param apiKey the key
   * @return whether the key works in the sandbox
   */
  public static boolean isTestKey(String apiKey) {
    return apiKey.contains("_test_");
  }
}
