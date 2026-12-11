package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What a subscription change does. */
public final class SubscriptionChangeType extends ApiEnum {
  /** Replaces an item with another price. */
  public static final SubscriptionChangeType REPLACE_ITEM =
      new SubscriptionChangeType("replace_item");

  /** Adds an item. */
  public static final SubscriptionChangeType ADD_ITEM = new SubscriptionChangeType("add_item");

  /** Removes an item. */
  public static final SubscriptionChangeType REMOVE_ITEM =
      new SubscriptionChangeType("remove_item");

  /** Changes the quantity of an item. */
  public static final SubscriptionChangeType QUANTITY_CHANGE =
      new SubscriptionChangeType("quantity_change");

  private static final List<SubscriptionChangeType> KNOWN =
      List.of(REPLACE_ITEM, ADD_ITEM, REMOVE_ITEM, QUANTITY_CHANGE);

  private SubscriptionChangeType(String value) {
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
  public static SubscriptionChangeType of(String value) {
    for (SubscriptionChangeType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SubscriptionChangeType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SubscriptionChangeType> values() {
    return KNOWN;
  }
}
