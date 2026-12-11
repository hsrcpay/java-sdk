package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** ISO 4217 currency of an amount. */
public final class Currency extends ApiEnum {
  /** US dollar. */
  public static final Currency USD = new Currency("USD");

  /** Turkish lira. */
  public static final Currency TRY = new Currency("TRY");

  /** Euro. */
  public static final Currency EUR = new Currency("EUR");

  /** Pound sterling. */
  public static final Currency GBP = new Currency("GBP");

  private static final List<Currency> KNOWN = List.of(USD, TRY, EUR, GBP);

  private Currency(String value) {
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
  public static Currency of(String value) {
    for (Currency known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new Currency(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<Currency> values() {
    return KNOWN;
  }
}
