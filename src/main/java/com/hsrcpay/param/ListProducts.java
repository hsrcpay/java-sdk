package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.ProductStatus;
import com.hsrcpay.model.ProductType;
import org.jspecify.annotations.Nullable;

/** Filters of {@code products().list(...)}. */
public final class ListProducts extends Params {
  private ListProducts(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListProducts} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListProducts}
   */
  public static ListProducts empty() {
    return builder().build();
  }

  /** Builder of {@link ListProducts}. */
  public static final class Builder extends Params.Builder<Builder, ListProducts> {
    private Builder() {}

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
     * Sets {@code status}: only products with this status.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable ProductStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code type}: only products of this type.
     *
     * @param type the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder type(@Nullable ProductType type) {
      return set("type", type);
    }

    /**
     * Sets {@code category}: only products in this category.
     *
     * @param category the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder category(@Nullable String category) {
      return set("category", category);
    }

    /**
     * Sets {@code query}: matches the id, name, lookup key or description.
     *
     * @param query the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder query(@Nullable String query) {
      return set("query", query);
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
    public ListProducts build() {
      return new ListProducts(this);
    }
  }
}
