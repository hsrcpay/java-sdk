package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Input type of a custom field on the hosted checkout. */
public final class CustomFieldType extends ApiEnum {
  /** Free text. */
  public static final CustomFieldType TEXT = new CustomFieldType("TEXT");

  /** A number. */
  public static final CustomFieldType NUMBER = new CustomFieldType("NUMBER");

  /** A choice from a list. */
  public static final CustomFieldType DROPDOWN = new CustomFieldType("DROPDOWN");

  /** A checkbox. */
  public static final CustomFieldType CHECKBOX = new CustomFieldType("CHECKBOX");

  private static final List<CustomFieldType> KNOWN = List.of(TEXT, NUMBER, DROPDOWN, CHECKBOX);

  private CustomFieldType(String value) {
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
  public static CustomFieldType of(String value) {
    for (CustomFieldType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new CustomFieldType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<CustomFieldType> values() {
    return KNOWN;
  }
}
