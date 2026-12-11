package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Where a dispute stands. */
public final class DisputeStatus extends ApiEnum {
  /** Waiting for your evidence. */
  public static final DisputeStatus NEEDS_RESPONSE = new DisputeStatus("needs_response");

  /** Evidence was sent; the issuer decides. */
  public static final DisputeStatus UNDER_REVIEW = new DisputeStatus("under_review");

  /** Decided in your favor. */
  public static final DisputeStatus WON = new DisputeStatus("won");

  /** Decided against you, or accepted. */
  public static final DisputeStatus LOST = new DisputeStatus("lost");

  private static final List<DisputeStatus> KNOWN = List.of(NEEDS_RESPONSE, UNDER_REVIEW, WON, LOST);

  private DisputeStatus(String value) {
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
  public static DisputeStatus of(String value) {
    for (DisputeStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new DisputeStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<DisputeStatus> values() {
    return KNOWN;
  }
}
