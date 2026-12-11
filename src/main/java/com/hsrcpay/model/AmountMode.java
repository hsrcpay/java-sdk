package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Where the amount of a checkout session or payment link comes from. */
public final class AmountMode extends ApiEnum {
  /** A fixed amount. */
  public static final AmountMode FIXED = new AmountMode("FIXED");

  /** The payer enters the amount within bounds. */
  public static final AmountMode CUSTOMER_INPUT = new AmountMode("CUSTOMER_INPUT");

  /** The sum of catalog line items. */
  public static final AmountMode LINE_ITEMS = new AmountMode("LINE_ITEMS");

  private static final List<AmountMode> KNOWN = List.of(FIXED, CUSTOMER_INPUT, LINE_ITEMS);

  private AmountMode(String value) {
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
  public static AmountMode of(String value) {
    for (AmountMode known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new AmountMode(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<AmountMode> values() {
    return KNOWN;
  }
}
