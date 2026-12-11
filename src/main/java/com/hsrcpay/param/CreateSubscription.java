package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CollectionBehavior;
import com.hsrcpay.model.Currency;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code subscriptions().create(...)}. */
public final class CreateSubscription extends Params {
  private CreateSubscription(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateSubscription} from its required fields.
   *
   * @param customerId The customer to bill.
   * @param currency Currency of every item.
   * @param items One to 20 recurring items that share one billing cadence.
   * @return a builder
   */
  public static Builder builder(
      String customerId, Currency currency, List<SubscriptionItemInput> items) {
    return new Builder(customerId, currency, items);
  }

  /** Builder of {@link CreateSubscription}. */
  public static final class Builder extends Params.Builder<Builder, CreateSubscription> {
    private Builder(String customerId, Currency currency, List<SubscriptionItemInput> items) {
      set("customer_id", required(customerId, "customerId"));
      set("currency", required(currency, "currency"));
      set("items", required(items, "items"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account to attach the subscription to.
     * Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code payment_method_id}: payment method charged for renewals.
     *
     * @param paymentMethodId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentMethodId(@Nullable String paymentMethodId) {
      return set("payment_method_id", paymentMethodId);
    }

    /**
     * Sets {@code metadata}: metadata of the subscription.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code trial_period_days}: trial length in days (1 to 730). Leave it out for no trial.
     *
     * @param trialPeriodDays the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder trialPeriodDays(@Nullable Integer trialPeriodDays) {
      return set("trial_period_days", trialPeriodDays);
    }

    /**
     * Sets {@code collection_behavior}: overrides the account's default collection behavior for the
     * invoices of this subscription.
     *
     * @param collectionBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder collectionBehavior(@Nullable CollectionBehavior collectionBehavior) {
      return set("collection_behavior", collectionBehavior);
    }

    /**
     * Sets {@code days_until_due}: days until an emailed invoice is due (0 to 365).
     *
     * @param daysUntilDue the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder daysUntilDue(@Nullable Integer daysUntilDue) {
      return set("days_until_due", daysUntilDue);
    }

    @Override
    public CreateSubscription build() {
      return new CreateSubscription(this);
    }
  }
}
