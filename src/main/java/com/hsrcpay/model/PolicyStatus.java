package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a policy version. */
public final class PolicyStatus extends ApiEnum {
  /** The version in use. */
  public static final PolicyStatus ACTIVE = new PolicyStatus("active");

  /** A replaced or disabled version. */
  public static final PolicyStatus ARCHIVED = new PolicyStatus("archived");

  private static final List<PolicyStatus> KNOWN = List.of(ACTIVE, ARCHIVED);

  private PolicyStatus(String value) {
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
  public static PolicyStatus of(String value) {
    for (PolicyStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PolicyStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PolicyStatus> values() {
    return KNOWN;
  }
}
