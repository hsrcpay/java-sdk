package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of the dunning cycle of a subscription. */
public final class DunningStatus extends ApiEnum {
  /** No failed payment is being retried. */
  public static final DunningStatus NONE = new DunningStatus("none");

  /** Failed payments are being retried. */
  public static final DunningStatus ACTIVE = new DunningStatus("active");

  /** Every retry was used. */
  public static final DunningStatus EXHAUSTED = new DunningStatus("exhausted");

  private static final List<DunningStatus> KNOWN = List.of(NONE, ACTIVE, EXHAUSTED);

  private DunningStatus(String value) {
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
  public static DunningStatus of(String value) {
    for (DunningStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new DunningStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<DunningStatus> values() {
    return KNOWN;
  }
}
