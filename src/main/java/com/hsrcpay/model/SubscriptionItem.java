package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * One recurring price of a subscription.
 *
 * @param id Item id.
 * @param subscriptionId The subscription of the item.
 * @param priceId The billed price.
 * @param status Status of the item.
 * @param quantity Quantity of the price.
 * @param periodStart Start of the current period, ISO 8601.
 * @param periodEnd End of the current period, ISO 8601.
 * @param replacedByItemId The item that replaced this one.
 * @param replacedAt When the item was replaced, ISO 8601.
 * @param canceledAt When the item was canceled, ISO 8601.
 * @param canceledReason Why the item was canceled.
 * @param metadata Metadata of the item.
 * @param createdAt When the item was created, ISO 8601.
 * @param updatedAt When the item last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SubscriptionItem(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "subscription_id", required = true) String subscriptionId,
    @JsonProperty(value = "price_id", required = true) String priceId,
    @JsonProperty(value = "status", required = true) SubscriptionItemStatus status,
    @JsonProperty(value = "quantity", required = true) long quantity,
    @JsonProperty(value = "period_start", required = true) String periodStart,
    @JsonProperty(value = "period_end", required = true) String periodEnd,
    @JsonProperty("replaced_by_item_id") @Nullable String replacedByItemId,
    @JsonProperty("replaced_at") @Nullable String replacedAt,
    @JsonProperty("canceled_at") @Nullable String canceledAt,
    @JsonProperty("canceled_reason") @Nullable String canceledReason,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public SubscriptionItem {
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link SubscriptionItem}.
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
    builder.priceId = priceId;
    builder.status = status;
    builder.quantity = quantity;
    builder.periodStart = periodStart;
    builder.periodEnd = periodEnd;
    builder.replacedByItemId = replacedByItemId;
    builder.replacedAt = replacedAt;
    builder.canceledAt = canceledAt;
    builder.canceledReason = canceledReason;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link SubscriptionItem}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String subscriptionId;
    private @Nullable String priceId;
    private @Nullable SubscriptionItemStatus status;
    private @Nullable Long quantity;
    private @Nullable String periodStart;
    private @Nullable String periodEnd;
    private @Nullable String replacedByItemId;
    private @Nullable String replacedAt;
    private @Nullable String canceledAt;
    private @Nullable String canceledReason;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: item id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code subscriptionId}: the subscription of the item.
     *
     * @param subscriptionId the value
     * @return this builder
     */
    public Builder subscriptionId(@Nullable String subscriptionId) {
      this.subscriptionId = subscriptionId;
      return this;
    }

    /**
     * Sets {@code priceId}: the billed price.
     *
     * @param priceId the value
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      this.priceId = priceId;
      return this;
    }

    /**
     * Sets {@code status}: status of the item.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable SubscriptionItemStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code quantity}: quantity of the price.
     *
     * @param quantity the value
     * @return this builder
     */
    public Builder quantity(long quantity) {
      this.quantity = quantity;
      return this;
    }

    /**
     * Sets {@code periodStart}: start of the current period, ISO 8601.
     *
     * @param periodStart the value
     * @return this builder
     */
    public Builder periodStart(@Nullable String periodStart) {
      this.periodStart = periodStart;
      return this;
    }

    /**
     * Sets {@code periodEnd}: end of the current period, ISO 8601.
     *
     * @param periodEnd the value
     * @return this builder
     */
    public Builder periodEnd(@Nullable String periodEnd) {
      this.periodEnd = periodEnd;
      return this;
    }

    /**
     * Sets {@code replacedByItemId}: the item that replaced this one.
     *
     * @param replacedByItemId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder replacedByItemId(@Nullable String replacedByItemId) {
      this.replacedByItemId = replacedByItemId;
      return this;
    }

    /**
     * Sets {@code replacedAt}: when the item was replaced, ISO 8601.
     *
     * @param replacedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder replacedAt(@Nullable String replacedAt) {
      this.replacedAt = replacedAt;
      return this;
    }

    /**
     * Sets {@code canceledAt}: when the item was canceled, ISO 8601.
     *
     * @param canceledAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder canceledAt(@Nullable String canceledAt) {
      this.canceledAt = canceledAt;
      return this;
    }

    /**
     * Sets {@code canceledReason}: why the item was canceled.
     *
     * @param canceledReason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder canceledReason(@Nullable String canceledReason) {
      this.canceledReason = canceledReason;
      return this;
    }

    /**
     * Sets {@code metadata}: metadata of the item.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the item was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the item last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link SubscriptionItem}.
     *
     * @return a new {@link SubscriptionItem}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public SubscriptionItem build() {
      return new SubscriptionItem(
          Models.required(id, "id"),
          Models.required(subscriptionId, "subscriptionId"),
          Models.required(priceId, "priceId"),
          Models.required(status, "status"),
          Models.required(quantity, "quantity"),
          Models.required(periodStart, "periodStart"),
          Models.required(periodEnd, "periodEnd"),
          replacedByItemId,
          replacedAt,
          canceledAt,
          canceledReason,
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
