package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** A catalog price to sell in a checkout session. */
public final class CheckoutLineItemInput extends Params {
  private CheckoutLineItemInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CheckoutLineItemInput} from its required fields.
   *
   * @param priceId The price.
   * @return a builder
   */
  public static Builder builder(String priceId) {
    return new Builder(priceId);
  }

  /** Builder of {@link CheckoutLineItemInput}. */
  public static final class Builder extends Params.Builder<Builder, CheckoutLineItemInput> {
    private Builder(String priceId) {
      set("price_id", required(priceId, "priceId"));
    }

    /**
     * Sets {@code quantity}: quantity, at least 1. Defaults to 1.
     *
     * @param quantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder quantity(@Nullable Integer quantity) {
      return set("quantity", quantity);
    }

    @Override
    public CheckoutLineItemInput build() {
      return new CheckoutLineItemInput(this);
    }
  }
}
