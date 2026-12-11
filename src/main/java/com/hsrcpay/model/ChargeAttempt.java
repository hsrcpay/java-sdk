package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Outcome summary of one provider attempt.
 *
 * @param chargeId The charge of the attempt.
 * @param attemptNo Monotonic attempt number within the payment.
 * @param attemptReason Why the attempt was made.
 * @param customerAction What the customer did on this attempt.
 * @param threeDsStatus 3D Secure status reported by the provider.
 * @param declineClass Class of the decline; {@code null} when the attempt did not fail.
 * @param declineCode Platform decline code.
 * @param providerDeclineCode Raw provider decline code.
 * @param retryable Whether another confirm can make sense (soft declines and provider errors).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ChargeAttempt(
    @JsonProperty(value = "charge_id", required = true) String chargeId,
    @JsonProperty("attempt_no") @Nullable Integer attemptNo,
    @JsonProperty(value = "attempt_reason", required = true) ChargeAttemptReason attemptReason,
    @JsonProperty(value = "customer_action", required = true) CustomerAction customerAction,
    @JsonProperty("three_ds_status") @Nullable String threeDsStatus,
    @JsonProperty("decline_class") @Nullable DeclineClass declineClass,
    @JsonProperty("decline_code") @Nullable String declineCode,
    @JsonProperty("provider_decline_code") @Nullable String providerDeclineCode,
    @JsonProperty(value = "retryable", required = true) boolean retryable) {

  /**
   * Starts a {@link ChargeAttempt}.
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
    builder.chargeId = chargeId;
    builder.attemptNo = attemptNo;
    builder.attemptReason = attemptReason;
    builder.customerAction = customerAction;
    builder.threeDsStatus = threeDsStatus;
    builder.declineClass = declineClass;
    builder.declineCode = declineCode;
    builder.providerDeclineCode = providerDeclineCode;
    builder.retryable = retryable;
    return builder;
  }

  /** Builder of {@link ChargeAttempt}. */
  public static final class Builder {
    private @Nullable String chargeId;
    private @Nullable Integer attemptNo;
    private @Nullable ChargeAttemptReason attemptReason;
    private @Nullable CustomerAction customerAction;
    private @Nullable String threeDsStatus;
    private @Nullable DeclineClass declineClass;
    private @Nullable String declineCode;
    private @Nullable String providerDeclineCode;
    private @Nullable Boolean retryable;

    private Builder() {}

    /**
     * Sets {@code chargeId}: the charge of the attempt.
     *
     * @param chargeId the value
     * @return this builder
     */
    public Builder chargeId(@Nullable String chargeId) {
      this.chargeId = chargeId;
      return this;
    }

    /**
     * Sets {@code attemptNo}: monotonic attempt number within the payment.
     *
     * @param attemptNo the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder attemptNo(@Nullable Integer attemptNo) {
      this.attemptNo = attemptNo;
      return this;
    }

    /**
     * Sets {@code attemptReason}: why the attempt was made.
     *
     * @param attemptReason the value
     * @return this builder
     */
    public Builder attemptReason(@Nullable ChargeAttemptReason attemptReason) {
      this.attemptReason = attemptReason;
      return this;
    }

    /**
     * Sets {@code customerAction}: what the customer did on this attempt.
     *
     * @param customerAction the value
     * @return this builder
     */
    public Builder customerAction(@Nullable CustomerAction customerAction) {
      this.customerAction = customerAction;
      return this;
    }

    /**
     * Sets {@code threeDsStatus}: 3D Secure status reported by the provider.
     *
     * @param threeDsStatus the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder threeDsStatus(@Nullable String threeDsStatus) {
      this.threeDsStatus = threeDsStatus;
      return this;
    }

    /**
     * Sets {@code declineClass}: class of the decline; {@code null} when the attempt did not fail.
     *
     * @param declineClass the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder declineClass(@Nullable DeclineClass declineClass) {
      this.declineClass = declineClass;
      return this;
    }

    /**
     * Sets {@code declineCode}: platform decline code.
     *
     * @param declineCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder declineCode(@Nullable String declineCode) {
      this.declineCode = declineCode;
      return this;
    }

    /**
     * Sets {@code providerDeclineCode}: raw provider decline code.
     *
     * @param providerDeclineCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder providerDeclineCode(@Nullable String providerDeclineCode) {
      this.providerDeclineCode = providerDeclineCode;
      return this;
    }

    /**
     * Sets {@code retryable}: whether another confirm can make sense (soft declines and provider
     * errors).
     *
     * @param retryable the value
     * @return this builder
     */
    public Builder retryable(boolean retryable) {
      this.retryable = retryable;
      return this;
    }

    /**
     * Builds the {@link ChargeAttempt}.
     *
     * @return a new {@link ChargeAttempt}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ChargeAttempt build() {
      return new ChargeAttempt(
          Models.required(chargeId, "chargeId"),
          attemptNo,
          Models.required(attemptReason, "attemptReason"),
          Models.required(customerAction, "customerAction"),
          threeDsStatus,
          declineClass,
          declineCode,
          providerDeclineCode,
          Models.required(retryable, "retryable"));
    }
  }
}
