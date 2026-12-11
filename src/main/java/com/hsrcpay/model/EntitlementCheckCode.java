package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Why a check was denied. */
public final class EntitlementCheckCode extends ApiEnum {
  /** The customer has no entitlement to the feature. */
  public static final EntitlementCheckCode NOT_ENTITLED = new EntitlementCheckCode("not_entitled");

  /** The capacity or metered limit is reached. */
  public static final EntitlementCheckCode LIMIT_REACHED =
      new EntitlementCheckCode("limit_reached");

  /** The rate limit is reached. */
  public static final EntitlementCheckCode RATE_LIMITED = new EntitlementCheckCode("rate_limited");

  /** The credit balance is too low. */
  public static final EntitlementCheckCode INSUFFICIENT_CREDITS =
      new EntitlementCheckCode("insufficient_credits");

  private static final List<EntitlementCheckCode> KNOWN =
      List.of(NOT_ENTITLED, LIMIT_REACHED, RATE_LIMITED, INSUFFICIENT_CREDITS);

  private EntitlementCheckCode(String value) {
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
  public static EntitlementCheckCode of(String value) {
    for (EntitlementCheckCode known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new EntitlementCheckCode(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<EntitlementCheckCode> values() {
    return KNOWN;
  }
}
