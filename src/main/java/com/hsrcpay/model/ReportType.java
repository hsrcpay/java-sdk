package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** A dataset that can be exported. */
public final class ReportType extends ApiEnum {
  /** Payments. */
  public static final ReportType PAYMENTS = new ReportType("payments");

  /** Refunds. */
  public static final ReportType REFUNDS = new ReportType("refunds");

  /** Disputes. */
  public static final ReportType DISPUTES = new ReportType("disputes");

  private static final List<ReportType> KNOWN = List.of(PAYMENTS, REFUNDS, DISPUTES);

  private ReportType(String value) {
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
  public static ReportType of(String value) {
    for (ReportType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ReportType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ReportType> values() {
    return KNOWN;
  }
}
