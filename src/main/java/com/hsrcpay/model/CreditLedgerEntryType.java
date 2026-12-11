package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Type of a credit ledger entry. */
public final class CreditLedgerEntryType extends ApiEnum {
  /** Credit was granted. */
  public static final CreditLedgerEntryType GRANT = new CreditLedgerEntryType("GRANT");

  /** Credit was spent. */
  public static final CreditLedgerEntryType CONSUME = new CreditLedgerEntryType("CONSUME");

  /** Credit expired. */
  public static final CreditLedgerEntryType EXPIRE = new CreditLedgerEntryType("EXPIRE");

  /** Credit was carried into a new period. */
  public static final CreditLedgerEntryType ROLLOVER = new CreditLedgerEntryType("ROLLOVER");

  /** The balance was corrected by hand. */
  public static final CreditLedgerEntryType ADJUST = new CreditLedgerEntryType("ADJUST");

  private static final List<CreditLedgerEntryType> KNOWN =
      List.of(GRANT, CONSUME, EXPIRE, ROLLOVER, ADJUST);

  private CreditLedgerEntryType(String value) {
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
  public static CreditLedgerEntryType of(String value) {
    for (CreditLedgerEntryType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CreditLedgerEntryType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CreditLedgerEntryType> values() {
    return KNOWN;
  }
}
