package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Value shape of a {@code config} feature. */
public final class FeatureConfigKind extends ApiEnum {
  /** Text. */
  public static final FeatureConfigKind STRING = new FeatureConfigKind("string");

  /** Number. */
  public static final FeatureConfigKind NUMBER = new FeatureConfigKind("number");

  /** True or false. */
  public static final FeatureConfigKind BOOLEAN = new FeatureConfigKind("boolean");

  /** List of texts. */
  public static final FeatureConfigKind STRING_LIST = new FeatureConfigKind("string_list");

  private static final List<FeatureConfigKind> KNOWN =
      List.of(STRING, NUMBER, BOOLEAN, STRING_LIST);

  private FeatureConfigKind(String value) {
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
  public static FeatureConfigKind of(String value) {
    for (FeatureConfigKind known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new FeatureConfigKind(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<FeatureConfigKind> values() {
    return KNOWN;
  }
}
