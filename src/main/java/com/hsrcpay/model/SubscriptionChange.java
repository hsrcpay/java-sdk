package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A plan, quantity or item change of a subscription.
 *
 * @param id Change id.
 * @param subscriptionId The changed subscription.
 * @param changeType What the change does.
 * @param oldItemId The item replaced, removed or re-quantified.
 * @param oldPriceId Price before the change.
 * @param newPriceId Price after the change.
 * @param oldQuantity Quantity before the change.
 * @param newQuantity Quantity after the change.
 * @param effectiveAt When the change takes or took effect, ISO 8601.
 * @param expiresAt When a change waiting for its proration invoice ends unpaid, ISO 8601.
 * @param prorationBehavior How the change is prorated.
 * @param prorationAmount Prorated amount in minor units; negative for a credit.
 * @param paymentBehavior What the change does before its proration invoice is paid.
 * @param currency Currency of the amount.
 * @param invoiceId The proration invoice of the change.
 * @param status Status of the change.
 * @param canceledAt When the change was canceled, ISO 8601.
 * @param canceledReason Why the change was canceled.
 * @param supersededById The change that replaced this one.
 * @param createdAt When the change was created, ISO 8601.
 * @param updatedAt When the change last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SubscriptionChange(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "subscription_id", required = true) String subscriptionId,
    @JsonProperty(value = "change_type", required = true) SubscriptionChangeType changeType,
    @JsonProperty("old_item_id") @Nullable String oldItemId,
    @JsonProperty("old_price_id") @Nullable String oldPriceId,
    @JsonProperty("new_price_id") @Nullable String newPriceId,
    @JsonProperty("old_quantity") @Nullable Long oldQuantity,
    @JsonProperty("new_quantity") @Nullable Long newQuantity,
    @JsonProperty(value = "effective_at", required = true) String effectiveAt,
    @JsonProperty("expires_at") @Nullable String expiresAt,
    @JsonProperty(value = "proration_behavior", required = true)
        ProrationBehavior prorationBehavior,
    @JsonProperty("proration_amount") long prorationAmount,
    @JsonProperty(value = "payment_behavior", required = true)
        SubscriptionChangePaymentBehavior paymentBehavior,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty("invoice_id") @Nullable String invoiceId,
    @JsonProperty(value = "status", required = true) SubscriptionChangeStatus status,
    @JsonProperty("canceled_at") @Nullable String canceledAt,
    @JsonProperty("canceled_reason") @Nullable String canceledReason,
    @JsonProperty("superseded_by_id") @Nullable String supersededById,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link SubscriptionChange}.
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
    builder.changeType = changeType;
    builder.oldItemId = oldItemId;
    builder.oldPriceId = oldPriceId;
    builder.newPriceId = newPriceId;
    builder.oldQuantity = oldQuantity;
    builder.newQuantity = newQuantity;
    builder.effectiveAt = effectiveAt;
    builder.expiresAt = expiresAt;
    builder.prorationBehavior = prorationBehavior;
    builder.prorationAmount = prorationAmount;
    builder.paymentBehavior = paymentBehavior;
    builder.currency = currency;
    builder.invoiceId = invoiceId;
    builder.status = status;
    builder.canceledAt = canceledAt;
    builder.canceledReason = canceledReason;
    builder.supersededById = supersededById;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link SubscriptionChange}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String subscriptionId;
    private @Nullable SubscriptionChangeType changeType;
    private @Nullable String oldItemId;
    private @Nullable String oldPriceId;
    private @Nullable String newPriceId;
    private @Nullable Long oldQuantity;
    private @Nullable Long newQuantity;
    private @Nullable String effectiveAt;
    private @Nullable String expiresAt;
    private @Nullable ProrationBehavior prorationBehavior;
    private @Nullable Long prorationAmount;
    private @Nullable SubscriptionChangePaymentBehavior paymentBehavior;
    private @Nullable Currency currency;
    private @Nullable String invoiceId;
    private @Nullable SubscriptionChangeStatus status;
    private @Nullable String canceledAt;
    private @Nullable String canceledReason;
    private @Nullable String supersededById;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: change id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code subscriptionId}: the changed subscription.
     *
     * @param subscriptionId the value
     * @return this builder
     */
    public Builder subscriptionId(@Nullable String subscriptionId) {
      this.subscriptionId = subscriptionId;
      return this;
    }

    /**
     * Sets {@code changeType}: what the change does.
     *
     * @param changeType the value
     * @return this builder
     */
    public Builder changeType(@Nullable SubscriptionChangeType changeType) {
      this.changeType = changeType;
      return this;
    }

    /**
     * Sets {@code oldItemId}: the item replaced, removed or re-quantified.
     *
     * @param oldItemId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder oldItemId(@Nullable String oldItemId) {
      this.oldItemId = oldItemId;
      return this;
    }

    /**
     * Sets {@code oldPriceId}: price before the change.
     *
     * @param oldPriceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder oldPriceId(@Nullable String oldPriceId) {
      this.oldPriceId = oldPriceId;
      return this;
    }

    /**
     * Sets {@code newPriceId}: price after the change.
     *
     * @param newPriceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder newPriceId(@Nullable String newPriceId) {
      this.newPriceId = newPriceId;
      return this;
    }

    /**
     * Sets {@code oldQuantity}: quantity before the change.
     *
     * @param oldQuantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder oldQuantity(@Nullable Long oldQuantity) {
      this.oldQuantity = oldQuantity;
      return this;
    }

    /**
     * Sets {@code newQuantity}: quantity after the change.
     *
     * @param newQuantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder newQuantity(@Nullable Long newQuantity) {
      this.newQuantity = newQuantity;
      return this;
    }

    /**
     * Sets {@code effectiveAt}: when the change takes or took effect, ISO 8601.
     *
     * @param effectiveAt the value
     * @return this builder
     */
    public Builder effectiveAt(@Nullable String effectiveAt) {
      this.effectiveAt = effectiveAt;
      return this;
    }

    /**
     * Sets {@code expiresAt}: when a change waiting for its proration invoice ends unpaid, ISO
     * 8601.
     *
     * @param expiresAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      this.expiresAt = expiresAt;
      return this;
    }

    /**
     * Sets {@code prorationBehavior}: how the change is prorated.
     *
     * @param prorationBehavior the value
     * @return this builder
     */
    public Builder prorationBehavior(@Nullable ProrationBehavior prorationBehavior) {
      this.prorationBehavior = prorationBehavior;
      return this;
    }

    /**
     * Sets {@code prorationAmount}: prorated amount in minor units; negative for a credit.
     *
     * @param prorationAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder prorationAmount(@Nullable Long prorationAmount) {
      this.prorationAmount = prorationAmount;
      return this;
    }

    /**
     * Sets {@code paymentBehavior}: what the change does before its proration invoice is paid.
     *
     * @param paymentBehavior the value
     * @return this builder
     */
    public Builder paymentBehavior(@Nullable SubscriptionChangePaymentBehavior paymentBehavior) {
      this.paymentBehavior = paymentBehavior;
      return this;
    }

    /**
     * Sets {@code currency}: currency of the amount.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code invoiceId}: the proration invoice of the change.
     *
     * @param invoiceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder invoiceId(@Nullable String invoiceId) {
      this.invoiceId = invoiceId;
      return this;
    }

    /**
     * Sets {@code status}: status of the change.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable SubscriptionChangeStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code canceledAt}: when the change was canceled, ISO 8601.
     *
     * @param canceledAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder canceledAt(@Nullable String canceledAt) {
      this.canceledAt = canceledAt;
      return this;
    }

    /**
     * Sets {@code canceledReason}: why the change was canceled.
     *
     * @param canceledReason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder canceledReason(@Nullable String canceledReason) {
      this.canceledReason = canceledReason;
      return this;
    }

    /**
     * Sets {@code supersededById}: the change that replaced this one.
     *
     * @param supersededById the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder supersededById(@Nullable String supersededById) {
      this.supersededById = supersededById;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the change was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the change last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link SubscriptionChange}.
     *
     * @return a new {@link SubscriptionChange}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public SubscriptionChange build() {
      return new SubscriptionChange(
          Models.required(id, "id"),
          Models.required(subscriptionId, "subscriptionId"),
          Models.required(changeType, "changeType"),
          oldItemId,
          oldPriceId,
          newPriceId,
          oldQuantity,
          newQuantity,
          Models.required(effectiveAt, "effectiveAt"),
          expiresAt,
          Models.required(prorationBehavior, "prorationBehavior"),
          prorationAmount == null ? 0L : prorationAmount,
          Models.required(paymentBehavior, "paymentBehavior"),
          Models.required(currency, "currency"),
          invoiceId,
          Models.required(status, "status"),
          canceledAt,
          canceledReason,
          supersededById,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
