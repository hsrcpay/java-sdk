package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Who initiates a payment with a saved method. */
public final class Reuse extends ApiEnum {
  /** The customer is present. */
  public static final Reuse CUSTOMER_INITIATED = new Reuse("customer_initiated");

  /** The merchant charges without the customer. */
  public static final Reuse MERCHANT_INITIATED = new Reuse("merchant_initiated");

  private static final List<Reuse> KNOWN = List.of(CUSTOMER_INITIATED, MERCHANT_INITIATED);

  private Reuse(String value) {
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
  public static Reuse of(String value) {
    for (Reuse known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new Reuse(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<Reuse> values() {
    return KNOWN;
  }
}
