package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How a meter turns the events of one customer into a usage value. */
public final class MeterAggregation extends ApiEnum {
  /** Sum of the values. */
  public static final MeterAggregation SUM = new MeterAggregation("sum");

  /** Number of events. */
  public static final MeterAggregation COUNT = new MeterAggregation("count");

  /** The latest value. */
  public static final MeterAggregation LAST = new MeterAggregation("last");

  /** The highest value. */
  public static final MeterAggregation MAX = new MeterAggregation("max");

  private static final List<MeterAggregation> KNOWN = List.of(SUM, COUNT, LAST, MAX);

  private MeterAggregation(String value) {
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
  public static MeterAggregation of(String value) {
    for (MeterAggregation known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new MeterAggregation(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<MeterAggregation> values() {
    return KNOWN;
  }
}
