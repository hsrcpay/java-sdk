package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Lifecycle of a price. */
public final class PriceStatus extends ApiEnum {
  /** Can be sold. */
  public static final PriceStatus ACTIVE = new PriceStatus("active");

  /** Kept, but cannot be sold until made active again. */
  public static final PriceStatus INACTIVE = new PriceStatus("inactive");

  /** Retired for good. */
  public static final PriceStatus ARCHIVED = new PriceStatus("archived");

  private static final List<PriceStatus> KNOWN = List.of(ACTIVE, INACTIVE, ARCHIVED);

  private PriceStatus(String value) {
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
  public static PriceStatus of(String value) {
    for (PriceStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PriceStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PriceStatus> values() {
    return KNOWN;
  }
}
