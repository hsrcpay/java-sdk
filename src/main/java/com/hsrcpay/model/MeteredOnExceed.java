package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What happens when metered usage passes its limit. */
public final class MeteredOnExceed extends ApiEnum {
  /** Refuse more usage. */
  public static final MeteredOnExceed BLOCK = new MeteredOnExceed("block");

  /** Bill the overage. */
  public static final MeteredOnExceed BILL = new MeteredOnExceed("bill");

  /** Only notify. */
  public static final MeteredOnExceed NOTIFY = new MeteredOnExceed("notify");

  private static final List<MeteredOnExceed> KNOWN = List.of(BLOCK, BILL, NOTIFY);

  private MeteredOnExceed(String value) {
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
  public static MeteredOnExceed of(String value) {
    for (MeteredOnExceed known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new MeteredOnExceed(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<MeteredOnExceed> values() {
    return KNOWN;
  }
}
