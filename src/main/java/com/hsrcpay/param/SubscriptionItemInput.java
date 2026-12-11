package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** One recurring item of {@code subscriptions().create(...)}. */
public final class SubscriptionItemInput extends Params {
  private SubscriptionItemInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SubscriptionItemInput} from its required fields.
   *
   * @param priceId The recurring price to bill.
   * @return a builder
   */
  public static Builder builder(String priceId) {
    return new Builder(priceId);
  }

  /** Builder of {@link SubscriptionItemInput}. */
  public static final class Builder extends Params.Builder<Builder, SubscriptionItemInput> {
    private Builder(String priceId) {
      set("price_id", required(priceId, "priceId"));
    }

    /**
     * Sets {@code quantity}: quantity of the price. Defaults to 1.
     *
     * @param quantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder quantity(@Nullable Integer quantity) {
      return set("quantity", quantity);
    }

    /**
     * Sets {@code metadata}: metadata of the item.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public SubscriptionItemInput build() {
      return new SubscriptionItemInput(this);
    }
  }
}
