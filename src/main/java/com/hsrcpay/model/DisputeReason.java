package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Why the cardholder disputes the charge. */
public final class DisputeReason extends ApiEnum {
  /** The cardholder did not authorize the charge. */
  public static final DisputeReason FRAUDULENT = new DisputeReason("fraudulent");

  /** The cardholder was charged twice. */
  public static final DisputeReason DUPLICATE = new DisputeReason("duplicate");

  /** The goods or service never arrived. */
  public static final DisputeReason PRODUCT_NOT_RECEIVED =
      new DisputeReason("product_not_received");

  /** The goods or service were not as described. */
  public static final DisputeReason PRODUCT_UNACCEPTABLE =
      new DisputeReason("product_unacceptable");

  /** A canceled subscription was still charged. */
  public static final DisputeReason SUBSCRIPTION_CANCELED =
      new DisputeReason("subscription_canceled");

  /** A promised refund was not made. */
  public static final DisputeReason CREDIT_NOT_PROCESSED =
      new DisputeReason("credit_not_processed");

  /** The cardholder does not recognize the charge. */
  public static final DisputeReason UNRECOGNIZED = new DisputeReason("unrecognized");

  /** Any other reason. */
  public static final DisputeReason GENERAL = new DisputeReason("general");

  private static final List<DisputeReason> KNOWN =
      List.of(
          FRAUDULENT,
          DUPLICATE,
          PRODUCT_NOT_RECEIVED,
          PRODUCT_UNACCEPTABLE,
          SUBSCRIPTION_CANCELED,
          CREDIT_NOT_PROCESSED,
          UNRECOGNIZED,
          GENERAL);

  private DisputeReason(String value) {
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
  public static DisputeReason of(String value) {
    for (DisputeReason known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new DisputeReason(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<DisputeReason> values() {
    return KNOWN;
  }
}
