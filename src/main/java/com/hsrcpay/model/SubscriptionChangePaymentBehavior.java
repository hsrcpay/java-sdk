package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What an immediate change that owes a proration does before its invoice is paid. */
public final class SubscriptionChangePaymentBehavior extends ApiEnum {
  /**
   * The change waits for its invoice: applied once paid, ended when the invoice fails or expires.
   */
  public static final SubscriptionChangePaymentBehavior PENDING_IF_INCOMPLETE =
      new SubscriptionChangePaymentBehavior("pending_if_incomplete");

  /** The change applies at once; the invoice is collected afterwards. */
  public static final SubscriptionChangePaymentBehavior ALLOW_INCOMPLETE =
      new SubscriptionChangePaymentBehavior("allow_incomplete");

  private static final List<SubscriptionChangePaymentBehavior> KNOWN =
      List.of(PENDING_IF_INCOMPLETE, ALLOW_INCOMPLETE);

  private SubscriptionChangePaymentBehavior(String value) {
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
  public static SubscriptionChangePaymentBehavior of(String value) {
    for (SubscriptionChangePaymentBehavior known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SubscriptionChangePaymentBehavior(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SubscriptionChangePaymentBehavior> values() {
    return KNOWN;
  }
}
