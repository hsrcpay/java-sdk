package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code subscriptions().changes().cancel(...)}. */
public final class CancelSubscriptionChange extends Params {
  private CancelSubscriptionChange(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CancelSubscriptionChange} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link CancelSubscriptionChange}
   */
  public static CancelSubscriptionChange empty() {
    return builder().build();
  }

  /** Builder of {@link CancelSubscriptionChange}. */
  public static final class Builder extends Params.Builder<Builder, CancelSubscriptionChange> {
    private Builder() {}

    /**
     * Sets {@code canceled_reason}: why the change is canceled (up to 500 characters).
     *
     * @param canceledReason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder canceledReason(@Nullable String canceledReason) {
      return set("canceled_reason", canceledReason);
    }

    @Override
    public CancelSubscriptionChange build() {
      return new CancelSubscriptionChange(this);
    }
  }
}
