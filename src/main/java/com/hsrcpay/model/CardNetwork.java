package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** A card network, in lowercase. */
public final class CardNetwork extends ApiEnum {
  /** Visa. */
  public static final CardNetwork VISA = new CardNetwork("visa");

  /** Mastercard. */
  public static final CardNetwork MASTERCARD = new CardNetwork("mastercard");

  /** Troy. */
  public static final CardNetwork TROY = new CardNetwork("troy");

  /** American Express. */
  public static final CardNetwork AMEX = new CardNetwork("amex");

  /** Discover. */
  public static final CardNetwork DISCOVER = new CardNetwork("discover");

  /** Maestro. */
  public static final CardNetwork MAESTRO = new CardNetwork("maestro");

  /** UnionPay. */
  public static final CardNetwork UNIONPAY = new CardNetwork("unionpay");

  /** Diners Club. */
  public static final CardNetwork DINERS = new CardNetwork("diners");

  /** JCB. */
  public static final CardNetwork JCB = new CardNetwork("jcb");

  private static final List<CardNetwork> KNOWN =
      List.of(VISA, MASTERCARD, TROY, AMEX, DISCOVER, MAESTRO, UNIONPAY, DINERS, JCB);

  private CardNetwork(String value) {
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
  public static CardNetwork of(String value) {
    for (CardNetwork known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CardNetwork(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CardNetwork> values() {
    return KNOWN;
  }
}
