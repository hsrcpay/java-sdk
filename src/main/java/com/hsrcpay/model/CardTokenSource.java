package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Where a sample card's token comes from. */
public final class CardTokenSource extends ApiEnum {
  /** A plain card (the default). */
  public static final CardTokenSource NONE = new CardTokenSource("none");

  /** Apple Pay. */
  public static final CardTokenSource APPLE_PAY = new CardTokenSource("apple_pay");

  /** Google Pay. */
  public static final CardTokenSource GOOGLE_PAY = new CardTokenSource("google_pay");

  private static final List<CardTokenSource> KNOWN = List.of(NONE, APPLE_PAY, GOOGLE_PAY);

  private CardTokenSource(String value) {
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
  public static CardTokenSource of(String value) {
    for (CardTokenSource known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CardTokenSource(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CardTokenSource> values() {
    return KNOWN;
  }
}
