package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Kind of product. Fixed at creation. */
public final class ProductType extends ApiEnum {
  /** Anything that is not a physical good. */
  public static final ProductType SERVICE = new ProductType("service");

  /** A physical good: the shipping fields are allowed. */
  public static final ProductType GOOD = new ProductType("good");

  private static final List<ProductType> KNOWN = List.of(SERVICE, GOOD);

  private ProductType(String value) {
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
  public static ProductType of(String value) {
    for (ProductType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ProductType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ProductType> values() {
    return KNOWN;
  }
}
