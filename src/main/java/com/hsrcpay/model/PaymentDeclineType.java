package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Kind of the last payment decline. */
public final class PaymentDeclineType extends ApiEnum {
  /** Retryable: insufficient funds, issuer unavailable, timeouts. */
  public static final PaymentDeclineType SOFT = new PaymentDeclineType("soft");

  /** Not retryable with the same card: lost, stolen, closed or invalid card. */
  public static final PaymentDeclineType HARD = new PaymentDeclineType("hard");

  private static final List<PaymentDeclineType> KNOWN = List.of(SOFT, HARD);

  private PaymentDeclineType(String value) {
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
  public static PaymentDeclineType of(String value) {
    for (PaymentDeclineType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PaymentDeclineType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PaymentDeclineType> values() {
    return KNOWN;
  }
}
