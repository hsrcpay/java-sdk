package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** 3D Secure enrollment of a sample card. */
public final class ThreeDsEnrollment extends ApiEnum {
  /** Enrolled. */
  public static final ThreeDsEnrollment ENROLLED = new ThreeDsEnrollment("enrolled");

  /** Not enrolled. */
  public static final ThreeDsEnrollment NOT_ENROLLED = new ThreeDsEnrollment("not_enrolled");

  /** Not known (the default). */
  public static final ThreeDsEnrollment UNDETERMINED = new ThreeDsEnrollment("unknown");

  private static final List<ThreeDsEnrollment> KNOWN =
      List.of(ENROLLED, NOT_ENROLLED, UNDETERMINED);

  private ThreeDsEnrollment(String value) {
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
  public static ThreeDsEnrollment of(String value) {
    for (ThreeDsEnrollment known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ThreeDsEnrollment(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ThreeDsEnrollment> values() {
    return KNOWN;
  }
}
