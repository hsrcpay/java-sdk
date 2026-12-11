package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How the quantity of a recurring price is known. */
public final class UsageType extends ApiEnum {
  /** A quantity fixed in advance, such as seats. */
  public static final UsageType LICENSED = new UsageType("licensed");

  /** Usage reported through a meter. */
  public static final UsageType METERED = new UsageType("metered");

  private static final List<UsageType> KNOWN = List.of(LICENSED, METERED);

  private UsageType(String value) {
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
  public static UsageType of(String value) {
    for (UsageType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new UsageType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<UsageType> values() {
    return KNOWN;
  }
}
