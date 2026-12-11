package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Severity of an activity event. */
public final class ActivitySeverity extends ApiEnum {
  /** Routine. */
  public static final ActivitySeverity INFO = new ActivitySeverity("INFO");

  /** Worth a look. */
  public static final ActivitySeverity NOTICE = new ActivitySeverity("NOTICE");

  /** Possibly a problem. */
  public static final ActivitySeverity WARNING = new ActivitySeverity("WARNING");

  /** Needs attention. */
  public static final ActivitySeverity CRITICAL = new ActivitySeverity("CRITICAL");

  private static final List<ActivitySeverity> KNOWN = List.of(INFO, NOTICE, WARNING, CRITICAL);

  private ActivitySeverity(String value) {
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
  public static ActivitySeverity of(String value) {
    for (ActivitySeverity known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ActivitySeverity(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ActivitySeverity> values() {
    return KNOWN;
  }
}
