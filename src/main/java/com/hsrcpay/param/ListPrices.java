package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.PriceStatus;
import com.hsrcpay.model.PriceType;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Filters of {@code prices().list(...)}. */
public final class ListPrices extends Params {
  private ListPrices(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListPrices} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListPrices}
   */
  public static ListPrices empty() {
    return builder().build();
  }

  /** Builder of {@link ListPrices}. */
  public static final class Builder extends Params.Builder<Builder, ListPrices> {
    private Builder() {}

    /**
     * Sets {@code lookup_keys} (sent in the query string): only prices with one of these lookup
     * keys; at most 10. Sent comma separated.
     *
     * @param lookupKeys the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lookupKeys(@Nullable List<String> lookupKeys) {
      return setQuery("lookup_keys", lookupKeys);
    }

    /**
     * Sets {@code account_id}: account to read. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code product_id}: only prices of this product.
     *
     * @param productId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      return set("product_id", productId);
    }

    /**
     * Sets {@code status}: only prices with this status.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable PriceStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code type}: only prices of this type.
     *
     * @param type the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder type(@Nullable PriceType type) {
      return set("type", type);
    }

    /**
     * Sets {@code currency}: only prices in this currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    /**
     * Sets {@code page}: page number, starting at 1.
     *
     * @param page the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder page(@Nullable Integer page) {
      return set("page", page);
    }

    /**
     * Sets {@code limit}: page size.
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    @Override
    public ListPrices build() {
      return new ListPrices(this);
    }
  }
}
