package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Billing period unit of a recurring price. */
public final class PriceInterval extends ApiEnum {
  /** Days. */
  public static final PriceInterval DAY = new PriceInterval("day");

  /** Weeks. */
  public static final PriceInterval WEEK = new PriceInterval("week");

  /** Months. */
  public static final PriceInterval MONTH = new PriceInterval("month");

  /** Years. */
  public static final PriceInterval YEAR = new PriceInterval("year");

  private static final List<PriceInterval> KNOWN = List.of(DAY, WEEK, MONTH, YEAR);

  private PriceInterval(String value) {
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
  public static PriceInterval of(String value) {
    for (PriceInterval known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PriceInterval(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PriceInterval> values() {
    return KNOWN;
  }
}
