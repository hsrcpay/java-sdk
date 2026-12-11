package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Outcome of an activity event. */
public final class ActivityOutcome extends ApiEnum {
  /** The action succeeded. */
  public static final ActivityOutcome SUCCESS = new ActivityOutcome("SUCCESS");

  /** The action failed. */
  public static final ActivityOutcome FAILURE = new ActivityOutcome("FAILURE");

  /** The action was refused. */
  public static final ActivityOutcome DENIED = new ActivityOutcome("DENIED");

  private static final List<ActivityOutcome> KNOWN = List.of(SUCCESS, FAILURE, DENIED);

  private ActivityOutcome(String value) {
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
  public static ActivityOutcome of(String value) {
    for (ActivityOutcome known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ActivityOutcome(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ActivityOutcome> values() {
    return KNOWN;
  }
}
