package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How a rule orders its configs. */
public final class RoutingStrategy extends ApiEnum {
  /** In the listed order. */
  public static final RoutingStrategy ORDERED = new RoutingStrategy("ordered");

  /** Cheapest first. */
  public static final RoutingStrategy CHEAPEST = new RoutingStrategy("cheapest");

  /** Randomly by {@code weights}. */
  public static final RoutingStrategy WEIGHTED = new RoutingStrategy("weighted");

  private static final List<RoutingStrategy> KNOWN = List.of(ORDERED, CHEAPEST, WEIGHTED);

  private RoutingStrategy(String value) {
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
  public static RoutingStrategy of(String value) {
    for (RoutingStrategy known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new RoutingStrategy(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<RoutingStrategy> values() {
    return KNOWN;
  }
}
