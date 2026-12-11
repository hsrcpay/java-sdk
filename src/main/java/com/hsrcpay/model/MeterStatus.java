package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a meter. */
public final class MeterStatus extends ApiEnum {
  /** Accepts events. */
  public static final MeterStatus ACTIVE = new MeterStatus("active");

  /** Does not accept new events. */
  public static final MeterStatus INACTIVE = new MeterStatus("inactive");

  private static final List<MeterStatus> KNOWN = List.of(ACTIVE, INACTIVE);

  private MeterStatus(String value) {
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
  public static MeterStatus of(String value) {
    for (MeterStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new MeterStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<MeterStatus> values() {
    return KNOWN;
  }
}
