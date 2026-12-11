package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Trial behavior.
 *
 * @param endWithoutPaymentMethod What happens when a trial ends without a saved payment method.
 * @param reminderDaysBefore Days before the trial end to notify the customer; 0 disables the
 *     reminder.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record TrialSettings(
    @JsonProperty(value = "end_without_payment_method", required = true)
        TrialEndAction endWithoutPaymentMethod,
    @JsonProperty(value = "reminder_days_before", required = true) int reminderDaysBefore) {

  /**
   * Starts a {@link TrialSettings}.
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
    builder.endWithoutPaymentMethod = endWithoutPaymentMethod;
    builder.reminderDaysBefore = reminderDaysBefore;
    return builder;
  }

  /** Builder of {@link TrialSettings}. */
  public static final class Builder {
    private @Nullable TrialEndAction endWithoutPaymentMethod;
    private @Nullable Integer reminderDaysBefore;

    private Builder() {}

    /**
     * Sets {@code endWithoutPaymentMethod}: what happens when a trial ends without a saved payment
     * method.
     *
     * @param endWithoutPaymentMethod the value
     * @return this builder
     */
    public Builder endWithoutPaymentMethod(@Nullable TrialEndAction endWithoutPaymentMethod) {
      this.endWithoutPaymentMethod = endWithoutPaymentMethod;
      return this;
    }

    /**
     * Sets {@code reminderDaysBefore}: days before the trial end to notify the customer; 0 disables
     * the reminder.
     *
     * @param reminderDaysBefore the value
     * @return this builder
     */
    public Builder reminderDaysBefore(int reminderDaysBefore) {
      this.reminderDaysBefore = reminderDaysBefore;
      return this;
    }

    /**
     * Builds the {@link TrialSettings}.
     *
     * @return a new {@link TrialSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public TrialSettings build() {
      return new TrialSettings(
          Models.required(endWithoutPaymentMethod, "endWithoutPaymentMethod"),
          Models.required(reminderDaysBefore, "reminderDaysBefore"));
    }
  }
}
