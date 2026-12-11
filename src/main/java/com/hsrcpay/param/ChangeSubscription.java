package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.ProrationBehavior;
import com.hsrcpay.model.SubscriptionChangePaymentBehavior;
import com.hsrcpay.model.SubscriptionChangeTiming;
import com.hsrcpay.model.SubscriptionChangeType;
import org.jspecify.annotations.Nullable;

/**
 * A change of {@code subscriptions().changes().preview(...)} and {@code
 * subscriptions().changes().schedule(...)}.
 */
public final class ChangeSubscription extends Params {
  private ChangeSubscription(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ChangeSubscription} from its required fields.
   *
   * @param changeType What the change does.
   * @return a builder
   */
  public static Builder builder(SubscriptionChangeType changeType) {
    return new Builder(changeType);
  }

  /** Builder of {@link ChangeSubscription}. */
  public static final class Builder extends Params.Builder<Builder, ChangeSubscription> {
    private Builder(SubscriptionChangeType changeType) {
      set("change_type", required(changeType, "changeType"));
    }

    /**
     * Sets {@code item_id}: the item being replaced, removed or re-quantified.
     *
     * @param itemId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder itemId(@Nullable String itemId) {
      return set("item_id", itemId);
    }

    /**
     * Sets {@code price_id}: the new price (add or replace).
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      return set("price_id", priceId);
    }

    /**
     * Sets {@code quantity}: new quantity (1 to 1,000,000); defaults to 1 on add and to the current
     * quantity on replace.
     *
     * @param quantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder quantity(@Nullable Integer quantity) {
      return set("quantity", quantity);
    }

    /**
     * Sets {@code timing}: when the change takes effect. Defaults to {@code immediate}.
     *
     * @param timing the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder timing(@Nullable SubscriptionChangeTiming timing) {
      return set("timing", timing);
    }

    /**
     * Sets {@code proration_behavior}: defaults to the account's billing settings. Ignored for
     * period-end changes and during a trial.
     *
     * @param prorationBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder prorationBehavior(@Nullable ProrationBehavior prorationBehavior) {
      return set("proration_behavior", prorationBehavior);
    }

    /**
     * Sets {@code payment_behavior}: what an immediate change that owes money does before its
     * invoice is paid. Defaults to {@code pending_if_incomplete}.
     *
     * @param paymentBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentBehavior(@Nullable SubscriptionChangePaymentBehavior paymentBehavior) {
      return set("payment_behavior", paymentBehavior);
    }

    @Override
    public ChangeSubscription build() {
      return new ChangeSubscription(this);
    }
  }
}
