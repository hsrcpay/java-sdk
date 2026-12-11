package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Whether the amount includes tax. */
public final class TaxBehavior extends ApiEnum {
  /** Tax is included in the amount. */
  public static final TaxBehavior INCLUDE = new TaxBehavior("include");

  /** Tax is added on top of the amount. */
  public static final TaxBehavior EXCLUDE = new TaxBehavior("exclude");

  /** Not decided yet. Can be set once later. */
  public static final TaxBehavior UNSPECIFIED = new TaxBehavior("unspecified");

  private static final List<TaxBehavior> KNOWN = List.of(INCLUDE, EXCLUDE, UNSPECIFIED);

  private TaxBehavior(String value) {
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
  public static TaxBehavior of(String value) {
    for (TaxBehavior known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new TaxBehavior(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<TaxBehavior> values() {
    return KNOWN;
  }
}
