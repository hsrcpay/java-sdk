package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Why an invoice was created. */
public final class InvoiceReason extends ApiEnum {
  /** Created by hand. */
  public static final InvoiceReason MANUAL = new InvoiceReason("manual");

  /** First invoice of a subscription. */
  public static final InvoiceReason SUBSCRIPTION_CREATE = new InvoiceReason("subscription_create");

  /** Renewal of a subscription. */
  public static final InvoiceReason SUBSCRIPTION_RENEWAL =
      new InvoiceReason("subscription_renewal");

  /** A change of a subscription. */
  public static final InvoiceReason SUBSCRIPTION_UPDATE = new InvoiceReason("subscription_update");

  /** Proration of a subscription change. */
  public static final InvoiceReason PRORATION = new InvoiceReason("proration");

  /** Closing invoice of a canceled subscription. */
  public static final InvoiceReason SUBSCRIPTION_CANCELLATION =
      new InvoiceReason("subscription_cancellation");

  private static final List<InvoiceReason> KNOWN =
      List.of(
          MANUAL,
          SUBSCRIPTION_CREATE,
          SUBSCRIPTION_RENEWAL,
          SUBSCRIPTION_UPDATE,
          PRORATION,
          SUBSCRIPTION_CANCELLATION);

  private InvoiceReason(String value) {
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
  public static InvoiceReason of(String value) {
    for (InvoiceReason known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new InvoiceReason(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<InvoiceReason> values() {
    return KNOWN;
  }
}
