package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of an invoice. */
public final class InvoiceStatus extends ApiEnum {
  /** Editable; not billed yet. */
  public static final InvoiceStatus DRAFT = new InvoiceStatus("draft");

  /** Finalized and waiting for payment. */
  public static final InvoiceStatus OPEN = new InvoiceStatus("open");

  /** Paid. */
  public static final InvoiceStatus PAID = new InvoiceStatus("paid");

  /** Voided. */
  public static final InvoiceStatus VOID = new InvoiceStatus("void");

  /** Its payment window ended. */
  public static final InvoiceStatus EXPIRED = new InvoiceStatus("expired");

  /** Written off; can still be paid or voided. */
  public static final InvoiceStatus UNCOLLECTIBLE = new InvoiceStatus("uncollectible");

  private static final List<InvoiceStatus> KNOWN =
      List.of(DRAFT, OPEN, PAID, VOID, EXPIRED, UNCOLLECTIBLE);

  private InvoiceStatus(String value) {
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
  public static InvoiceStatus of(String value) {
    for (InvoiceStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new InvoiceStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<InvoiceStatus> values() {
    return KNOWN;
  }
}
