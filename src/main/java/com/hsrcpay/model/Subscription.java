package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A customer billed for one or more recurring prices.
 *
 * @param id Subscription id.
 * @param accountId Account the subscription belongs to.
 * @param customerId The billed customer.
 * @param paymentMethodId Payment method charged for renewals.
 * @param currency Currency of every item.
 * @param status Status of the subscription.
 * @param startDate When the subscription started, ISO 8601.
 * @param endDate When the subscription ended, ISO 8601.
 * @param trialStartAt Start of the trial, ISO 8601.
 * @param trialEndAt End of the trial, ISO 8601.
 * @param billingCycleAnchor Renewals are aligned to this instant, ISO 8601.
 * @param collectionBehavior How invoices are collected; {@code null} uses the account's billing
 *     settings.
 * @param daysUntilDue Days until an emailed invoice is due; {@code null} uses the account's billing
 *     settings.
 * @param trialWillEndNotifiedAt When the customer was told that the trial ends, ISO 8601.
 * @param renewalReminderSentFor The renewal the last reminder was sent for, ISO 8601.
 * @param cancelAtPeriodEnd Whether the subscription ends at the end of the current period.
 * @param canceledAt When the subscription was canceled, ISO 8601.
 * @param canceledReason Why the subscription was canceled.
 * @param metadata Metadata of the subscription.
 * @param createdAt When the subscription was created, ISO 8601.
 * @param updatedAt When the subscription last changed, ISO 8601.
 * @param items Items of the subscription, including replaced and canceled ones.
 * @param dunningState Retry state after a failed payment.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Subscription(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "customer_id", required = true) String customerId,
    @JsonProperty("payment_method_id") @Nullable String paymentMethodId,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "status", required = true) SubscriptionStatus status,
    @JsonProperty(value = "start_date", required = true) String startDate,
    @JsonProperty("end_date") @Nullable String endDate,
    @JsonProperty("trial_start_at") @Nullable String trialStartAt,
    @JsonProperty("trial_end_at") @Nullable String trialEndAt,
    @JsonProperty("billing_cycle_anchor") @Nullable String billingCycleAnchor,
    @JsonProperty("collection_behavior") @Nullable CollectionBehavior collectionBehavior,
    @JsonProperty("days_until_due") @Nullable Long daysUntilDue,
    @JsonProperty("trial_will_end_notified_at") @Nullable String trialWillEndNotifiedAt,
    @JsonProperty("renewal_reminder_sent_for") @Nullable String renewalReminderSentFor,
    @JsonProperty("cancel_at_period_end") boolean cancelAtPeriodEnd,
    @JsonProperty("canceled_at") @Nullable String canceledAt,
    @JsonProperty("canceled_reason") @Nullable String canceledReason,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("items") List<SubscriptionItem> items,
    @JsonProperty("dunning_state") @Nullable SubscriptionDunningState dunningState) {

  /** Copies collections so the record stays immutable. */
  public Subscription {
    metadata = Models.map(metadata);
    items = Models.list(items);
  }

  /**
   * Starts a {@link Subscription}.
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
    builder.accountId = accountId;
    builder.customerId = customerId;
    builder.paymentMethodId = paymentMethodId;
    builder.currency = currency;
    builder.status = status;
    builder.startDate = startDate;
    builder.endDate = endDate;
    builder.trialStartAt = trialStartAt;
    builder.trialEndAt = trialEndAt;
    builder.billingCycleAnchor = billingCycleAnchor;
    builder.collectionBehavior = collectionBehavior;
    builder.daysUntilDue = daysUntilDue;
    builder.trialWillEndNotifiedAt = trialWillEndNotifiedAt;
    builder.renewalReminderSentFor = renewalReminderSentFor;
    builder.cancelAtPeriodEnd = cancelAtPeriodEnd;
    builder.canceledAt = canceledAt;
    builder.canceledReason = canceledReason;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.items = items;
    builder.dunningState = dunningState;
    return builder;
  }

  /** Builder of {@link Subscription}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String customerId;
    private @Nullable String paymentMethodId;
    private @Nullable Currency currency;
    private @Nullable SubscriptionStatus status;
    private @Nullable String startDate;
    private @Nullable String endDate;
    private @Nullable String trialStartAt;
    private @Nullable String trialEndAt;
    private @Nullable String billingCycleAnchor;
    private @Nullable CollectionBehavior collectionBehavior;
    private @Nullable Long daysUntilDue;
    private @Nullable String trialWillEndNotifiedAt;
    private @Nullable String renewalReminderSentFor;
    private @Nullable Boolean cancelAtPeriodEnd;
    private @Nullable String canceledAt;
    private @Nullable String canceledReason;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable List<SubscriptionItem> items;
    private @Nullable SubscriptionDunningState dunningState;

    private Builder() {}

    /**
     * Sets {@code id}: subscription id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the subscription belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code customerId}: the billed customer.
     *
     * @param customerId the value
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code paymentMethodId}: payment method charged for renewals.
     *
     * @param paymentMethodId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentMethodId(@Nullable String paymentMethodId) {
      this.paymentMethodId = paymentMethodId;
      return this;
    }

    /**
     * Sets {@code currency}: currency of every item.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code status}: status of the subscription.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable SubscriptionStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code startDate}: when the subscription started, ISO 8601.
     *
     * @param startDate the value
     * @return this builder
     */
    public Builder startDate(@Nullable String startDate) {
      this.startDate = startDate;
      return this;
    }

    /**
     * Sets {@code endDate}: when the subscription ended, ISO 8601.
     *
     * @param endDate the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder endDate(@Nullable String endDate) {
      this.endDate = endDate;
      return this;
    }

    /**
     * Sets {@code trialStartAt}: start of the trial, ISO 8601.
     *
     * @param trialStartAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder trialStartAt(@Nullable String trialStartAt) {
      this.trialStartAt = trialStartAt;
      return this;
    }

    /**
     * Sets {@code trialEndAt}: end of the trial, ISO 8601.
     *
     * @param trialEndAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder trialEndAt(@Nullable String trialEndAt) {
      this.trialEndAt = trialEndAt;
      return this;
    }

    /**
     * Sets {@code billingCycleAnchor}: renewals are aligned to this instant, ISO 8601.
     *
     * @param billingCycleAnchor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder billingCycleAnchor(@Nullable String billingCycleAnchor) {
      this.billingCycleAnchor = billingCycleAnchor;
      return this;
    }

    /**
     * Sets {@code collectionBehavior}: how invoices are collected; {@code null} uses the account's
     * billing settings.
     *
     * @param collectionBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder collectionBehavior(@Nullable CollectionBehavior collectionBehavior) {
      this.collectionBehavior = collectionBehavior;
      return this;
    }

    /**
     * Sets {@code daysUntilDue}: days until an emailed invoice is due; {@code null} uses the
     * account's billing settings.
     *
     * @param daysUntilDue the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder daysUntilDue(@Nullable Long daysUntilDue) {
      this.daysUntilDue = daysUntilDue;
      return this;
    }

    /**
     * Sets {@code trialWillEndNotifiedAt}: when the customer was told that the trial ends, ISO
     * 8601.
     *
     * @param trialWillEndNotifiedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder trialWillEndNotifiedAt(@Nullable String trialWillEndNotifiedAt) {
      this.trialWillEndNotifiedAt = trialWillEndNotifiedAt;
      return this;
    }

    /**
     * Sets {@code renewalReminderSentFor}: the renewal the last reminder was sent for, ISO 8601.
     *
     * @param renewalReminderSentFor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder renewalReminderSentFor(@Nullable String renewalReminderSentFor) {
      this.renewalReminderSentFor = renewalReminderSentFor;
      return this;
    }

    /**
     * Sets {@code cancelAtPeriodEnd}: whether the subscription ends at the end of the current
     * period.
     *
     * @param cancelAtPeriodEnd the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cancelAtPeriodEnd(@Nullable Boolean cancelAtPeriodEnd) {
      this.cancelAtPeriodEnd = cancelAtPeriodEnd;
      return this;
    }

    /**
     * Sets {@code canceledAt}: when the subscription was canceled, ISO 8601.
     *
     * @param canceledAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder canceledAt(@Nullable String canceledAt) {
      this.canceledAt = canceledAt;
      return this;
    }

    /**
     * Sets {@code canceledReason}: why the subscription was canceled.
     *
     * @param canceledReason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder canceledReason(@Nullable String canceledReason) {
      this.canceledReason = canceledReason;
      return this;
    }

    /**
     * Sets {@code metadata}: metadata of the subscription.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the subscription was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the subscription last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code items}: items of the subscription, including replaced and canceled ones.
     *
     * @param items the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder items(@Nullable List<SubscriptionItem> items) {
      this.items = items;
      return this;
    }

    /**
     * Sets {@code dunningState}: retry state after a failed payment.
     *
     * @param dunningState the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder dunningState(@Nullable SubscriptionDunningState dunningState) {
      this.dunningState = dunningState;
      return this;
    }

    /**
     * Builds the {@link Subscription}.
     *
     * @return a new {@link Subscription}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Subscription build() {
      return new Subscription(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(customerId, "customerId"),
          paymentMethodId,
          Models.required(currency, "currency"),
          Models.required(status, "status"),
          Models.required(startDate, "startDate"),
          endDate,
          trialStartAt,
          trialEndAt,
          billingCycleAnchor,
          collectionBehavior,
          daysUntilDue,
          trialWillEndNotifiedAt,
          renewalReminderSentFor,
          cancelAtPeriodEnd == null ? false : cancelAtPeriodEnd,
          canceledAt,
          canceledReason,
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          items,
          dunningState);
    }
  }
}
