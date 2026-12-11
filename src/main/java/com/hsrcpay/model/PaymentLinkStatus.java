package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Lifecycle of a payment link. */
public final class PaymentLinkStatus extends ApiEnum {
  /** Can be opened. */
  public static final PaymentLinkStatus ACTIVE = new PaymentLinkStatus("ACTIVE");

  /** Cannot be opened until made active again. */
  public static final PaymentLinkStatus INACTIVE = new PaymentLinkStatus("INACTIVE");

  /** Retired. */
  public static final PaymentLinkStatus ARCHIVED = new PaymentLinkStatus("ARCHIVED");

  /** Past {@code expires_at}. Set by the platform only. */
  public static final PaymentLinkStatus EXPIRED = new PaymentLinkStatus("EXPIRED");

  private static final List<PaymentLinkStatus> KNOWN = List.of(ACTIVE, INACTIVE, ARCHIVED, EXPIRED);

  private PaymentLinkStatus(String value) {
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
  public static PaymentLinkStatus of(String value) {
    for (PaymentLinkStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PaymentLinkStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PaymentLinkStatus> values() {
    return KNOWN;
  }
}
