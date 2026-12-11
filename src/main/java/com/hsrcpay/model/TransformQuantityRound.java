package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How a fractional number of packages becomes a whole one. */
public final class TransformQuantityRound extends ApiEnum {
  /** Round up. */
  public static final TransformQuantityRound UP = new TransformQuantityRound("up");

  /** Round down. */
  public static final TransformQuantityRound DOWN = new TransformQuantityRound("down");

  private static final List<TransformQuantityRound> KNOWN = List.of(UP, DOWN);

  private TransformQuantityRound(String value) {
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
  public static TransformQuantityRound of(String value) {
    for (TransformQuantityRound known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new TransformQuantityRound(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<TransformQuantityRound> values() {
    return KNOWN;
  }
}
