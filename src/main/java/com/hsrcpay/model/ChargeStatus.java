package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a charge. */
public final class ChargeStatus extends ApiEnum {
  /** Created, not sent to the provider yet. */
  public static final ChargeStatus CREATED = new ChargeStatus("CREATED");

  /** The customer must complete a step (3D Secure, a redirect, a QR code or a transfer). */
  public static final ChargeStatus REQUIRES_ACTION = new ChargeStatus("REQUIRES_ACTION");

  /** Authorized by the issuer. */
  public static final ChargeStatus AUTHORIZED = new ChargeStatus("AUTHORIZED");

  /** Authorized and waiting for capture. */
  public static final ChargeStatus REQUIRES_CAPTURE = new ChargeStatus("REQUIRES_CAPTURE");

  /** Part of the authorized amount was captured. */
  public static final ChargeStatus PARTIALLY_CAPTURED = new ChargeStatus("PARTIALLY_CAPTURED");

  /** Captured. */
  public static final ChargeStatus CAPTURED = new ChargeStatus("CAPTURED");

  /** Canceled (voided). */
  public static final ChargeStatus CANCELED = new ChargeStatus("CANCELED");

  /** Failed. */
  public static final ChargeStatus FAILED = new ChargeStatus("FAILED");

  /** Refunded. */
  public static final ChargeStatus REFUNDED = new ChargeStatus("REFUNDED");

  /** Expired. */
  public static final ChargeStatus EXPIRED = new ChargeStatus("EXPIRED");

  /** Declined by the issuer or the provider. */
  public static final ChargeStatus DECLINED = new ChargeStatus("DECLINED");

  /** Async methods: the provider saw the payment and it is not final yet. */
  public static final ChargeStatus PROCESSING = new ChargeStatus("PROCESSING");

  /** Crypto: less than the quote arrived, outside the tolerance. */
  public static final ChargeStatus UNDERPAID = new ChargeStatus("UNDERPAID");

  /** Crypto: more than the quote arrived, outside the tolerance. */
  public static final ChargeStatus OVERPAID = new ChargeStatus("OVERPAID");

  private static final List<ChargeStatus> KNOWN =
      List.of(
          CREATED,
          REQUIRES_ACTION,
          AUTHORIZED,
          REQUIRES_CAPTURE,
          PARTIALLY_CAPTURED,
          CAPTURED,
          CANCELED,
          FAILED,
          REFUNDED,
          EXPIRED,
          DECLINED,
          PROCESSING,
          UNDERPAID,
          OVERPAID);

  private ChargeStatus(String value) {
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
  public static ChargeStatus of(String value) {
    for (ChargeStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ChargeStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ChargeStatus> values() {
    return KNOWN;
  }
}
