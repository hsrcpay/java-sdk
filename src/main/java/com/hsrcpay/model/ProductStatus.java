package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Lifecycle of a product. */
public final class ProductStatus extends ApiEnum {
  /** Can be sold. */
  public static final ProductStatus ACTIVE = new ProductStatus("active");

  /** Kept, but cannot be sold until made active again. */
  public static final ProductStatus INACTIVE = new ProductStatus("inactive");

  /** Retired for good. */
  public static final ProductStatus ARCHIVED = new ProductStatus("archived");

  private static final List<ProductStatus> KNOWN = List.of(ACTIVE, INACTIVE, ARCHIVED);

  private ProductStatus(String value) {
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
  public static ProductStatus of(String value) {
    for (ProductStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ProductStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ProductStatus> values() {
    return KNOWN;
  }
}
