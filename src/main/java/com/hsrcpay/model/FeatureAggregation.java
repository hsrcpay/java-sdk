package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How several sources of one feature merge into one value. */
public final class FeatureAggregation extends ApiEnum {
  /** On when any source is on. */
  public static final FeatureAggregation ANY = new FeatureAggregation("any");

  /** The source with the highest priority wins. */
  public static final FeatureAggregation PRIORITY = new FeatureAggregation("priority");

  /** All values together. */
  public static final FeatureAggregation UNION = new FeatureAggregation("union");

  /** The highest value. */
  public static final FeatureAggregation MAX = new FeatureAggregation("max");

  /** The lowest value. */
  public static final FeatureAggregation MIN = new FeatureAggregation("min");

  /** The sum of the values. */
  public static final FeatureAggregation SUM = new FeatureAggregation("sum");

  private static final List<FeatureAggregation> KNOWN =
      List.of(ANY, PRIORITY, UNION, MAX, MIN, SUM);

  private FeatureAggregation(String value) {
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
  public static FeatureAggregation of(String value) {
    for (FeatureAggregation known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new FeatureAggregation(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<FeatureAggregation> values() {
    return KNOWN;
  }
}
