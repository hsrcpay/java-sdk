package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Status of a provider authorization record. */
public final class AuthorizationStatus extends ApiEnum {
  /** Authorized. */
  public static final AuthorizationStatus AUTHORIZED = new AuthorizationStatus("AUTHORIZED");

  /** Declined. */
  public static final AuthorizationStatus DECLINED = new AuthorizationStatus("DECLINED");

  private static final List<AuthorizationStatus> KNOWN = List.of(AUTHORIZED, DECLINED);

  private AuthorizationStatus(String value) {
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
  public static AuthorizationStatus of(String value) {
    for (AuthorizationStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new AuthorizationStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<AuthorizationStatus> values() {
    return KNOWN;
  }
}
