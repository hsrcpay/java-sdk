package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Where the customer pays; picks a redirect or a QR code for wallets. */
public final class Channel extends ApiEnum {
  /** A web page. */
  public static final Channel WEB = new Channel("web");

  /** A mobile app. */
  public static final Channel MOBILE_APP = new Channel("mobile_app");

  private static final List<Channel> KNOWN = List.of(WEB, MOBILE_APP);

  private Channel(String value) {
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
  public static Channel of(String value) {
    for (Channel known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new Channel(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<Channel> values() {
    return KNOWN;
  }
}
