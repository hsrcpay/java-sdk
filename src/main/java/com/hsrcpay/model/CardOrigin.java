package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Where a card was issued, relative to the account. */
public final class CardOrigin extends ApiEnum {
  /** Issued in the account's country. */
  public static final CardOrigin DOMESTIC = new CardOrigin("domestic");

  /** Issued abroad. */
  public static final CardOrigin INTERNATIONAL = new CardOrigin("international");

  private static final List<CardOrigin> KNOWN = List.of(DOMESTIC, INTERNATIONAL);

  private CardOrigin(String value) {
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
  public static CardOrigin of(String value) {
    for (CardOrigin known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CardOrigin(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CardOrigin> values() {
    return KNOWN;
  }
}
