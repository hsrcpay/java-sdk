package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Which policy a simulation ran. */
public final class PolicySource extends ApiEnum {
  /** The {@code rules} of the request. */
  public static final PolicySource CANDIDATE = new PolicySource("candidate");

  /** The active policy. */
  public static final PolicySource ACTIVE = new PolicySource("active");

  /** No policy (autopilot). */
  public static final PolicySource NONE = new PolicySource("none");

  private static final List<PolicySource> KNOWN = List.of(CANDIDATE, ACTIVE, NONE);

  private PolicySource(String value) {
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
  public static PolicySource of(String value) {
    for (PolicySource known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PolicySource(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PolicySource> values() {
    return KNOWN;
  }
}
