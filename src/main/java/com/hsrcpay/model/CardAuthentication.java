package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** 3D Secure use of card attempts. */
public final class CardAuthentication extends ApiEnum {
  /** 3D Secure first, then non-3D Secure under the fallback rules (the default). */
  public static final CardAuthentication AUTOMATIC = new CardAuthentication("automatic");

  /** Only 3D Secure. */
  public static final CardAuthentication REQUIRED = new CardAuthentication("required");

  /** Only non-3D Secure. */
  public static final CardAuthentication OFF = new CardAuthentication("off");

  private static final List<CardAuthentication> KNOWN = List.of(AUTOMATIC, REQUIRED, OFF);

  private CardAuthentication(String value) {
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
  public static CardAuthentication of(String value) {
    for (CardAuthentication known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CardAuthentication(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CardAuthentication> values() {
    return KNOWN;
  }
}
