package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Retry state of a subscription after a failed payment.
 *
 * @param id Dunning state id.
 * @param subscriptionId The subscription in dunning.
 * @param status Status of the dunning cycle.
 * @param attemptCount Retries made so far.
 * @param maxAttempts Retries allowed in this cycle.
 * @param nextRetryAt When the next retry runs, ISO 8601.
 * @param lastAttemptAt When the last retry ran, ISO 8601.
 * @param lastFailureCode Failure code of the last attempt.
 * @param lastDeclineType Kind of the last decline.
 * @param invoiceId The unpaid invoice being retried.
 * @param lastPaymentId The payment of the last attempt.
 * @param createdAt When the dunning state was created, ISO 8601.
 * @param updatedAt When the dunning state last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SubscriptionDunningState(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "subscription_id", required = true) String subscriptionId,
    @JsonProperty(value = "status", required = true) DunningStatus status,
    @JsonProperty("attempt_count") int attemptCount,
    @JsonProperty("max_attempts") int maxAttempts,
    @JsonProperty("next_retry_at") @Nullable String nextRetryAt,
    @JsonProperty("last_attempt_at") @Nullable String lastAttemptAt,
    @JsonProperty("last_failure_code") @Nullable String lastFailureCode,
    @JsonProperty("last_decline_type") @Nullable PaymentDeclineType lastDeclineType,
    @JsonProperty("invoice_id") @Nullable String invoiceId,
    @JsonProperty("last_payment_id") @Nullable String lastPaymentId,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link SubscriptionDunningState}.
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
    builder.subscriptionId = subscriptionId;
    builder.status = status;
    builder.attemptCount = attemptCount;
    builder.maxAttempts = maxAttempts;
    builder.nextRetryAt = nextRetryAt;
    builder.lastAttemptAt = lastAttemptAt;
    builder.lastFailureCode = lastFailureCode;
    builder.lastDeclineType = lastDeclineType;
    builder.invoiceId = invoiceId;
    builder.lastPaymentId = lastPaymentId;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link SubscriptionDunningState}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String subscriptionId;
    private @Nullable DunningStatus status;
    private @Nullable Integer attemptCount;
    private @Nullable Integer maxAttempts;
    private @Nullable String nextRetryAt;
    private @Nullable String lastAttemptAt;
    private @Nullable String lastFailureCode;
    private @Nullable PaymentDeclineType lastDeclineType;
    private @Nullable String invoiceId;
    private @Nullable String lastPaymentId;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: dunning state id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code subscriptionId}: the subscription in dunning.
     *
     * @param subscriptionId the value
     * @return this builder
     */
    public Builder subscriptionId(@Nullable String subscriptionId) {
      this.subscriptionId = subscriptionId;
      return this;
    }

    /**
     * Sets {@code status}: status of the dunning cycle.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable DunningStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code attemptCount}: retries made so far.
     *
     * @param attemptCount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder attemptCount(@Nullable Integer attemptCount) {
      this.attemptCount = attemptCount;
      return this;
    }

    /**
     * Sets {@code maxAttempts}: retries allowed in this cycle.
     *
     * @param maxAttempts the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder maxAttempts(@Nullable Integer maxAttempts) {
      this.maxAttempts = maxAttempts;
      return this;
    }

    /**
     * Sets {@code nextRetryAt}: when the next retry runs, ISO 8601.
     *
     * @param nextRetryAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder nextRetryAt(@Nullable String nextRetryAt) {
      this.nextRetryAt = nextRetryAt;
      return this;
    }

    /**
     * Sets {@code lastAttemptAt}: when the last retry ran, ISO 8601.
     *
     * @param lastAttemptAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lastAttemptAt(@Nullable String lastAttemptAt) {
      this.lastAttemptAt = lastAttemptAt;
      return this;
    }

    /**
     * Sets {@code lastFailureCode}: failure code of the last attempt.
     *
     * @param lastFailureCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lastFailureCode(@Nullable String lastFailureCode) {
      this.lastFailureCode = lastFailureCode;
      return this;
    }

    /**
     * Sets {@code lastDeclineType}: kind of the last decline.
     *
     * @param lastDeclineType the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lastDeclineType(@Nullable PaymentDeclineType lastDeclineType) {
      this.lastDeclineType = lastDeclineType;
      return this;
    }

    /**
     * Sets {@code invoiceId}: the unpaid invoice being retried.
     *
     * @param invoiceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder invoiceId(@Nullable String invoiceId) {
      this.invoiceId = invoiceId;
      return this;
    }

    /**
     * Sets {@code lastPaymentId}: the payment of the last attempt.
     *
     * @param lastPaymentId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lastPaymentId(@Nullable String lastPaymentId) {
      this.lastPaymentId = lastPaymentId;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the dunning state was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the dunning state last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link SubscriptionDunningState}.
     *
     * @return a new {@link SubscriptionDunningState}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public SubscriptionDunningState build() {
      return new SubscriptionDunningState(
          Models.required(id, "id"),
          Models.required(subscriptionId, "subscriptionId"),
          Models.required(status, "status"),
          attemptCount == null ? 0 : attemptCount,
          maxAttempts == null ? 0 : maxAttempts,
          nextRetryAt,
          lastAttemptAt,
          lastFailureCode,
          lastDeclineType,
          invoiceId,
          lastPaymentId,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
