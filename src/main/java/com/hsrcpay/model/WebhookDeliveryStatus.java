package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** State of a webhook delivery. */
public final class WebhookDeliveryStatus extends ApiEnum {
  /** Waiting for its first or next attempt. */
  public static final WebhookDeliveryStatus PENDING = new WebhookDeliveryStatus("PENDING");

  /** An attempt is running. */
  public static final WebhookDeliveryStatus PROCESSING = new WebhookDeliveryStatus("PROCESSING");

  /** The endpoint answered 2xx with the body {@code ok}. */
  public static final WebhookDeliveryStatus SUCCEEDED = new WebhookDeliveryStatus("SUCCEEDED");

  /** Every attempt failed; no retry is left. */
  public static final WebhookDeliveryStatus FAILED = new WebhookDeliveryStatus("FAILED");

  private static final List<WebhookDeliveryStatus> KNOWN =
      List.of(PENDING, PROCESSING, SUCCEEDED, FAILED);

  private WebhookDeliveryStatus(String value) {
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
  public static WebhookDeliveryStatus of(String value) {
    for (WebhookDeliveryStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new WebhookDeliveryStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<WebhookDeliveryStatus> values() {
    return KNOWN;
  }
}
