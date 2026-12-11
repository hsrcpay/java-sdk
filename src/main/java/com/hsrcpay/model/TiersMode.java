package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How the tiers of a tiered price apply. */
public final class TiersMode extends ApiEnum {
  /** Each unit is priced by the tier it falls into. */
  public static final TiersMode GRADUATED = new TiersMode("graduated");

  /** The tier reached by the total quantity prices every unit. */
  public static final TiersMode VOLUME = new TiersMode("volume");

  private static final List<TiersMode> KNOWN = List.of(GRADUATED, VOLUME);

  private TiersMode(String value) {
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
  public static TiersMode of(String value) {
    for (TiersMode known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new TiersMode(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<TiersMode> values() {
    return KNOWN;
  }
}
