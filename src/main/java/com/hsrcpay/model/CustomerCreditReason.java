package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Why credit was issued or adjusted. */
public final class CustomerCreditReason extends ApiEnum {
  /** A subscription was downgraded with proration. */
  public static final CustomerCreditReason PRORATION_DOWNGRADE =
      new CustomerCreditReason("PRORATION_DOWNGRADE");

  /** Unused time of a paid period, returned when a subscription was canceled with proration. */
  public static final CustomerCreditReason PRORATION_CANCELLATION =
      new CustomerCreditReason("PRORATION_CANCELLATION");

  /** Issued or adjusted by hand. */
  public static final CustomerCreditReason MANUAL = new CustomerCreditReason("MANUAL");

  /** Applied to an invoice. */
  public static final CustomerCreditReason INVOICE_APPLY =
      new CustomerCreditReason("INVOICE_APPLY");

  private static final List<CustomerCreditReason> KNOWN =
      List.of(PRORATION_DOWNGRADE, PRORATION_CANCELLATION, MANUAL, INVOICE_APPLY);

  private CustomerCreditReason(String value) {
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
  public static CustomerCreditReason of(String value) {
    for (CustomerCreditReason known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CustomerCreditReason(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CustomerCreditReason> values() {
    return KNOWN;
  }
}
