package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** A wallet brand. */
public final class WalletBrand extends ApiEnum {
  /** Cash App Pay. */
  public static final WalletBrand CASH_APP_PAY = new WalletBrand("cash_app_pay");

  /** Papara. */
  public static final WalletBrand PAPARA = new WalletBrand("papara");

  /** PayPal. */
  public static final WalletBrand PAYPAL = new WalletBrand("paypal");

  private static final List<WalletBrand> KNOWN = List.of(CASH_APP_PAY, PAPARA, PAYPAL);

  private WalletBrand(String value) {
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
  public static WalletBrand of(String value) {
    for (WalletBrand known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new WalletBrand(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<WalletBrand> values() {
    return KNOWN;
  }
}
