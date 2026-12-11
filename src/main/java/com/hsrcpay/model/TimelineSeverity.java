package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Severity of a timeline entry. */
public final class TimelineSeverity extends ApiEnum {
  /** Neutral. */
  public static final TimelineSeverity NEUTRAL = new TimelineSeverity("neutral");

  /** Information. */
  public static final TimelineSeverity INFO = new TimelineSeverity("info");

  /** Success. */
  public static final TimelineSeverity SUCCESS = new TimelineSeverity("success");

  /** Warning. */
  public static final TimelineSeverity WARNING = new TimelineSeverity("warning");

  /** Failure. */
  public static final TimelineSeverity DANGER = new TimelineSeverity("danger");

  private static final List<TimelineSeverity> KNOWN =
      List.of(NEUTRAL, INFO, SUCCESS, WARNING, DANGER);

  private TimelineSeverity(String value) {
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
  public static TimelineSeverity of(String value) {
    for (TimelineSeverity known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new TimelineSeverity(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<TimelineSeverity> values() {
    return KNOWN;
  }
}
