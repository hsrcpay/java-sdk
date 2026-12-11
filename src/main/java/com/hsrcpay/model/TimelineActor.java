package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Who caused a timeline entry. */
public final class TimelineActor extends ApiEnum {
  /** The platform. */
  public static final TimelineActor SYSTEM = new TimelineActor("system");

  /** The payment provider. */
  public static final TimelineActor PROVIDER = new TimelineActor("provider");

  /** The merchant. */
  public static final TimelineActor MERCHANT = new TimelineActor("merchant");

  /** The customer. */
  public static final TimelineActor CUSTOMER = new TimelineActor("customer");

  private static final List<TimelineActor> KNOWN = List.of(SYSTEM, PROVIDER, MERCHANT, CUSTOMER);

  private TimelineActor(String value) {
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
  public static TimelineActor of(String value) {
    for (TimelineActor known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new TimelineActor(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<TimelineActor> values() {
    return KNOWN;
  }
}
