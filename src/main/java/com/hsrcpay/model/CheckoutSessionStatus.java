package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Lifecycle of a checkout session. */
public final class CheckoutSessionStatus extends ApiEnum {
  /** Waiting for the payer. */
  public static final CheckoutSessionStatus PENDING = new CheckoutSessionStatus("PENDING");

  /** Prepared: a payment is being confirmed. */
  public static final CheckoutSessionStatus PROCESSING = new CheckoutSessionStatus("PROCESSING");

  /** Paid. */
  public static final CheckoutSessionStatus COMPLETED = new CheckoutSessionStatus("COMPLETED");

  /** Ran out of time. */
  public static final CheckoutSessionStatus EXPIRED = new CheckoutSessionStatus("EXPIRED");

  /** Cancelled. */
  public static final CheckoutSessionStatus CANCELLED = new CheckoutSessionStatus("CANCELLED");

  /** The payment failed. */
  public static final CheckoutSessionStatus FAILED = new CheckoutSessionStatus("FAILED");

  private static final List<CheckoutSessionStatus> KNOWN =
      List.of(PENDING, PROCESSING, COMPLETED, EXPIRED, CANCELLED, FAILED);

  private CheckoutSessionStatus(String value) {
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
  public static CheckoutSessionStatus of(String value) {
    for (CheckoutSessionStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CheckoutSessionStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CheckoutSessionStatus> values() {
    return KNOWN;
  }
}
