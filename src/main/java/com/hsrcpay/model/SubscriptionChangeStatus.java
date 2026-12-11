package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a subscription change. */
public final class SubscriptionChangeStatus extends ApiEnum {
  /** Not applied yet: waiting for its effective date, or for its proration invoice to be paid. */
  public static final SubscriptionChangeStatus PENDING_PAYMENT =
      new SubscriptionChangeStatus("pending_payment");

  /** Applied to the subscription. */
  public static final SubscriptionChangeStatus APPLIED = new SubscriptionChangeStatus("applied");

  /** Its proration invoice failed; the subscription kept its items. */
  public static final SubscriptionChangeStatus PAYMENT_FAILED =
      new SubscriptionChangeStatus("payment_failed");

  /** Its proration invoice stayed unpaid; the subscription kept its items. */
  public static final SubscriptionChangeStatus EXPIRED = new SubscriptionChangeStatus("expired");

  /** Canceled before it applied. */
  public static final SubscriptionChangeStatus CANCELED = new SubscriptionChangeStatus("canceled");

  /** Replaced by a later change. */
  public static final SubscriptionChangeStatus SUPERSEDED =
      new SubscriptionChangeStatus("superseded");

  private static final List<SubscriptionChangeStatus> KNOWN =
      List.of(PENDING_PAYMENT, APPLIED, PAYMENT_FAILED, EXPIRED, CANCELED, SUPERSEDED);

  private SubscriptionChangeStatus(String value) {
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
  public static SubscriptionChangeStatus of(String value) {
    for (SubscriptionChangeStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SubscriptionChangeStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SubscriptionChangeStatus> values() {
    return KNOWN;
  }
}
