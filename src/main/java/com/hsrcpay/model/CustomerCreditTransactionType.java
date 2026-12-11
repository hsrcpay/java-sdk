package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What a credit transaction did. */
public final class CustomerCreditTransactionType extends ApiEnum {
  /** Credit was granted. */
  public static final CustomerCreditTransactionType ISSUE =
      new CustomerCreditTransactionType("ISSUE");

  /** Credit was applied to an invoice. */
  public static final CustomerCreditTransactionType APPLY =
      new CustomerCreditTransactionType("APPLY");

  /** The balance was corrected by hand. */
  public static final CustomerCreditTransactionType ADJUST =
      new CustomerCreditTransactionType("ADJUST");

  private static final List<CustomerCreditTransactionType> KNOWN = List.of(ISSUE, APPLY, ADJUST);

  private CustomerCreditTransactionType(String value) {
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
  public static CustomerCreditTransactionType of(String value) {
    for (CustomerCreditTransactionType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CustomerCreditTransactionType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CustomerCreditTransactionType> values() {
    return KNOWN;
  }
}
