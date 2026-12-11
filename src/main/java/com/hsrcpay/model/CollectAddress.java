package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Which addresses the hosted checkout asks for. */
public final class CollectAddress extends ApiEnum {
  /** No address. */
  public static final CollectAddress NONE = new CollectAddress("NONE");

  /** The billing address. */
  public static final CollectAddress BILLING = new CollectAddress("BILLING");

  /** Billing and shipping addresses. */
  public static final CollectAddress BOTH = new CollectAddress("BOTH");

  private static final List<CollectAddress> KNOWN = List.of(NONE, BILLING, BOTH);

  private CollectAddress(String value) {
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
  public static CollectAddress of(String value) {
    for (CollectAddress known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CollectAddress(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CollectAddress> values() {
    return KNOWN;
  }
}
