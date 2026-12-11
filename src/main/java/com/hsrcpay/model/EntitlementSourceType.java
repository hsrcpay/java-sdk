package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Where an entitlement comes from. */
public final class EntitlementSourceType extends ApiEnum {
  /** A subscription item. */
  public static final EntitlementSourceType SUBSCRIPTION_ITEM =
      new EntitlementSourceType("subscription_item");

  /** A grant. */
  public static final EntitlementSourceType GRANT = new EntitlementSourceType("grant");

  private static final List<EntitlementSourceType> KNOWN = List.of(SUBSCRIPTION_ITEM, GRANT);

  private EntitlementSourceType(String value) {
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
  public static EntitlementSourceType of(String value) {
    for (EntitlementSourceType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new EntitlementSourceType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<EntitlementSourceType> values() {
    return KNOWN;
  }
}
