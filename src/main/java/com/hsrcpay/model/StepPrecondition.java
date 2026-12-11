package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** When a later step of a routing plan may run. */
public final class StepPrecondition extends ApiEnum {
  /** The 3D Secure step could not authenticate at all. */
  public static final StepPrecondition AFTER_THREE_DS_UNAVAILABLE =
      new StepPrecondition("after_three_ds_unavailable");

  /** 3D Secure was verified, then the issuer soft declined. */
  public static final StepPrecondition AFTER_VERIFIED_THREE_DS_SOFT_DECLINE =
      new StepPrecondition("after_verified_three_ds_soft_decline");

  private static final List<StepPrecondition> KNOWN =
      List.of(AFTER_THREE_DS_UNAVAILABLE, AFTER_VERIFIED_THREE_DS_SOFT_DECLINE);

  private StepPrecondition(String value) {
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
  public static StepPrecondition of(String value) {
    for (StepPrecondition known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new StepPrecondition(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<StepPrecondition> values() {
    return KNOWN;
  }
}
