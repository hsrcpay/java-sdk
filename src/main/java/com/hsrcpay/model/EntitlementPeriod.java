package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Period of a metered allowance or a credit grant. */
public final class EntitlementPeriod extends ApiEnum {
  /** Per day. */
  public static final EntitlementPeriod DAY = new EntitlementPeriod("day");

  /** Per week. */
  public static final EntitlementPeriod WEEK = new EntitlementPeriod("week");

  /** Per month. */
  public static final EntitlementPeriod MONTH = new EntitlementPeriod("month");

  private static final List<EntitlementPeriod> KNOWN = List.of(DAY, WEEK, MONTH);

  private EntitlementPeriod(String value) {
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
  public static EntitlementPeriod of(String value) {
    for (EntitlementPeriod known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new EntitlementPeriod(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<EntitlementPeriod> values() {
    return KNOWN;
  }
}
