package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code products().features().remove(...)}. */
public final class RemoveProductFeature extends Params {
  private RemoveProductFeature(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RemoveProductFeature} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RemoveProductFeature}
   */
  public static RemoveProductFeature empty() {
    return builder().build();
  }

  /** Builder of {@link RemoveProductFeature}. */
  public static final class Builder extends Params.Builder<Builder, RemoveProductFeature> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account of the product. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code price_id}: removes the override of this price instead of the product-level value.
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      return set("price_id", priceId);
    }

    @Override
    public RemoveProductFeature build() {
      return new RemoveProductFeature(this);
    }
  }
}
