package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Kind of feature. Fixed at creation; decides the shape of its {@code EntitlementValue}. */
public final class FeatureType extends ApiEnum {
  /** On or off. */
  public static final FeatureType BOOLEAN = new FeatureType("boolean");

  /** A configuration value. */
  public static final FeatureType CONFIG = new FeatureType("config");

  /** A number of units, such as seats. */
  public static final FeatureType CAPACITY = new FeatureType("capacity");

  /** Usage allowance per period, measured by a meter. */
  public static final FeatureType METERED = new FeatureType("metered");

  /** A rate limit. */
  public static final FeatureType RATE = new FeatureType("rate");

  /** A credit balance. */
  public static final FeatureType CREDIT = new FeatureType("credit");

  private static final List<FeatureType> KNOWN =
      List.of(BOOLEAN, CONFIG, CAPACITY, METERED, RATE, CREDIT);

  private FeatureType(String value) {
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
  public static FeatureType of(String value) {
    for (FeatureType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new FeatureType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<FeatureType> values() {
    return KNOWN;
  }
}
