package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A price of a product. Amounts are in minor units.
 *
 * @param id Price id.
 * @param productId The product this price belongs to.
 * @param lookupKey Key unique per account, for looking the price up.
 * @param name Internal nickname.
 * @param description Description.
 * @param status Lifecycle of the price.
 * @param active Whether {@code status} is {@code active}.
 * @param type One-time or recurring.
 * @param interval Billing period unit; null for one-time prices.
 * @param intervalCount Number of intervals between two bills.
 * @param recurring Billing cadence; null for one-time prices.
 * @param amount Unit amount in minor units. 0 for tiered and customer-chosen prices.
 * @param currency Currency of the amounts.
 * @param taxBehavior Whether the amount includes tax.
 * @param billingScheme Per unit or tiered.
 * @param usageType Licensed or metered.
 * @param meterId Meter of a metered price.
 * @param tiersMode How the tiers apply; null unless tiered.
 * @param tiers Tier table; null unless tiered.
 * @param customUnitAmount Bounds of a payer-chosen amount; null unless the payer chooses.
 * @param transformQuantity Package pricing: how the quantity is divided before billing.
 * @param trialPeriodDays Free trial length in days.
 * @param metadata Catalog metadata.
 * @param archivedAt When the price was archived, ISO 8601.
 * @param createdAt When the price was created, ISO 8601.
 * @param updatedAt When the price last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Price(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "product_id", required = true) String productId,
    @JsonProperty(value = "lookup_key", required = true) String lookupKey,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty("description") @Nullable String description,
    @JsonProperty(value = "status", required = true) PriceStatus status,
    @JsonProperty(value = "active", required = true) boolean active,
    @JsonProperty(value = "type", required = true) PriceType type,
    @JsonProperty("interval") @Nullable PriceInterval interval,
    @JsonProperty(value = "interval_count", required = true) long intervalCount,
    @JsonProperty("recurring") @Nullable PriceRecurring recurring,
    @JsonProperty(value = "amount", required = true) long amount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "tax_behavior", required = true) TaxBehavior taxBehavior,
    @JsonProperty(value = "billing_scheme", required = true) BillingScheme billingScheme,
    @JsonProperty(value = "usage_type", required = true) UsageType usageType,
    @JsonProperty("meter_id") @Nullable String meterId,
    @JsonProperty("tiers_mode") @Nullable TiersMode tiersMode,
    @JsonProperty("tiers") List<PriceTier> tiers,
    @JsonProperty("custom_unit_amount") @Nullable CustomUnitAmount customUnitAmount,
    @JsonProperty("transform_quantity") @Nullable TransformQuantity transformQuantity,
    @JsonProperty("trial_period_days") @Nullable Long trialPeriodDays,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty("archived_at") @Nullable String archivedAt,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public Price {
    tiers = Models.list(tiers);
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link Price}.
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
    builder.productId = productId;
    builder.lookupKey = lookupKey;
    builder.name = name;
    builder.description = description;
    builder.status = status;
    builder.active = active;
    builder.type = type;
    builder.interval = interval;
    builder.intervalCount = intervalCount;
    builder.recurring = recurring;
    builder.amount = amount;
    builder.currency = currency;
    builder.taxBehavior = taxBehavior;
    builder.billingScheme = billingScheme;
    builder.usageType = usageType;
    builder.meterId = meterId;
    builder.tiersMode = tiersMode;
    builder.tiers = tiers;
    builder.customUnitAmount = customUnitAmount;
    builder.transformQuantity = transformQuantity;
    builder.trialPeriodDays = trialPeriodDays;
    builder.metadata = metadata;
    builder.archivedAt = archivedAt;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Price}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String productId;
    private @Nullable String lookupKey;
    private @Nullable String name;
    private @Nullable String description;
    private @Nullable PriceStatus status;
    private @Nullable Boolean active;
    private @Nullable PriceType type;
    private @Nullable PriceInterval interval;
    private @Nullable Long intervalCount;
    private @Nullable PriceRecurring recurring;
    private @Nullable Long amount;
    private @Nullable Currency currency;
    private @Nullable TaxBehavior taxBehavior;
    private @Nullable BillingScheme billingScheme;
    private @Nullable UsageType usageType;
    private @Nullable String meterId;
    private @Nullable TiersMode tiersMode;
    private @Nullable List<PriceTier> tiers;
    private @Nullable CustomUnitAmount customUnitAmount;
    private @Nullable TransformQuantity transformQuantity;
    private @Nullable Long trialPeriodDays;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String archivedAt;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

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
     * Sets {@code productId}: the product this price belongs to.
     *
     * @param productId the value
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      this.productId = productId;
      return this;
    }

    /**
     * Sets {@code lookupKey}: key unique per account, for looking the price up.
     *
     * @param lookupKey the value
     * @return this builder
     */
    public Builder lookupKey(@Nullable String lookupKey) {
      this.lookupKey = lookupKey;
      return this;
    }

    /**
     * Sets {@code name}: internal nickname.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets {@code description}: description.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets {@code status}: lifecycle of the price.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable PriceStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code active}: whether {@code status} is {@code active}.
     *
     * @param active the value
     * @return this builder
     */
    public Builder active(boolean active) {
      this.active = active;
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
     * Sets {@code recurring}: billing cadence; null for one-time prices.
     *
     * @param recurring the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder recurring(@Nullable PriceRecurring recurring) {
      this.recurring = recurring;
      return this;
    }

    /**
     * Sets {@code amount}: unit amount in minor units. 0 for tiered and customer-chosen prices.
     *
     * @param amount the value
     * @return this builder
     */
    public Builder amount(long amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Sets {@code currency}: currency of the amounts.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code taxBehavior}: whether the amount includes tax.
     *
     * @param taxBehavior the value
     * @return this builder
     */
    public Builder taxBehavior(@Nullable TaxBehavior taxBehavior) {
      this.taxBehavior = taxBehavior;
      return this;
    }

    /**
     * Sets {@code billingScheme}: per unit or tiered.
     *
     * @param billingScheme the value
     * @return this builder
     */
    public Builder billingScheme(@Nullable BillingScheme billingScheme) {
      this.billingScheme = billingScheme;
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
     * Sets {@code meterId}: meter of a metered price.
     *
     * @param meterId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder meterId(@Nullable String meterId) {
      this.meterId = meterId;
      return this;
    }

    /**
     * Sets {@code tiersMode}: how the tiers apply; null unless tiered.
     *
     * @param tiersMode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder tiersMode(@Nullable TiersMode tiersMode) {
      this.tiersMode = tiersMode;
      return this;
    }

    /**
     * Sets {@code tiers}: tier table; null unless tiered.
     *
     * @param tiers the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder tiers(@Nullable List<PriceTier> tiers) {
      this.tiers = tiers;
      return this;
    }

    /**
     * Sets {@code customUnitAmount}: bounds of a payer-chosen amount; null unless the payer
     * chooses.
     *
     * @param customUnitAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customUnitAmount(@Nullable CustomUnitAmount customUnitAmount) {
      this.customUnitAmount = customUnitAmount;
      return this;
    }

    /**
     * Sets {@code transformQuantity}: package pricing: how the quantity is divided before billing.
     *
     * @param transformQuantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder transformQuantity(@Nullable TransformQuantity transformQuantity) {
      this.transformQuantity = transformQuantity;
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
     * Sets {@code metadata}: catalog metadata.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code archivedAt}: when the price was archived, ISO 8601.
     *
     * @param archivedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder archivedAt(@Nullable String archivedAt) {
      this.archivedAt = archivedAt;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the price was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the price last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Price}.
     *
     * @return a new {@link Price}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Price build() {
      return new Price(
          Models.required(id, "id"),
          Models.required(productId, "productId"),
          Models.required(lookupKey, "lookupKey"),
          Models.required(name, "name"),
          description,
          Models.required(status, "status"),
          Models.required(active, "active"),
          Models.required(type, "type"),
          interval,
          Models.required(intervalCount, "intervalCount"),
          recurring,
          Models.required(amount, "amount"),
          Models.required(currency, "currency"),
          Models.required(taxBehavior, "taxBehavior"),
          Models.required(billingScheme, "billingScheme"),
          Models.required(usageType, "usageType"),
          meterId,
          tiersMode,
          tiers,
          customUnitAmount,
          transformQuantity,
          trialPeriodDays,
          metadata,
          archivedAt,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
