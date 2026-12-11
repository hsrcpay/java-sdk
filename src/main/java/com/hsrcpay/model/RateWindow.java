package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Window of a rate limit. */
public final class RateWindow extends ApiEnum {
  /** Per second. */
  public static final RateWindow SECOND = new RateWindow("second");

  /** Per minute. */
  public static final RateWindow MINUTE = new RateWindow("minute");

  /** Per hour. */
  public static final RateWindow HOUR = new RateWindow("hour");

  /** Per day. */
  public static final RateWindow DAY = new RateWindow("day");

  private static final List<RateWindow> KNOWN = List.of(SECOND, MINUTE, HOUR, DAY);

  private RateWindow(String value) {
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
  public static RateWindow of(String value) {
    for (RateWindow known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new RateWindow(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<RateWindow> values() {
    return KNOWN;
  }
}
