package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** When a payment is captured. */
public final class CaptureMethod extends ApiEnum {
  /** Captured on success (the default). */
  public static final CaptureMethod AUTOMATIC = new CaptureMethod("automatic");

  /** Only authorized; capture it later with {@code payments().capture(...)}. */
  public static final CaptureMethod MANUAL = new CaptureMethod("manual");

  private static final List<CaptureMethod> KNOWN = List.of(AUTOMATIC, MANUAL);

  private CaptureMethod(String value) {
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
  public static CaptureMethod of(String value) {
    for (CaptureMethod known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CaptureMethod(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CaptureMethod> values() {
    return KNOWN;
  }
}
