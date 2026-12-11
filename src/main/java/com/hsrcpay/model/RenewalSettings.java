package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Renewal reminders.
 *
 * @param reminderDaysBefore Days before a renewal to notify the customer; 0 disables. Only for
 *     periods of three months or more.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RenewalSettings(
    @JsonProperty(value = "reminder_days_before", required = true) int reminderDaysBefore) {

  /**
   * Starts a {@link RenewalSettings}.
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
    builder.reminderDaysBefore = reminderDaysBefore;
    return builder;
  }

  /** Builder of {@link RenewalSettings}. */
  public static final class Builder {
    private @Nullable Integer reminderDaysBefore;

    private Builder() {}

    /**
     * Sets {@code reminderDaysBefore}: days before a renewal to notify the customer; 0 disables.
     * Only for periods of three months or more.
     *
     * @param reminderDaysBefore the value
     * @return this builder
     */
    public Builder reminderDaysBefore(int reminderDaysBefore) {
      this.reminderDaysBefore = reminderDaysBefore;
      return this;
    }

    /**
     * Builds the {@link RenewalSettings}.
     *
     * @return a new {@link RenewalSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RenewalSettings build() {
      return new RenewalSettings(Models.required(reminderDaysBefore, "reminderDaysBefore"));
    }
  }
}
