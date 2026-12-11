package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a payment. */
public final class PaymentStatus extends ApiEnum {
  /** Created, waiting for confirm. */
  public static final PaymentStatus CREATED = new PaymentStatus("CREATED");

  /** No method yet, or the last attempt failed. */
  public static final PaymentStatus REQUIRES_PAYMENT_METHOD =
      new PaymentStatus("REQUIRES_PAYMENT_METHOD");

  /** The payer must complete a step: 3D Secure, a redirect, a QR code or a transfer. */
  public static final PaymentStatus REQUIRES_ACTION = new PaymentStatus("REQUIRES_ACTION");

  /** An attempt is running, or the provider has not finished. */
  public static final PaymentStatus PROCESSING = new PaymentStatus("PROCESSING");

  /** Crypto funds arrived outside the quote tolerance: accept or refund them. */
  public static final PaymentStatus REQUIRES_REVIEW = new PaymentStatus("REQUIRES_REVIEW");

  /** Collected. */
  public static final PaymentStatus SUCCEEDED = new PaymentStatus("SUCCEEDED");

  /** Authorized, waiting for capture. */
  public static final PaymentStatus AUTHORIZED = new PaymentStatus("AUTHORIZED");

  /** Canceled. */
  public static final PaymentStatus CANCELED = new PaymentStatus("CANCELED");

  /** Refunded. */
  public static final PaymentStatus REFUNDED = new PaymentStatus("REFUNDED");

  /** Expired. */
  public static final PaymentStatus EXPIRED = new PaymentStatus("EXPIRED");

  private static final List<PaymentStatus> KNOWN =
      List.of(
          CREATED,
          REQUIRES_PAYMENT_METHOD,
          REQUIRES_ACTION,
          PROCESSING,
          REQUIRES_REVIEW,
          SUCCEEDED,
          AUTHORIZED,
          CANCELED,
          REFUNDED,
          EXPIRED);

  private PaymentStatus(String value) {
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
  public static PaymentStatus of(String value) {
    for (PaymentStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new PaymentStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<PaymentStatus> values() {
    return KNOWN;
  }
}
