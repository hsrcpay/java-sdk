package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How a grant combines with subscription entitlements. */
public final class GrantMode extends ApiEnum {
  /** Combines with subscription entitlements. */
  public static final GrantMode ADD = new GrantMode("add");

  /** Overrides every other source. */
  public static final GrantMode REPLACE = new GrantMode("replace");

  private static final List<GrantMode> KNOWN = List.of(ADD, REPLACE);

  private GrantMode(String value) {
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
  public static GrantMode of(String value) {
    for (GrantMode known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new GrantMode(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<GrantMode> values() {
    return KNOWN;
  }
}
