package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The price of a line item, as shown on hosted checkout.
 *
 * @param id Price id.
 * @param type One-time or recurring.
 * @param interval Billing period unit; null for one-time prices.
 * @param intervalCount Number of intervals between two bills.
 * @param usageType Licensed or metered.
 * @param trialPeriodDays Free trial length in days.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CatalogPriceSnapshot(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "type", required = true) PriceType type,
    @JsonProperty("interval") @Nullable BillingInterval interval,
    @JsonProperty(value = "interval_count", required = true) long intervalCount,
    @JsonProperty(value = "usage_type", required = true) UsageType usageType,
    @JsonProperty("trial_period_days") @Nullable Long trialPeriodDays) {

  /**
   * Starts a {@link CatalogPriceSnapshot}.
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
    builder.type = type;
    builder.interval = interval;
    builder.intervalCount = intervalCount;
    builder.usageType = usageType;
    builder.trialPeriodDays = trialPeriodDays;
    return builder;
  }

  /** Builder of {@link CatalogPriceSnapshot}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable PriceType type;
    private @Nullable BillingInterval interval;
    private @Nullable Long intervalCount;
    private @Nullable UsageType usageType;
    private @Nullable Long trialPeriodDays;

    private Builder() {}

    /**
     * Sets {@code id}: price id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code type}: one-time or recurring.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable PriceType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code interval}: billing period unit; null for one-time prices.
     *
     * @param interval the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder interval(@Nullable BillingInterval interval) {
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
     * Builds the {@link CatalogPriceSnapshot}.
     *
     * @return a new {@link CatalogPriceSnapshot}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CatalogPriceSnapshot build() {
      return new CatalogPriceSnapshot(
          Models.required(id, "id"),
          Models.required(type, "type"),
          interval,
          Models.required(intervalCount, "intervalCount"),
          Models.required(usageType, "usageType"),
          trialPeriodDays);
    }
  }
}
