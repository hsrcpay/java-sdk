package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Where a line item comes from. */
public final class LineItemSourceType extends ApiEnum {
  /** A custom line. */
  public static final LineItemSourceType CUSTOM = new LineItemSourceType("CUSTOM");

  /** A catalog price. */
  public static final LineItemSourceType PRODUCT_PRICE = new LineItemSourceType("PRODUCT_PRICE");

  private static final List<LineItemSourceType> KNOWN = List.of(CUSTOM, PRODUCT_PRICE);

  private LineItemSourceType(String value) {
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
  public static LineItemSourceType of(String value) {
    for (LineItemSourceType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new LineItemSourceType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<LineItemSourceType> values() {
    return KNOWN;
  }
}
