package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Result of one delivery attempt. */
public final class WebhookDeliveryAttemptStatus extends ApiEnum {
  /** The attempt has not finished. */
  public static final WebhookDeliveryAttemptStatus PENDING =
      new WebhookDeliveryAttemptStatus("PENDING");

  /** The endpoint accepted the delivery. */
  public static final WebhookDeliveryAttemptStatus SUCCEEDED =
      new WebhookDeliveryAttemptStatus("SUCCEEDED");

  /** The endpoint refused the delivery or could not be reached. */
  public static final WebhookDeliveryAttemptStatus FAILED =
      new WebhookDeliveryAttemptStatus("FAILED");

  private static final List<WebhookDeliveryAttemptStatus> KNOWN =
      List.of(PENDING, SUCCEEDED, FAILED);

  private WebhookDeliveryAttemptStatus(String value) {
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
  public static WebhookDeliveryAttemptStatus of(String value) {
    for (WebhookDeliveryAttemptStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new WebhookDeliveryAttemptStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<WebhookDeliveryAttemptStatus> values() {
    return KNOWN;
  }
}
