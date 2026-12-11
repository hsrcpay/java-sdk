package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How a charge is captured. */
public final class CaptureMode extends ApiEnum {
  /** The provider captures an authorization. */
  public static final CaptureMode NATIVE = new CaptureMode("native");

  /** The platform emulates a separate capture. */
  public static final CaptureMode EMULATED = new CaptureMode("emulated");

  /** No capture step. */
  public static final CaptureMode NONE = new CaptureMode("none");

  private static final List<CaptureMode> KNOWN = List.of(NATIVE, EMULATED, NONE);

  private CaptureMode(String value) {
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
  public static CaptureMode of(String value) {
    for (CaptureMode known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CaptureMode(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CaptureMode> values() {
    return KNOWN;
  }
}
