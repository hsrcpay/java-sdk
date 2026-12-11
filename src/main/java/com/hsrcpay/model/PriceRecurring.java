package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Billing cadence of a recurring price.
 *
 * @param interval Billing period unit.
 * @param intervalCount Number of intervals between two bills.
 * @param usageType Licensed or metered.
 * @param trialPeriodDays Free trial length in days.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PriceRecurring(
    @JsonProperty(value = "interval", required = true) PriceInterval interval,
    @JsonProperty(value = "interval_count", required = true) long intervalCount,
    @JsonProperty(value = "usage_type", required = true) UsageType usageType,
    @JsonProperty("trial_period_days") @Nullable Long trialPeriodDays) {

  /**
   * Starts a {@link PriceRecurring}.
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
    builder.interval = interval;
    builder.intervalCount = intervalCount;
    builder.usageType = usageType;
    builder.trialPeriodDays = trialPeriodDays;
    return builder;
  }

  /** Builder of {@link PriceRecurring}. */
  public static final class Builder {
    private @Nullable PriceInterval interval;
    private @Nullable Long intervalCount;
    private @Nullable UsageType usageType;
    private @Nullable Long trialPeriodDays;

    private Builder() {}

    /**
     * Sets {@code interval}: billing period unit.
     *
     * @param interval the value
     * @return this builder
     */
    public Builder interval(@Nullable PriceInterval interval) {
      this.interval = interval;
      return this;
    }

    /**
     * Sets {@code intervalCount}: number of intervals between two bills.
     *
     * @param intervalCount the value
     * @return this builder
     */
    public Builder intervalCount(long intervalCount) {
      this.intervalCount = intervalCount;
      return this;
    }

    /**
     * Sets {@code usageType}: licensed or metered.
     *
     * @param usageType the value
     * @return this builder
     */
    public Builder usageType(@Nullable UsageType usageType) {
      this.usageType = usageType;
      return this;
    }

    /**
     * Sets {@code trialPeriodDays}: free trial length in days.
     *
     * @param trialPeriodDays the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder trialPeriodDays(@Nullable Long trialPeriodDays) {
      this.trialPeriodDays = trialPeriodDays;
      return this;
    }

    /**
     * Builds the {@link PriceRecurring}.
     *
     * @return a new {@link PriceRecurring}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PriceRecurring build() {
      return new PriceRecurring(
          Models.required(interval, "interval"),
          Models.required(intervalCount, "intervalCount"),
          Models.required(usageType, "usageType"),
          trialPeriodDays);
    }
  }
}
