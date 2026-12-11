package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * One line of an invoice.
 *
 * @param id Line id.
 * @param invoiceId The invoice of the line.
 * @param type Type of the line.
 * @param description Description of the line.
 * @param quantity Whole units; {@code null} on a metered line with fractional usage (read {@code
 *     quantity_decimal}).
 * @param quantityDecimal Exact quantity of a metered line as a decimal string (up to 9 decimals);
 *     {@code null} on licensed lines.
 * @param unitAmount Price of one unit in minor units.
 * @param amount Amount of the line in minor units; negative on credits and discounts.
 * @param currency Currency of the amounts.
 * @param subscriptionId The subscription the line bills.
 * @param subscriptionItemId The subscription item the line bills.
 * @param priceId The billed price.
 * @param periodStart Start of the billed period, ISO 8601.
 * @param periodEnd End of the billed period, ISO 8601.
 * @param meterId Usage and overage lines: the meter the quantity was read from.
 * @param usageQuantity Usage and overage lines: the billed quantity scaled by 10^9 (1.5 units is
 *     {@code 1500000000}). Read {@code quantity_decimal} for the exact value.
 * @param usagePeriodStart Usage and overage lines: start of the usage window, ISO 8601.
 * @param usagePeriodEnd Usage and overage lines: end of the usage window, ISO 8601.
 * @param metadata Metadata of the line.
 * @param createdAt When the line was created, ISO 8601.
 * @param updatedAt When the line last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record InvoiceLineItem(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "invoice_id", required = true) String invoiceId,
    @JsonProperty(value = "type", required = true) InvoiceLineType type,
    @JsonProperty(value = "description", required = true) String description,
    @JsonProperty("quantity") @Nullable Long quantity,
    @JsonProperty("quantity_decimal") @Nullable String quantityDecimal,
    @JsonProperty("unit_amount") @Nullable Long unitAmount,
    @JsonProperty(value = "amount", required = true) long amount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty("subscription_id") @Nullable String subscriptionId,
    @JsonProperty("subscription_item_id") @Nullable String subscriptionItemId,
    @JsonProperty("price_id") @Nullable String priceId,
    @JsonProperty("period_start") @Nullable String periodStart,
    @JsonProperty("period_end") @Nullable String periodEnd,
    @JsonProperty("meter_id") @Nullable String meterId,
    @JsonProperty("usage_quantity") @Nullable Double usageQuantity,
    @JsonProperty("usage_period_start") @Nullable String usagePeriodStart,
    @JsonProperty("usage_period_end") @Nullable String usagePeriodEnd,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public InvoiceLineItem {
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link InvoiceLineItem}.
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
    builder.invoiceId = invoiceId;
    builder.type = type;
    builder.description = description;
    builder.quantity = quantity;
    builder.quantityDecimal = quantityDecimal;
    builder.unitAmount = unitAmount;
    builder.amount = amount;
    builder.currency = currency;
    builder.subscriptionId = subscriptionId;
    builder.subscriptionItemId = subscriptionItemId;
    builder.priceId = priceId;
    builder.periodStart = periodStart;
    builder.periodEnd = periodEnd;
    builder.meterId = meterId;
    builder.usageQuantity = usageQuantity;
    builder.usagePeriodStart = usagePeriodStart;
    builder.usagePeriodEnd = usagePeriodEnd;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link InvoiceLineItem}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String invoiceId;
    private @Nullable InvoiceLineType type;
    private @Nullable String description;
    private @Nullable Long quantity;
    private @Nullable String quantityDecimal;
    private @Nullable Long unitAmount;
    private @Nullable Long amount;
    private @Nullable Currency currency;
    private @Nullable String subscriptionId;
    private @Nullable String subscriptionItemId;
    private @Nullable String priceId;
    private @Nullable String periodStart;
    private @Nullable String periodEnd;
    private @Nullable String meterId;
    private @Nullable Double usageQuantity;
    private @Nullable String usagePeriodStart;
    private @Nullable String usagePeriodEnd;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: line id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code invoiceId}: the invoice of the line.
     *
     * @param invoiceId the value
     * @return this builder
     */
    public Builder invoiceId(@Nullable String invoiceId) {
      this.invoiceId = invoiceId;
      return this;
    }

    /**
     * Sets {@code type}: type of the line.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable InvoiceLineType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code description}: description of the line.
     *
     * @param description the value
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets {@code quantity}: whole units; {@code null} on a metered line with fractional usage
     * (read {@code quantity_decimal}).
     *
     * @param quantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder quantity(@Nullable Long quantity) {
      this.quantity = quantity;
      return this;
    }

    /**
     * Sets {@code quantityDecimal}: exact quantity of a metered line as a decimal string (up to 9
     * decimals); {@code null} on licensed lines.
     *
     * @param quantityDecimal the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder quantityDecimal(@Nullable String quantityDecimal) {
      this.quantityDecimal = quantityDecimal;
      return this;
    }

    /**
     * Sets {@code unitAmount}: price of one unit in minor units.
     *
     * @param unitAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitAmount(@Nullable Long unitAmount) {
      this.unitAmount = unitAmount;
      return this;
    }

    /**
     * Sets {@code amount}: amount of the line in minor units; negative on credits and discounts.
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
     * Sets {@code subscriptionId}: the subscription the line bills.
     *
     * @param subscriptionId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionId(@Nullable String subscriptionId) {
      this.subscriptionId = subscriptionId;
      return this;
    }

    /**
     * Sets {@code subscriptionItemId}: the subscription item the line bills.
     *
     * @param subscriptionItemId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionItemId(@Nullable String subscriptionItemId) {
      this.subscriptionItemId = subscriptionItemId;
      return this;
    }

    /**
     * Sets {@code priceId}: the billed price.
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      this.priceId = priceId;
      return this;
    }

    /**
     * Sets {@code periodStart}: start of the billed period, ISO 8601.
     *
     * @param periodStart the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder periodStart(@Nullable String periodStart) {
      this.periodStart = periodStart;
      return this;
    }

    /**
     * Sets {@code periodEnd}: end of the billed period, ISO 8601.
     *
     * @param periodEnd the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder periodEnd(@Nullable String periodEnd) {
      this.periodEnd = periodEnd;
      return this;
    }

    /**
     * Sets {@code meterId}: usage and overage lines: the meter the quantity was read from.
     *
     * @param meterId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder meterId(@Nullable String meterId) {
      this.meterId = meterId;
      return this;
    }

    /**
     * Sets {@code usageQuantity}: usage and overage lines: the billed quantity scaled by 10^9 (1.5
     * units is {@code 1500000000}). Read {@code quantity_decimal} for the exact value.
     *
     * @param usageQuantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder usageQuantity(@Nullable Double usageQuantity) {
      this.usageQuantity = usageQuantity;
      return this;
    }

    /**
     * Sets {@code usagePeriodStart}: usage and overage lines: start of the usage window, ISO 8601.
     *
     * @param usagePeriodStart the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder usagePeriodStart(@Nullable String usagePeriodStart) {
      this.usagePeriodStart = usagePeriodStart;
      return this;
    }

    /**
     * Sets {@code usagePeriodEnd}: usage and overage lines: end of the usage window, ISO 8601.
     *
     * @param usagePeriodEnd the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder usagePeriodEnd(@Nullable String usagePeriodEnd) {
      this.usagePeriodEnd = usagePeriodEnd;
      return this;
    }

    /**
     * Sets {@code metadata}: metadata of the line.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the line was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the line last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link InvoiceLineItem}.
     *
     * @return a new {@link InvoiceLineItem}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public InvoiceLineItem build() {
      return new InvoiceLineItem(
          Models.required(id, "id"),
          Models.required(invoiceId, "invoiceId"),
          Models.required(type, "type"),
          Models.required(description, "description"),
          quantity,
          quantityDecimal,
          unitAmount,
          Models.required(amount, "amount"),
          Models.required(currency, "currency"),
          subscriptionId,
          subscriptionItemId,
          priceId,
          periodStart,
          periodEnd,
          meterId,
          usageQuantity,
          usagePeriodStart,
          usagePeriodEnd,
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
