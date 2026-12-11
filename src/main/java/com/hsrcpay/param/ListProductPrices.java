package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.PriceStatus;
import com.hsrcpay.model.PriceType;
import org.jspecify.annotations.Nullable;

/** Filters of {@code products().prices().list(...)}. */
public final class ListProductPrices extends Params {
  private ListProductPrices(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListProductPrices} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListProductPrices}
   */
  public static ListProductPrices empty() {
    return builder().build();
  }

  /** Builder of {@link ListProductPrices}. */
  public static final class Builder extends Params.Builder<Builder, ListProductPrices> {
    private Builder() {}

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
    public ListProductPrices build() {
      return new ListProductPrices(this);
    }
  }
}
