package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What an address is used for. */
public final class AddressType extends ApiEnum {
  /** Billing address. */
  public static final AddressType BILLING = new AddressType("BILLING");

  /** Shipping address. */
  public static final AddressType SHIPPING = new AddressType("SHIPPING");

  /** Both billing and shipping. */
  public static final AddressType BOTH = new AddressType("BOTH");

  private static final List<AddressType> KNOWN = List.of(BILLING, SHIPPING, BOTH);

  private AddressType(String value) {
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
  public static AddressType of(String value) {
    for (AddressType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new AddressType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<AddressType> values() {
    return KNOWN;
  }
}
