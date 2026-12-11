package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** When a plan or quantity change takes effect. */
public final class SubscriptionChangeTiming extends ApiEnum {
  /** Now, with proration for the rest of the current period. */
  public static final SubscriptionChangeTiming IMMEDIATE =
      new SubscriptionChangeTiming("immediate");

  /** At the end of the current period, before it renews; nothing is prorated. */
  public static final SubscriptionChangeTiming PERIOD_END =
      new SubscriptionChangeTiming("period_end");

  private static final List<SubscriptionChangeTiming> KNOWN = List.of(IMMEDIATE, PERIOD_END);

  private SubscriptionChangeTiming(String value) {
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
  public static SubscriptionChangeTiming of(String value) {
    for (SubscriptionChangeTiming known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SubscriptionChangeTiming(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SubscriptionChangeTiming> values() {
    return KNOWN;
  }
}
