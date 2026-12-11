package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One line of a payment link. Amounts are in minor units.
 *
 * @param id Line item id.
 * @param paymentLinkId The payment link.
 * @param productId Catalog product.
 * @param priceId Catalog price.
 * @param name Name shown to the payer.
 * @param description Description.
 * @param unitAmount Amount per unit.
 * @param currency Currency of the amount.
 * @param quantity Quantity.
 * @param displayOrder Position in the list.
 * @param createdAt When the line was created, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentLinkLineItem(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "payment_link_id", required = true) String paymentLinkId,
    @JsonProperty("product_id") @Nullable String productId,
    @JsonProperty("price_id") @Nullable String priceId,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty("description") @Nullable String description,
    @JsonProperty(value = "unit_amount", required = true) long unitAmount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "quantity", required = true) long quantity,
    @JsonProperty("display_order") long displayOrder,
    @JsonProperty(value = "created_at", required = true) String createdAt) {

  /**
   * Starts a {@link PaymentLinkLineItem}.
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
    builder.paymentLinkId = paymentLinkId;
    builder.productId = productId;
    builder.priceId = priceId;
    builder.name = name;
    builder.description = description;
    builder.unitAmount = unitAmount;
    builder.currency = currency;
    builder.quantity = quantity;
    builder.displayOrder = displayOrder;
    builder.createdAt = createdAt;
    return builder;
  }

  /** Builder of {@link PaymentLinkLineItem}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String paymentLinkId;
    private @Nullable String productId;
    private @Nullable String priceId;
    private @Nullable String name;
    private @Nullable String description;
    private @Nullable Long unitAmount;
    private @Nullable Currency currency;
    private @Nullable Long quantity;
    private @Nullable Long displayOrder;
    private @Nullable String createdAt;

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
     * Sets {@code paymentLinkId}: the payment link.
     *
     * @param paymentLinkId the value
     * @return this builder
     */
    public Builder paymentLinkId(@Nullable String paymentLinkId) {
      this.paymentLinkId = paymentLinkId;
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
     * Sets {@code currency}: currency of the amount.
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
     * Builds the {@link PaymentLinkLineItem}.
     *
     * @return a new {@link PaymentLinkLineItem}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentLinkLineItem build() {
      return new PaymentLinkLineItem(
          Models.required(id, "id"),
          Models.required(paymentLinkId, "paymentLinkId"),
          productId,
          priceId,
          Models.required(name, "name"),
          description,
          Models.required(unitAmount, "unitAmount"),
          Models.required(currency, "currency"),
          Models.required(quantity, "quantity"),
          displayOrder == null ? 0L : displayOrder,
          Models.required(createdAt, "createdAt"));
    }
  }
}
