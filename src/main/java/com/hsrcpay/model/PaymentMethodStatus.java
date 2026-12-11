package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Whether a payment method can be used. */
public final class PaymentMethodStatus extends ApiEnum {
  /** Can be used. */
  public static final PaymentMethodStatus ACTIVE = new PaymentMethodStatus("ACTIVE");

  /** Can no longer be used. */
  public static final PaymentMethodStatus INACTIVE = new PaymentMethodStatus("INACTIVE");

  private static final List<PaymentMethodStatus> KNOWN = List.of(ACTIVE, INACTIVE);

  private PaymentMethodStatus(String value) {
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
  public static PaymentMethodStatus of(String value) {
    for (PaymentMethodStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PaymentMethodStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PaymentMethodStatus> values() {
    return KNOWN;
  }
}
