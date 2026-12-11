package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** When credits are granted. */
public final class CreditGrant extends ApiEnum {
  /** Once. */
  public static final CreditGrant ONCE = new CreditGrant("once");

  /** Every period. */
  public static final CreditGrant PER_PERIOD = new CreditGrant("per_period");

  private static final List<CreditGrant> KNOWN = List.of(ONCE, PER_PERIOD);

  private CreditGrant(String value) {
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
  public static CreditGrant of(String value) {
    for (CreditGrant known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CreditGrant(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CreditGrant> values() {
    return KNOWN;
  }
}
