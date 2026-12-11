package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Who changed a setting. */
public final class SettingsAuditActorType extends ApiEnum {
  /** A dashboard user. */
  public static final SettingsAuditActorType USER = new SettingsAuditActorType("user");

  /** An API key. */
  public static final SettingsAuditActorType API_KEY = new SettingsAuditActorType("api_key");

  /** The platform. */
  public static final SettingsAuditActorType SYSTEM = new SettingsAuditActorType("system");

  private static final List<SettingsAuditActorType> KNOWN = List.of(USER, API_KEY, SYSTEM);

  private SettingsAuditActorType(String value) {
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
  public static SettingsAuditActorType of(String value) {
    for (SettingsAuditActorType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SettingsAuditActorType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SettingsAuditActorType> values() {
    return KNOWN;
  }
}
