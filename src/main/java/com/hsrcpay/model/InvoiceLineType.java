package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/**
 * Type of an invoice line. Only {@code custom}, {@code discount} and {@code tax} can be added by
 * hand; the platform generates the others.
 */
public final class InvoiceLineType extends ApiEnum {
  /** A subscription item for one period. */
  public static final InvoiceLineType SUBSCRIPTION = new InvoiceLineType("subscription");

  /** Credit for the unused part of a period after a change. */
  public static final InvoiceLineType PRORATION_CREDIT = new InvoiceLineType("proration_credit");

  /** Charge for the rest of a period after a change. */
  public static final InvoiceLineType PRORATION_DEBIT = new InvoiceLineType("proration_debit");

  /** A custom amount. */
  public static final InvoiceLineType CUSTOM = new InvoiceLineType("custom");

  /** A discount (negative amount). */
  public static final InvoiceLineType DISCOUNT = new InvoiceLineType("discount");

  /** A tax. */
  public static final InvoiceLineType TAX = new InvoiceLineType("tax");

  /** Customer credit applied to the invoice. */
  public static final InvoiceLineType CREDIT = new InvoiceLineType("credit");

  /** Metered usage. */
  public static final InvoiceLineType USAGE = new InvoiceLineType("usage");

  /** Usage above an included amount. */
  public static final InvoiceLineType OVERAGE = new InvoiceLineType("overage");

  private static final List<InvoiceLineType> KNOWN =
      List.of(
          SUBSCRIPTION,
          PRORATION_CREDIT,
          PRORATION_DEBIT,
          CUSTOM,
          DISCOUNT,
          TAX,
          CREDIT,
          USAGE,
          OVERAGE);

  private InvoiceLineType(String value) {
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
  public static InvoiceLineType of(String value) {
    for (InvoiceLineType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new InvoiceLineType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<InvoiceLineType> values() {
    return KNOWN;
  }
}
