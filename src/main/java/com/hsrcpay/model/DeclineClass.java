package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Class of a decline. */
public final class DeclineClass extends ApiEnum {
  /** Do not retry the same card. */
  public static final DeclineClass HARD = new DeclineClass("hard");

  /** Another confirm can succeed. */
  public static final DeclineClass SOFT = new DeclineClass("soft");

  /** The provider failed; another confirm can succeed. */
  public static final DeclineClass PROVIDER_ERROR = new DeclineClass("provider_error");

  /** The outcome is unknown. */
  public static final DeclineClass INDETERMINATE = new DeclineClass("indeterminate");

  /** The issuer asks for authentication (3D Secure). */
  public static final DeclineClass AUTHENTICATION_REQUIRED =
      new DeclineClass("authentication_required");

  private static final List<DeclineClass> KNOWN =
      List.of(HARD, SOFT, PROVIDER_ERROR, INDETERMINATE, AUTHENTICATION_REQUIRED);

  private DeclineClass(String value) {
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
  public static DeclineClass of(String value) {
    for (DeclineClass known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new DeclineClass(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<DeclineClass> values() {
    return KNOWN;
  }
}
