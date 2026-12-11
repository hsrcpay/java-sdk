package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Kind of payment method. */
public final class MethodKind extends ApiEnum {
  /** A card. */
  public static final MethodKind CARD = new MethodKind("card");

  /** A wallet such as Cash App Pay or Papara. */
  public static final MethodKind WALLET = new MethodKind("wallet");

  /** A bank debit such as SEPA or ACH. */
  public static final MethodKind BANK_DEBIT = new MethodKind("bank_debit");

  /** A bank transfer. */
  public static final MethodKind BANK_TRANSFER = new MethodKind("bank_transfer");

  /** A crypto asset on one network. */
  public static final MethodKind CRYPTO = new MethodKind("crypto");

  private static final List<MethodKind> KNOWN =
      List.of(CARD, WALLET, BANK_DEBIT, BANK_TRANSFER, CRYPTO);

  private MethodKind(String value) {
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
  public static MethodKind of(String value) {
    for (MethodKind known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new MethodKind(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<MethodKind> values() {
    return KNOWN;
  }
}
