package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What the payer sees after paying. */
public final class AfterCompletionType extends ApiEnum {
  /** The hosted confirmation page. */
  public static final AfterCompletionType HOSTED_PAGE = new AfterCompletionType("HOSTED_PAGE");

  /** A custom message. */
  public static final AfterCompletionType MESSAGE = new AfterCompletionType("MESSAGE");

  /** A redirect to a URL. */
  public static final AfterCompletionType REDIRECT = new AfterCompletionType("REDIRECT");

  private static final List<AfterCompletionType> KNOWN = List.of(HOSTED_PAGE, MESSAGE, REDIRECT);

  private AfterCompletionType(String value) {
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
  public static AfterCompletionType of(String value) {
    for (AfterCompletionType known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new AfterCompletionType(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<AfterCompletionType> values() {
    return KNOWN;
  }
}
