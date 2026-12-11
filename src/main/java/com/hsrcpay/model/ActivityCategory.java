package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Category of an activity event. */
public final class ActivityCategory extends ApiEnum {
  /** Reads and sign-ins. */
  public static final ActivityCategory ACCESS = new ActivityCategory("ACCESS");

  /** Changes to resources. */
  public static final ActivityCategory CHANGE = new ActivityCategory("CHANGE");

  /** Security-relevant events. */
  public static final ActivityCategory SECURITY = new ActivityCategory("SECURITY");

  /** Billing events. */
  public static final ActivityCategory BILLING = new ActivityCategory("BILLING");

  /** Platform processes. */
  public static final ActivityCategory SYSTEM = new ActivityCategory("SYSTEM");

  /** Actions of the platform on the account. */
  public static final ActivityCategory ADMIN = new ActivityCategory("ADMIN");

  private static final List<ActivityCategory> KNOWN =
      List.of(ACCESS, CHANGE, SECURITY, BILLING, SYSTEM, ADMIN);

  private ActivityCategory(String value) {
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
  public static ActivityCategory of(String value) {
    for (ActivityCategory known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ActivityCategory(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ActivityCategory> values() {
    return KNOWN;
  }
}
