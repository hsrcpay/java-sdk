package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How the amount of a price is computed. */
public final class BillingScheme extends ApiEnum {
  /** One amount per unit. */
  public static final BillingScheme PER_UNIT = new BillingScheme("per_unit");

  /** Amounts from a tier table. */
  public static final BillingScheme TIERED = new BillingScheme("tiered");

  private static final List<BillingScheme> KNOWN = List.of(PER_UNIT, TIERED);

  private BillingScheme(String value) {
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
  public static BillingScheme of(String value) {
    for (BillingScheme known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new BillingScheme(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<BillingScheme> values() {
    return KNOWN;
  }
}
