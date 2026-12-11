package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Size of the windows of event summaries. Windows are aligned to UTC hours or UTC days. */
public final class MeterValueGroupingWindow extends ApiEnum {
  /** One UTC hour. */
  public static final MeterValueGroupingWindow HOUR = new MeterValueGroupingWindow("hour");

  /** One UTC day. */
  public static final MeterValueGroupingWindow DAY = new MeterValueGroupingWindow("day");

  private static final List<MeterValueGroupingWindow> KNOWN = List.of(HOUR, DAY);

  private MeterValueGroupingWindow(String value) {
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
  public static MeterValueGroupingWindow of(String value) {
    for (MeterValueGroupingWindow known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new MeterValueGroupingWindow(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<MeterValueGroupingWindow> values() {
    return KNOWN;
  }
}
