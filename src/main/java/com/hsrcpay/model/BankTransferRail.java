package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** A bank transfer rail. */
public final class BankTransferRail extends ApiEnum {
  /** EFT. */
  public static final BankTransferRail EFT = new BankTransferRail("eft");

  /** FAST. */
  public static final BankTransferRail FAST = new BankTransferRail("fast");

  /** SWIFT. */
  public static final BankTransferRail SWIFT = new BankTransferRail("swift");

  private static final List<BankTransferRail> KNOWN = List.of(EFT, FAST, SWIFT);

  private BankTransferRail(String value) {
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
  public static BankTransferRail of(String value) {
    for (BankTransferRail known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new BankTransferRail(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<BankTransferRail> values() {
    return KNOWN;
  }
}
