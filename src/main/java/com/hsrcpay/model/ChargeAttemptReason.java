package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Why a charge attempt was made. */
public final class ChargeAttemptReason extends ApiEnum {
  /** The first attempt of a confirm. */
  public static final ChargeAttemptReason INITIAL = new ChargeAttemptReason("INITIAL");

  /** The routing plan moved on to its next candidate. */
  public static final ChargeAttemptReason ROUTING_NEXT_CANDIDATE =
      new ChargeAttemptReason("ROUTING_NEXT_CANDIDATE");

  /** The automatic non-3D Secure retry after a verified 3D Secure soft decline. */
  public static final ChargeAttemptReason THREE_DS_VERIFIED_NON_SECURE_FALLBACK =
      new ChargeAttemptReason("THREE_DS_VERIFIED_NON_SECURE_FALLBACK");

  /** The client confirmed again. */
  public static final ChargeAttemptReason CLIENT_RETRY = new ChargeAttemptReason("CLIENT_RETRY");

  private static final List<ChargeAttemptReason> KNOWN =
      List.of(INITIAL, ROUTING_NEXT_CANDIDATE, THREE_DS_VERIFIED_NON_SECURE_FALLBACK, CLIENT_RETRY);

  private ChargeAttemptReason(String value) {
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
  public static ChargeAttemptReason of(String value) {
    for (ChargeAttemptReason known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ChargeAttemptReason(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ChargeAttemptReason> values() {
    return KNOWN;
  }
}
