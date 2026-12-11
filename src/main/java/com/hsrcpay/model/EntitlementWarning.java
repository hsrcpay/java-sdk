package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** A warning on a passing check. */
public final class EntitlementWarning extends ApiEnum {
  /** Usage is above the limit and billed as overage. */
  public static final EntitlementWarning OVERAGE = new EntitlementWarning("overage");

  /** Usage is close to the limit. */
  public static final EntitlementWarning NEAR_LIMIT = new EntitlementWarning("near_limit");

  private static final List<EntitlementWarning> KNOWN = List.of(OVERAGE, NEAR_LIMIT);

  private EntitlementWarning(String value) {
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
  public static EntitlementWarning of(String value) {
    for (EntitlementWarning known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new EntitlementWarning(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<EntitlementWarning> values() {
    return KNOWN;
  }
}
