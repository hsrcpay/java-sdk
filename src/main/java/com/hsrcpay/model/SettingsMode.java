package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Which data a settings response describes. */
public final class SettingsMode extends ApiEnum {
  /** Live data. */
  public static final SettingsMode LIVE = new SettingsMode("live");

  /** Sandbox data. */
  public static final SettingsMode SANDBOX = new SettingsMode("sandbox");

  private static final List<SettingsMode> KNOWN = List.of(LIVE, SANDBOX);

  private SettingsMode(String value) {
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
  public static SettingsMode of(String value) {
    for (SettingsMode known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SettingsMode(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SettingsMode> values() {
    return KNOWN;
  }
}
