package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One attempt to deliver an event.
 *
 * @param id Attempt id.
 * @param deliveryId Delivery the attempt belongs to.
 * @param status Result of the attempt.
 * @param responseCode HTTP status the endpoint answered with. {@code null} when it could not be
 *     reached.
 * @param responseBody Body the endpoint answered with.
 * @param responseBodyLength Length of the response body in bytes.
 * @param failReason Why the attempt failed.
 * @param createdAt When the attempt started, ISO 8601.
 * @param updatedAt When the attempt last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WebhookDeliveryAttempt(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "delivery_id", required = true) String deliveryId,
    @JsonProperty(value = "status", required = true) WebhookDeliveryAttemptStatus status,
    @JsonProperty("response_code") @Nullable Long responseCode,
    @JsonProperty("response_body") @Nullable JsonNode responseBody,
    @JsonProperty("response_body_length") @Nullable Long responseBodyLength,
    @JsonProperty("fail_reason") @Nullable String failReason,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link WebhookDeliveryAttempt}.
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
    builder.deliveryId = deliveryId;
    builder.status = status;
    builder.responseCode = responseCode;
    builder.responseBody = responseBody;
    builder.responseBodyLength = responseBodyLength;
    builder.failReason = failReason;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link WebhookDeliveryAttempt}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String deliveryId;
    private @Nullable WebhookDeliveryAttemptStatus status;
    private @Nullable Long responseCode;
    private @Nullable JsonNode responseBody;
    private @Nullable Long responseBodyLength;
    private @Nullable String failReason;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: attempt id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code deliveryId}: delivery the attempt belongs to.
     *
     * @param deliveryId the value
     * @return this builder
     */
    public Builder deliveryId(@Nullable String deliveryId) {
      this.deliveryId = deliveryId;
      return this;
    }

    /**
     * Sets {@code status}: result of the attempt.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable WebhookDeliveryAttemptStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code responseCode}: HTTP status the endpoint answered with. {@code null} when it could
     * not be reached.
     *
     * @param responseCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder responseCode(@Nullable Long responseCode) {
      this.responseCode = responseCode;
      return this;
    }

    /**
     * Sets {@code responseBody}: body the endpoint answered with.
     *
     * @param responseBody the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder responseBody(@Nullable JsonNode responseBody) {
      this.responseBody = responseBody;
      return this;
    }

    /**
     * Sets {@code responseBodyLength}: length of the response body in bytes.
     *
     * @param responseBodyLength the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder responseBodyLength(@Nullable Long responseBodyLength) {
      this.responseBodyLength = responseBodyLength;
      return this;
    }

    /**
     * Sets {@code failReason}: why the attempt failed.
     *
     * @param failReason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder failReason(@Nullable String failReason) {
      this.failReason = failReason;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the attempt started, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the attempt last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link WebhookDeliveryAttempt}.
     *
     * @return a new {@link WebhookDeliveryAttempt}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public WebhookDeliveryAttempt build() {
      return new WebhookDeliveryAttempt(
          Models.required(id, "id"),
          Models.required(deliveryId, "deliveryId"),
          Models.required(status, "status"),
          responseCode,
          responseBody,
          responseBodyLength,
          failReason,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
