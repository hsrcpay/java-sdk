package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/**
 * Billing period unit in a line item's catalog snapshot. Upper case, unlike {@code
 * crate.prices.PriceInterval}.
 */
public final class BillingInterval extends ApiEnum {
  /** Days. */
  public static final BillingInterval DAY = new BillingInterval("DAY");

  /** Weeks. */
  public static final BillingInterval WEEK = new BillingInterval("WEEK");

  /** Months. */
  public static final BillingInterval MONTH = new BillingInterval("MONTH");

  /** Years. */
  public static final BillingInterval YEAR = new BillingInterval("YEAR");

  private static final List<BillingInterval> KNOWN = List.of(DAY, WEEK, MONTH, YEAR);

  private BillingInterval(String value) {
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
  public static BillingInterval of(String value) {
    for (BillingInterval known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new BillingInterval(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<BillingInterval> values() {
    return KNOWN;
  }
}
