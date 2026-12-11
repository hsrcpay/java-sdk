package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Environment a provider runs in. */
public final class ProviderEnvironment extends ApiEnum {
  /** Live payments. */
  public static final ProviderEnvironment PRODUCTION = new ProviderEnvironment("production");

  /** Test payments. */
  public static final ProviderEnvironment SANDBOX = new ProviderEnvironment("sandbox");

  private static final List<ProviderEnvironment> KNOWN = List.of(PRODUCTION, SANDBOX);

  private ProviderEnvironment(String value) {
    super(value);
  }

  /**
   * The constant for {@code value}, or a new instance that keeps a value this version of the SDK
   * does not know yet.
   *
   * @param value the value as the API spells it
   * @return the matching constant, or an unknown value
   */
  @JsonCreator
  public static ProviderEnvironment of(String value) {
    for (ProviderEnvironment known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ProviderEnvironment(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ProviderEnvironment> values() {
    return KNOWN;
  }
}
