package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What a settings change did. */
public final class SettingsAuditAction extends ApiEnum {
  /** A value was set. */
  public static final SettingsAuditAction UPDATED = new SettingsAuditAction("settings.updated");

  /** A value was reset to its default. */
  public static final SettingsAuditAction RESET = new SettingsAuditAction("settings.reset");

  private static final List<SettingsAuditAction> KNOWN = List.of(UPDATED, RESET);

  private SettingsAuditAction(String value) {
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
  public static SettingsAuditAction of(String value) {
    for (SettingsAuditAction known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SettingsAuditAction(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SettingsAuditAction> values() {
    return KNOWN;
  }
}
