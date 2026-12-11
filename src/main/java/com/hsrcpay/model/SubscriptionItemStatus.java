package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a subscription item. */
public final class SubscriptionItemStatus extends ApiEnum {
  /** Billed in the current period. */
  public static final SubscriptionItemStatus ACTIVE = new SubscriptionItemStatus("active");

  /** Replaced by another item through a plan change. */
  public static final SubscriptionItemStatus REPLACED = new SubscriptionItemStatus("replaced");

  /** Removed from the subscription. */
  public static final SubscriptionItemStatus CANCELED = new SubscriptionItemStatus("canceled");

  /** Waiting for the payment of the change that added it. */
  public static final SubscriptionItemStatus PENDING_ACTIVATION =
      new SubscriptionItemStatus("pending_activation");

  /** Added by a change that applies at the end of the period. */
  public static final SubscriptionItemStatus SCHEDULED = new SubscriptionItemStatus("scheduled");

  private static final List<SubscriptionItemStatus> KNOWN =
      List.of(ACTIVE, REPLACED, CANCELED, PENDING_ACTIVATION, SCHEDULED);

  private SubscriptionItemStatus(String value) {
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
  public static SubscriptionItemStatus of(String value) {
    for (SubscriptionItemStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SubscriptionItemStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SubscriptionItemStatus> values() {
    return KNOWN;
  }
}
