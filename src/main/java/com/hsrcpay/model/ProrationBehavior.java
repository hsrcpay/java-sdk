package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How a mid-period change is prorated. */
public final class ProrationBehavior extends ApiEnum {
  /** Nothing is prorated. */
  public static final ProrationBehavior NONE = new ProrationBehavior("none");

  /** Prorations are added to the next invoice. */
  public static final ProrationBehavior CREATE_PRORATIONS =
      new ProrationBehavior("create_prorations");

  /** Prorations are invoiced right away. */
  public static final ProrationBehavior ALWAYS_INVOICE = new ProrationBehavior("always_invoice");

  private static final List<ProrationBehavior> KNOWN =
      List.of(NONE, CREATE_PRORATIONS, ALWAYS_INVOICE);

  private ProrationBehavior(String value) {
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
  public static ProrationBehavior of(String value) {
    for (ProrationBehavior known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ProrationBehavior(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ProrationBehavior> values() {
    return KNOWN;
  }
}
