package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code subscriptions().cancel(...)}. */
public final class CancelSubscription extends Params {
  private CancelSubscription(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CancelSubscription} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link CancelSubscription}
   */
  public static CancelSubscription empty() {
    return builder().build();
  }

  /** Builder of {@link CancelSubscription}. */
  public static final class Builder extends Params.Builder<Builder, CancelSubscription> {
    private Builder() {}

    /**
     * Sets {@code cancel_at_period_end}: end the subscription at the end of the current period
     * instead of now. Defaults to false.
     *
     * @param cancelAtPeriodEnd the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cancelAtPeriodEnd(@Nullable Boolean cancelAtPeriodEnd) {
      return set("cancel_at_period_end", cancelAtPeriodEnd);
    }

    /**
     * Sets {@code canceled_reason}: why the subscription is canceled (up to 500 characters).
     *
     * @param canceledReason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder canceledReason(@Nullable String canceledReason) {
      return set("canceled_reason", canceledReason);
    }

    /**
     * Sets {@code prorate}: immediate cancel only: credit the customer for the unused part of the
     * paid period.
     *
     * @param prorate the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder prorate(@Nullable Boolean prorate) {
      return set("prorate", prorate);
    }

    @Override
    public CancelSubscription build() {
      return new CancelSubscription(this);
    }
  }
}
