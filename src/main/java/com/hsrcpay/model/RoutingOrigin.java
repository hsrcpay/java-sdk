package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What decided the provider order of a routing plan. */
public final class RoutingOrigin extends ApiEnum {
  /** No policy or no matching rule: cost order, then config id. */
  public static final RoutingOrigin AUTOPILOT = new RoutingOrigin("AUTOPILOT");

  /** A routing policy rule. */
  public static final RoutingOrigin POLICY = new RoutingOrigin("POLICY");

  /** {@code preferences.configIds} pinned the configs. */
  public static final RoutingOrigin PINNED = new RoutingOrigin("PINNED");

  private static final List<RoutingOrigin> KNOWN = List.of(AUTOPILOT, POLICY, PINNED);

  private RoutingOrigin(String value) {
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
  public static RoutingOrigin of(String value) {
    for (RoutingOrigin known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new RoutingOrigin(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<RoutingOrigin> values() {
    return KNOWN;
  }
}
