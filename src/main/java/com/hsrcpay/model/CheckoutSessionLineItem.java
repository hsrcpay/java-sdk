package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One line of a checkout session. Amounts are in minor units.
 *
 * @param id Line item id.
 * @param checkoutSessionId The session.
 * @param sourceType Custom line or catalog price.
 * @param productId Catalog product.
 * @param priceId Catalog price.
 * @param name Name shown to the payer.
 * @param description Description.
 * @param unitAmount Amount per unit.
 * @param currency Currency of the amounts.
 * @param quantity Quantity.
 * @param subtotal {@code unit_amount} times {@code quantity}.
 * @param displayOrder Position in the list.
 * @param createdAt When the line was created, ISO 8601.
 * @param catalog Display snapshot of the catalog product and price, on hosted checkout reads; null
 *     for custom lines.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CheckoutSessionLineItem(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "checkout_session_id", required = true) String checkoutSessionId,
    @JsonProperty(value = "source_type", required = true) LineItemSourceType sourceType,
    @JsonProperty("product_id") @Nullable String productId,
    @JsonProperty("price_id") @Nullable String priceId,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty("description") @Nullable String description,
    @JsonProperty(value = "unit_amount", required = true) long unitAmount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "quantity", required = true) long quantity,
    @JsonProperty(value = "subtotal", required = true) long subtotal,
    @JsonProperty("display_order") @Nullable Long displayOrder,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty("catalog") @Nullable LineItemCatalog catalog) {

  /**
   * Starts a {@link CheckoutSessionLineItem}.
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
    builder.id = id;
    builder.checkoutSessionId = checkoutSessionId;
    builder.sourceType = sourceType;
    builder.productId = productId;
    builder.priceId = priceId;
    builder.name = name;
    builder.description = description;
    builder.unitAmount = unitAmount;
    builder.currency = currency;
    builder.quantity = quantity;
    builder.subtotal = subtotal;
    builder.displayOrder = displayOrder;
    builder.createdAt = createdAt;
    builder.catalog = catalog;
    return builder;
  }

  /** Builder of {@link CheckoutSessionLineItem}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String checkoutSessionId;
    private @Nullable LineItemSourceType sourceType;
    private @Nullable String productId;
    private @Nullable String priceId;
    private @Nullable String name;
    private @Nullable String description;
    private @Nullable Long unitAmount;
    private @Nullable Currency currency;
    private @Nullable Long quantity;
    private @Nullable Long subtotal;
    private @Nullable Long displayOrder;
    private @Nullable String createdAt;
    private @Nullable LineItemCatalog catalog;

    private Builder() {}

    /**
     * Sets {@code id}: line item id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code checkoutSessionId}: the session.
     *
     * @param checkoutSessionId the value
     * @return this builder
     */
    public Builder checkoutSessionId(@Nullable String checkoutSessionId) {
      this.checkoutSessionId = checkoutSessionId;
      return this;
    }

    /**
     * Sets {@code sourceType}: custom line or catalog price.
     *
     * @param sourceType the value
     * @return this builder
     */
    public Builder sourceType(@Nullable LineItemSourceType sourceType) {
      this.sourceType = sourceType;
      return this;
    }

    /**
     * Sets {@code productId}: catalog product.
     *
     * @param productId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      this.productId = productId;
      return this;
    }

    /**
     * Sets {@code priceId}: catalog price.
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      this.priceId = priceId;
      return this;
    }

    /**
     * Sets {@code name}: name shown to the payer.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets {@code description}: description.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets {@code unitAmount}: amount per unit.
     *
     * @param unitAmount the value
     * @return this builder
     */
    public Builder unitAmount(long unitAmount) {
      this.unitAmount = unitAmount;
      return this;
    }

    /**
     * Sets {@code currency}: currency of the amounts.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code quantity}: quantity.
     *
     * @param quantity the value
     * @return this builder
     */
    public Builder quantity(long quantity) {
      this.quantity = quantity;
      return this;
    }

    /**
     * Sets {@code subtotal}: {@code unit_amount} times {@code quantity}.
     *
     * @param subtotal the value
     * @return this builder
     */
    public Builder subtotal(long subtotal) {
      this.subtotal = subtotal;
      return this;
    }

    /**
     * Sets {@code displayOrder}: position in the list.
     *
     * @param displayOrder the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder displayOrder(@Nullable Long displayOrder) {
      this.displayOrder = displayOrder;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the line was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code catalog}: display snapshot of the catalog product and price, on hosted checkout
     * reads; null for custom lines.
     *
     * @param catalog the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder catalog(@Nullable LineItemCatalog catalog) {
      this.catalog = catalog;
      return this;
    }

    /**
     * Builds the {@link CheckoutSessionLineItem}.
     *
     * @return a new {@link CheckoutSessionLineItem}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CheckoutSessionLineItem build() {
      return new CheckoutSessionLineItem(
          Models.required(id, "id"),
          Models.required(checkoutSessionId, "checkoutSessionId"),
          Models.required(sourceType, "sourceType"),
          productId,
          priceId,
          Models.required(name, "name"),
          description,
          Models.required(unitAmount, "unitAmount"),
          Models.required(currency, "currency"),
          Models.required(quantity, "quantity"),
          Models.required(subtotal, "subtotal"),
          displayOrder,
          Models.required(createdAt, "createdAt"),
          catalog);
    }
  }
}
