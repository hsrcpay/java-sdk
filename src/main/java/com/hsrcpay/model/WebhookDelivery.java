package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * One event sent to one webhook, with its retries.
 *
 * @param id Delivery id.
 * @param webhookId Webhook the event was sent to.
 * @param eventId The event id, the same as {@code id} in the delivered body.
 * @param eventType Event type, for example {@code payment.succeeded}.
 * @param status State of the delivery.
 * @param attempts Number of attempts made so far.
 * @param nextRetryAt When the next attempt is due, ISO 8601. {@code null} when no retry is
 *     scheduled.
 * @param createdAt When the delivery was created, ISO 8601.
 * @param updatedAt When the delivery last changed, ISO 8601.
 * @param deliveryAttempts The attempts, newest first. Present on {@code retrieve}.
 * @param webhook The webhook of the delivery. Present on {@code retrieve}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WebhookDelivery(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "webhook_id", required = true) String webhookId,
    @JsonProperty("event_id") @Nullable String eventId,
    @JsonProperty(value = "event_type", required = true) String eventType,
    @JsonProperty(value = "status", required = true) WebhookDeliveryStatus status,
    @JsonProperty(value = "attempts", required = true) int attempts,
    @JsonProperty("next_retry_at") @Nullable String nextRetryAt,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("delivery_attempts") List<WebhookDeliveryAttempt> deliveryAttempts,
    @JsonProperty("webhook") @Nullable Webhook webhook) {

  /** Copies collections so the record stays immutable. */
  public WebhookDelivery {
    deliveryAttempts = Models.list(deliveryAttempts);
  }

  /**
   * Starts a {@link WebhookDelivery}.
   *
   * @return a builder with every field unset
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * A builder that starts from this value.
   *
   * @return a builder with the fields of this value
   */
  public Builder toBuilder() {
    Builder builder = new Builder();
    builder.id = id;
    builder.webhookId = webhookId;
    builder.eventId = eventId;
    builder.eventType = eventType;
    builder.status = status;
    builder.attempts = attempts;
    builder.nextRetryAt = nextRetryAt;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.deliveryAttempts = deliveryAttempts;
    builder.webhook = webhook;
    return builder;
  }

  /** Builder of {@link WebhookDelivery}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String webhookId;
    private @Nullable String eventId;
    private @Nullable String eventType;
    private @Nullable WebhookDeliveryStatus status;
    private @Nullable Integer attempts;
    private @Nullable String nextRetryAt;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable List<WebhookDeliveryAttempt> deliveryAttempts;
    private @Nullable Webhook webhook;

    private Builder() {}

    /**
     * Sets {@code id}: delivery id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code webhookId}: webhook the event was sent to.
     *
     * @param webhookId the value
     * @return this builder
     */
    public Builder webhookId(@Nullable String webhookId) {
      this.webhookId = webhookId;
      return this;
    }

    /**
     * Sets {@code eventId}: the event id, the same as {@code id} in the delivered body.
     *
     * @param eventId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder eventId(@Nullable String eventId) {
      this.eventId = eventId;
      return this;
    }

    /**
     * Sets {@code eventType}: event type, for example {@code payment.succeeded}.
     *
     * @param eventType the value
     * @return this builder
     */
    public Builder eventType(@Nullable String eventType) {
      this.eventType = eventType;
      return this;
    }

    /**
     * Sets {@code status}: state of the delivery.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable WebhookDeliveryStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code attempts}: number of attempts made so far.
     *
     * @param attempts the value
     * @return this builder
     */
    public Builder attempts(int attempts) {
      this.attempts = attempts;
      return this;
    }

    /**
     * Sets {@code nextRetryAt}: when the next attempt is due, ISO 8601. {@code null} when no retry
     * is scheduled.
     *
     * @param nextRetryAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder nextRetryAt(@Nullable String nextRetryAt) {
      this.nextRetryAt = nextRetryAt;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the delivery was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the delivery last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code deliveryAttempts}: the attempts, newest first. Present on {@code retrieve}.
     *
     * @param deliveryAttempts the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder deliveryAttempts(@Nullable List<WebhookDeliveryAttempt> deliveryAttempts) {
      this.deliveryAttempts = deliveryAttempts;
      return this;
    }

    /**
     * Sets {@code webhook}: the webhook of the delivery. Present on {@code retrieve}.
     *
     * @param webhook the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder webhook(@Nullable Webhook webhook) {
      this.webhook = webhook;
      return this;
    }

    /**
     * Builds the {@link WebhookDelivery}.
     *
     * @return a new {@link WebhookDelivery}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public WebhookDelivery build() {
      return new WebhookDelivery(
          Models.required(id, "id"),
          Models.required(webhookId, "webhookId"),
          eventId,
          Models.required(eventType, "eventType"),
          Models.required(status, "status"),
          Models.required(attempts, "attempts"),
          nextRetryAt,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          deliveryAttempts,
          webhook);
    }
  }
}
