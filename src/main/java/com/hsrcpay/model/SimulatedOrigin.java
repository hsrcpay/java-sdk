package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What decided the order in a simulation. */
public final class SimulatedOrigin extends ApiEnum {
  /** No policy or no matching rule: cost order. */
  public static final SimulatedOrigin AUTOPILOT = new SimulatedOrigin("autopilot");

  /** A policy rule. */
  public static final SimulatedOrigin POLICY = new SimulatedOrigin("policy");

  /** Pinned configs. */
  public static final SimulatedOrigin PINNED = new SimulatedOrigin("pinned");

  private static final List<SimulatedOrigin> KNOWN = List.of(AUTOPILOT, POLICY, PINNED);

  private SimulatedOrigin(String value) {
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
  public static SimulatedOrigin of(String value) {
    for (SimulatedOrigin known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SimulatedOrigin(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SimulatedOrigin> values() {
    return KNOWN;
  }
}
