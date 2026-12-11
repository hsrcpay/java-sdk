package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How a card is funded. */
public final class CardFunding extends ApiEnum {
  /** Credit card. */
  public static final CardFunding CREDIT = new CardFunding("credit");

  /** Debit card. */
  public static final CardFunding DEBIT = new CardFunding("debit");

  /** Prepaid card. */
  public static final CardFunding PREPAID = new CardFunding("prepaid");

  private static final List<CardFunding> KNOWN = List.of(CREDIT, DEBIT, PREPAID);

  private CardFunding(String value) {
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
  public static CardFunding of(String value) {
    for (CardFunding known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CardFunding(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CardFunding> values() {
    return KNOWN;
  }
}
