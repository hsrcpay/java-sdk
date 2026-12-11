package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * What a change would charge or credit right now.
 *
 * @param subscriptionId The subscription that would change.
 * @param changeType What the change does.
 * @param effectiveAt When the change would take effect, ISO 8601.
 * @param prorationBehavior How the change would be prorated.
 * @param currency Currency of the amounts.
 * @param amountDueNow Minor units charged right away on a new invoice.
 * @param creditAmount Minor units added to the customer's credit balance and used on the next
 *     invoices.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SubscriptionChangePreview(
    @JsonProperty(value = "subscription_id", required = true) String subscriptionId,
    @JsonProperty(value = "change_type", required = true) SubscriptionChangeType changeType,
    @JsonProperty(value = "effective_at", required = true) String effectiveAt,
    @JsonProperty(value = "proration_behavior", required = true)
        ProrationBehavior prorationBehavior,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "amount_due_now", required = true) long amountDueNow,
    @JsonProperty(value = "credit_amount", required = true) long creditAmount) {

  /**
   * Starts a {@link SubscriptionChangePreview}.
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
    builder.subscriptionId = subscriptionId;
    builder.changeType = changeType;
    builder.effectiveAt = effectiveAt;
    builder.prorationBehavior = prorationBehavior;
    builder.currency = currency;
    builder.amountDueNow = amountDueNow;
    builder.creditAmount = creditAmount;
    return builder;
  }

  /** Builder of {@link SubscriptionChangePreview}. */
  public static final class Builder {
    private @Nullable String subscriptionId;
    private @Nullable SubscriptionChangeType changeType;
    private @Nullable String effectiveAt;
    private @Nullable ProrationBehavior prorationBehavior;
    private @Nullable Currency currency;
    private @Nullable Long amountDueNow;
    private @Nullable Long creditAmount;

    private Builder() {}

    /**
     * Sets {@code subscriptionId}: the subscription that would change.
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
     * Sets {@code effectiveAt}: when the change would take effect, ISO 8601.
     *
     * @param effectiveAt the value
     * @return this builder
     */
    public Builder effectiveAt(@Nullable String effectiveAt) {
      this.effectiveAt = effectiveAt;
      return this;
    }

    /**
     * Sets {@code prorationBehavior}: how the change would be prorated.
     *
     * @param prorationBehavior the value
     * @return this builder
     */
    public Builder prorationBehavior(@Nullable ProrationBehavior prorationBehavior) {
      this.prorationBehavior = prorationBehavior;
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
     * Sets {@code amountDueNow}: minor units charged right away on a new invoice.
     *
     * @param amountDueNow the value
     * @return this builder
     */
    public Builder amountDueNow(long amountDueNow) {
      this.amountDueNow = amountDueNow;
      return this;
    }

    /**
     * Sets {@code creditAmount}: minor units added to the customer's credit balance and used on the
     * next invoices.
     *
     * @param creditAmount the value
     * @return this builder
     */
    public Builder creditAmount(long creditAmount) {
      this.creditAmount = creditAmount;
      return this;
    }

    /**
     * Builds the {@link SubscriptionChangePreview}.
     *
     * @return a new {@link SubscriptionChangePreview}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public SubscriptionChangePreview build() {
      return new SubscriptionChangePreview(
          Models.required(subscriptionId, "subscriptionId"),
          Models.required(changeType, "changeType"),
          Models.required(effectiveAt, "effectiveAt"),
          Models.required(prorationBehavior, "prorationBehavior"),
          Models.required(currency, "currency"),
          Models.required(amountDueNow, "amountDueNow"),
          Models.required(creditAmount, "creditAmount"));
    }
  }
}
