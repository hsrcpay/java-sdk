package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * Display snapshot of the catalog product and price a line item sells.
 *
 * @param product The product.
 * @param price The price.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record LineItemCatalog(
    @JsonProperty("product") @Nullable CatalogProductSnapshot product,
    @JsonProperty("price") @Nullable CatalogPriceSnapshot price) {

  /**
   * Starts a {@link LineItemCatalog}.
   *
   * @return a builder with every field unset
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * A builder that starts from this value.
   *
   * @return a builder with the fields of this value
   */
  public Builder toBuilder() {
    Builder builder = new Builder();
    builder.product = product;
    builder.price = price;
    return builder;
  }

  /** Builder of {@link LineItemCatalog}. */
  public static final class Builder {
    private @Nullable CatalogProductSnapshot product;
    private @Nullable CatalogPriceSnapshot price;

    private Builder() {}

    /**
     * Sets {@code product}: the product.
     *
     * @param product the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder product(@Nullable CatalogProductSnapshot product) {
      this.product = product;
      return this;
    }

    /**
     * Sets {@code price}: the price.
     *
     * @param price the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder price(@Nullable CatalogPriceSnapshot price) {
      this.price = price;
      return this;
    }

    /**
     * Builds the {@link LineItemCatalog}.
     *
     * @return a new {@link LineItemCatalog}
     */
    public LineItemCatalog build() {
      return new LineItemCatalog(product, price);
    }
  }
}
