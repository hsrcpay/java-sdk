package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.BillingScheme;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.PriceInterval;
import com.hsrcpay.model.PriceStatus;
import com.hsrcpay.model.PriceType;
import com.hsrcpay.model.TaxBehavior;
import com.hsrcpay.model.TiersMode;
import com.hsrcpay.model.UsageType;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code products().prices().create(...)}.
 *
 * <p>Structural rules (tiers, intervals, payer-chosen amounts) are checked by the API.
 */
public final class CreatePrice extends Params {
  private CreatePrice(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreatePrice} from its required fields.
   *
   * @param type One-time or recurring.
   * @param currency Currency of the amounts.
   * @return a builder
   */
  public static Builder builder(PriceType type, Currency currency) {
    return new Builder(type, currency);
  }

  /** Builder of {@link CreatePrice}. */
  public static final class Builder extends Params.Builder<Builder, CreatePrice> {
    private Builder(PriceType type, Currency currency) {
      set("type", required(type, "type"));
      set("currency", required(currency, "currency"));
    }

    /**
     * Sets {@code lookup_key}: unique per account. Generated when left out.
     *
     * @param lookupKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lookupKey(@Nullable String lookupKey) {
      return set("lookup_key", lookupKey);
    }

    /**
     * Sets {@code name}: internal nickname. Defaults to the product name.
     *
     * @param name the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      return set("name", name);
    }

    /**
     * Sets {@code description}: description.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      return set("description", description);
    }

    /**
     * Sets {@code status}: {@code Active} (default) or {@code Inactive}.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable PriceStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code interval}: billing period unit of a recurring price.
     *
     * @param interval the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder interval(@Nullable PriceInterval interval) {
      return set("interval", interval);
    }

    /**
     * Sets {@code interval_count}: number of intervals between two bills.
     *
     * @param intervalCount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder intervalCount(@Nullable Long intervalCount) {
      return set("interval_count", intervalCount);
    }

    /**
     * Sets {@code amount}: unit amount in minor units. 0 for tiered or customer-chosen prices.
     *
     * @param amount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amount(@Nullable Long amount) {
      return set("amount", amount);
    }

    /**
     * Sets {@code tax_behavior}: whether the amount includes tax.
     *
     * @param taxBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder taxBehavior(@Nullable TaxBehavior taxBehavior) {
      return set("tax_behavior", taxBehavior);
    }

    /**
     * Sets {@code billing_scheme}: per unit or tiered.
     *
     * @param billingScheme the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder billingScheme(@Nullable BillingScheme billingScheme) {
      return set("billing_scheme", billingScheme);
    }

    /**
     * Sets {@code usage_type}: licensed or metered.
     *
     * @param usageType the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder usageType(@Nullable UsageType usageType) {
      return set("usage_type", usageType);
    }

    /**
     * Sets {@code meter_id}: required for metered usage and refused otherwise. Must be an active
     * meter of the account.
     *
     * @param meterId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder meterId(@Nullable String meterId) {
      return set("meter_id", meterId);
    }

    /**
     * Sets {@code tiers_mode}: how the tiers apply.
     *
     * @param tiersMode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder tiersMode(@Nullable TiersMode tiersMode) {
      return set("tiers_mode", tiersMode);
    }

    /**
     * Sets {@code tiers}: tier table of a tiered price.
     *
     * @param tiers the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder tiers(@Nullable List<PriceTierInput> tiers) {
      return set("tiers", tiers);
    }

    /**
     * Sets {@code custom_unit_amount}: lets the payer choose the amount (one-time prices only).
     *
     * @param customUnitAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customUnitAmount(@Nullable CustomUnitAmountInput customUnitAmount) {
      return set("custom_unit_amount", customUnitAmount);
    }

    /**
     * Sets {@code transform_quantity}: package pricing.
     *
     * @param transformQuantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder transformQuantity(@Nullable TransformQuantityInput transformQuantity) {
      return set("transform_quantity", transformQuantity);
    }

    /**
     * Sets {@code trial_period_days}: free trial length in days.
     *
     * @param trialPeriodDays the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder trialPeriodDays(@Nullable Long trialPeriodDays) {
      return set("trial_period_days", trialPeriodDays);
    }

    /**
     * Sets {@code metadata}: flat scalar values only: up to 50 keys.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code set_as_default}: makes this the default price of the product. Defaults to true
     * when the product has none yet.
     *
     * @param setAsDefault the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder setAsDefault(@Nullable Boolean setAsDefault) {
      return set("set_as_default", setAsDefault);
    }

    @Override
    public CreatePrice build() {
      return new CreatePrice(this);
    }
  }
}
