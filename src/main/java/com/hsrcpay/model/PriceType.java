package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Whether a price is paid once or on a schedule. */
public final class PriceType extends ApiEnum {
  /** Billed on a schedule. */
  public static final PriceType RECURRING = new PriceType("recurring");

  /** Paid once. */
  public static final PriceType ONE_TIME = new PriceType("one_time");

  private static final List<PriceType> KNOWN = List.of(RECURRING, ONE_TIME);

  private PriceType(String value) {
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
  public static PriceType of(String value) {
    for (PriceType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PriceType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PriceType> values() {
    return KNOWN;
  }
}
