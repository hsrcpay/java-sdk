package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What the customer did, or has to do, on an attempt. */
public final class CustomerAction extends ApiEnum {
  /** Nothing. */
  public static final CustomerAction NONE = new CustomerAction("none");

  /** 3D Secure. */
  public static final CustomerAction THREE_DS = new CustomerAction("three_ds");

  /** A redirect to a provider or wallet page. */
  public static final CustomerAction REDIRECT = new CustomerAction("redirect");

  /** Scan a QR code. */
  public static final CustomerAction QR = new CustomerAction("qr");

  /** Send a crypto transfer. */
  public static final CustomerAction PUSH_TRANSFER = new CustomerAction("push_transfer");

  private static final List<CustomerAction> KNOWN =
      List.of(NONE, THREE_DS, REDIRECT, QR, PUSH_TRANSFER);

  private CustomerAction(String value) {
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
  public static CustomerAction of(String value) {
    for (CustomerAction known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CustomerAction(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CustomerAction> values() {
    return KNOWN;
  }
}
