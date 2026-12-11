package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Country of an account. */
public final class AccountCountry extends ApiEnum {
  /** United States. */
  public static final AccountCountry US = new AccountCountry("US");

  /** Türkiye. */
  public static final AccountCountry TR = new AccountCountry("TR");

  private static final List<AccountCountry> KNOWN = List.of(US, TR);

  private AccountCountry(String value) {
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
  public static AccountCountry of(String value) {
    for (AccountCountry known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new AccountCountry(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<AccountCountry> values() {
    return KNOWN;
  }
}
