package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Whether a config takes payments. */
public final class PaymentProviderConfigStatus extends ApiEnum {
  /** Routing can use the config. */
  public static final PaymentProviderConfigStatus ACTIVE =
      new PaymentProviderConfigStatus("active");

  /** Routing skips the config. */
  public static final PaymentProviderConfigStatus DISABLED =
      new PaymentProviderConfigStatus("disabled");

  private static final List<PaymentProviderConfigStatus> KNOWN = List.of(ACTIVE, DISABLED);

  private PaymentProviderConfigStatus(String value) {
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
  public static PaymentProviderConfigStatus of(String value) {
    for (PaymentProviderConfigStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PaymentProviderConfigStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PaymentProviderConfigStatus> values() {
    return KNOWN;
  }
}
