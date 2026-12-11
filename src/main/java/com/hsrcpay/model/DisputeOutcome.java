package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** The decision played on a test dispute. */
public final class DisputeOutcome extends ApiEnum {
  /** Decided in your favor. */
  public static final DisputeOutcome WON = new DisputeOutcome("won");

  /** Decided against you. */
  public static final DisputeOutcome LOST = new DisputeOutcome("lost");

  private static final List<DisputeOutcome> KNOWN = List.of(WON, LOST);

  private DisputeOutcome(String value) {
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
  public static DisputeOutcome of(String value) {
    for (DisputeOutcome known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new DisputeOutcome(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<DisputeOutcome> values() {
    return KNOWN;
  }
}
