package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** A bank debit scheme. */
public final class BankDebitScheme extends ApiEnum {
  /** SEPA Direct Debit. */
  public static final BankDebitScheme SEPA = new BankDebitScheme("sepa");

  /** ACH debit. */
  public static final BankDebitScheme ACH = new BankDebitScheme("ach");

  private static final List<BankDebitScheme> KNOWN = List.of(SEPA, ACH);

  private BankDebitScheme(String value) {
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
  public static BankDebitScheme of(String value) {
    for (BankDebitScheme known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new BankDebitScheme(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<BankDebitScheme> values() {
    return KNOWN;
  }
}
