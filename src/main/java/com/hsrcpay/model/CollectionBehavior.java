package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** How an invoice is collected. */
public final class CollectionBehavior extends ApiEnum {
  /** The saved payment method is charged. */
  public static final CollectionBehavior AUTO_CHARGE = new CollectionBehavior("auto_charge");

  /** The invoice is emailed to the customer for payment. */
  public static final CollectionBehavior EMAIL = new CollectionBehavior("email");

  /** Nothing is sent or charged; the merchant collects it. */
  public static final CollectionBehavior MANUAL = new CollectionBehavior("manual");

  private static final List<CollectionBehavior> KNOWN = List.of(AUTO_CHARGE, EMAIL, MANUAL);

  private CollectionBehavior(String value) {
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
  public static CollectionBehavior of(String value) {
    for (CollectionBehavior known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CollectionBehavior(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CollectionBehavior> values() {
    return KNOWN;
  }
}
