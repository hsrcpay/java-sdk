package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.EntitlementValue;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code products().features().set(...)}. */
public final class SetProductFeature extends Params {
  private SetProductFeature(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SetProductFeature} from its required fields.
   *
   * @param value The value to grant; its kind must match the feature type.
   * @return a builder
   */
  public static Builder builder(EntitlementValue value) {
    return new Builder(value);
  }

  /** Builder of {@link SetProductFeature}. */
  public static final class Builder extends Params.Builder<Builder, SetProductFeature> {
    private Builder(EntitlementValue value) {
      set("value", required(value, "value"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account of the product, sent as a query
     * parameter. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code price_id}: unset or {@code null}: the product-level value. A price id: an
     * override for that price only.
     *
     * @param priceId the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      return setNullable("price_id", priceId);
    }

    @Override
    public SetProductFeature build() {
      return new SetProductFeature(this);
    }
  }
}
