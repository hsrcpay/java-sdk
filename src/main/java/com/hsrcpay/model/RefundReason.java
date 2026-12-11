package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Why a payment was refunded. */
public final class RefundReason extends ApiEnum {
  /** No specific reason. */
  public static final RefundReason DEFAULT = new RefundReason("DEFAULT");

  /** The customer asked for it. */
  public static final RefundReason CUSTOMER_REQUEST = new RefundReason("CUSTOMER_REQUEST");

  /** The goods went back into stock. */
  public static final RefundReason RESTOCK = new RefundReason("RESTOCK");

  /** The payment was fraudulent. */
  public static final RefundReason FRAUD = new RefundReason("FRAUD");

  /** Another reason, described in {@code reason_other}. */
  public static final RefundReason OTHER = new RefundReason("OTHER");

  private static final List<RefundReason> KNOWN =
      List.of(DEFAULT, CUSTOMER_REQUEST, RESTOCK, FRAUD, OTHER);

  private RefundReason(String value) {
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
  public static RefundReason of(String value) {
    for (RefundReason known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new RefundReason(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<RefundReason> values() {
    return KNOWN;
  }
}
