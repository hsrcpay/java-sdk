package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a 3D Secure challenge. */
public final class ThreeDsChallengeStatus extends ApiEnum {
  /** Started. */
  public static final ThreeDsChallengeStatus INITIATED = new ThreeDsChallengeStatus("INITIATED");

  /** The cardholder was authenticated. */
  public static final ThreeDsChallengeStatus AUTHENTICATED =
      new ThreeDsChallengeStatus("AUTHENTICATED");

  /** Authentication failed. */
  public static final ThreeDsChallengeStatus FAILED = new ThreeDsChallengeStatus("FAILED");

  private static final List<ThreeDsChallengeStatus> KNOWN =
      List.of(INITIATED, AUTHENTICATED, FAILED);

  private ThreeDsChallengeStatus(String value) {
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
  public static ThreeDsChallengeStatus of(String value) {
    for (ThreeDsChallengeStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new ThreeDsChallengeStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<ThreeDsChallengeStatus> values() {
    return KNOWN;
  }
}
