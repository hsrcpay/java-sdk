package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Type of the actor of an activity event. */
public final class ActivityActorType extends ApiEnum {
  /** A dashboard user. */
  public static final ActivityActorType USER = new ActivityActorType("USER");

  /** A secret key. */
  public static final ActivityActorType API_KEY = new ActivityActorType("API_KEY");

  /** A publishable key. */
  public static final ActivityActorType PUBLISHABLE_KEY = new ActivityActorType("PUBLISHABLE_KEY");

  /** A partner acting on the account. */
  public static final ActivityActorType PARTNER = new ActivityActorType("PARTNER");

  /** The platform. */
  public static final ActivityActorType OPERATOR = new ActivityActorType("OPERATOR");

  /** A platform process. */
  public static final ActivityActorType SYSTEM = new ActivityActorType("SYSTEM");

  /** A customer of the account. */
  public static final ActivityActorType CUSTOMER = new ActivityActorType("CUSTOMER");

  /** An anonymous caller. */
  public static final ActivityActorType PUBLIC = new ActivityActorType("PUBLIC");

  private static final List<ActivityActorType> KNOWN =
      List.of(USER, API_KEY, PUBLISHABLE_KEY, PARTNER, OPERATOR, SYSTEM, CUSTOMER, PUBLIC);

  private ActivityActorType(String value) {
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
  public static ActivityActorType of(String value) {
    for (ActivityActorType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ActivityActorType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ActivityActorType> values() {
    return KNOWN;
  }
}
