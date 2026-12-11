package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a provider capture record. */
public final class CaptureStatus extends ApiEnum {
  /** Completed. */
  public static final CaptureStatus COMPLETED = new CaptureStatus("COMPLETED");

  /** Failed. */
  public static final CaptureStatus FAILED = new CaptureStatus("FAILED");

  private static final List<CaptureStatus> KNOWN = List.of(COMPLETED, FAILED);

  private CaptureStatus(String value) {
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
  public static CaptureStatus of(String value) {
    for (CaptureStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CaptureStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CaptureStatus> values() {
    return KNOWN;
  }
}
