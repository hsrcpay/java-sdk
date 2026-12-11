package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a subscription. */
public final class SubscriptionStatus extends ApiEnum {
  /** Billing normally. */
  public static final SubscriptionStatus ACTIVE = new SubscriptionStatus("active");

  /** In its trial period. */
  public static final SubscriptionStatus TRIALING = new SubscriptionStatus("trialing");

  /** Created but not started yet. */
  public static final SubscriptionStatus PENDING = new SubscriptionStatus("pending");

  /** A renewal payment failed and is being retried. */
  public static final SubscriptionStatus PAST_DUE = new SubscriptionStatus("past_due");

  /**
   * Dunning ended with {@code mark_unpaid}: suspended, no new invoices until the open one is paid.
   */
  public static final SubscriptionStatus UNPAID = new SubscriptionStatus("unpaid");

  /** Ended. */
  public static final SubscriptionStatus CANCELED = new SubscriptionStatus("canceled");

  /** The first payment has not succeeded yet. */
  public static final SubscriptionStatus INCOMPLETE = new SubscriptionStatus("incomplete");

  /** The first payment never succeeded. */
  public static final SubscriptionStatus EXPIRED = new SubscriptionStatus("expired");

  private static final List<SubscriptionStatus> KNOWN =
      List.of(ACTIVE, TRIALING, PENDING, PAST_DUE, UNPAID, CANCELED, INCOMPLETE, EXPIRED);

  private SubscriptionStatus(String value) {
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
  public static SubscriptionStatus of(String value) {
    for (SubscriptionStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SubscriptionStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SubscriptionStatus> values() {
    return KNOWN;
  }
}
