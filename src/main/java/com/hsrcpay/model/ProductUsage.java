package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * What references a product.
 *
 * @param productId The product.
 * @param prices Number of prices.
 * @param payments Number of payments.
 * @param charges Number of charges.
 * @param checkoutSessionLineItems Number of checkout session line items.
 * @param paymentLinkLineItems Number of payment link line items.
 * @param invoiceLineItems Number of invoice line items.
 * @param deletable False once anything references the product; archive it instead.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductUsage(
    @JsonProperty(value = "product_id", required = true) String productId,
    @JsonProperty(value = "prices", required = true) long prices,
    @JsonProperty(value = "payments", required = true) long payments,
    @JsonProperty(value = "charges", required = true) long charges,
    @JsonProperty(value = "checkout_session_line_items", required = true)
        long checkoutSessionLineItems,
    @JsonProperty(value = "payment_link_line_items", required = true) long paymentLinkLineItems,
    @JsonProperty(value = "invoice_line_items", required = true) long invoiceLineItems,
    @JsonProperty(value = "deletable", required = true) boolean deletable) {

  /**
   * Starts a {@link ProductUsage}.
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
    builder.productId = productId;
    builder.prices = prices;
    builder.payments = payments;
    builder.charges = charges;
    builder.checkoutSessionLineItems = checkoutSessionLineItems;
    builder.paymentLinkLineItems = paymentLinkLineItems;
    builder.invoiceLineItems = invoiceLineItems;
    builder.deletable = deletable;
    return builder;
  }

  /** Builder of {@link ProductUsage}. */
  public static final class Builder {
    private @Nullable String productId;
    private @Nullable Long prices;
    private @Nullable Long payments;
    private @Nullable Long charges;
    private @Nullable Long checkoutSessionLineItems;
    private @Nullable Long paymentLinkLineItems;
    private @Nullable Long invoiceLineItems;
    private @Nullable Boolean deletable;

    private Builder() {}

    /**
     * Sets {@code productId}: the product.
     *
     * @param productId the value
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      this.productId = productId;
      return this;
    }

    /**
     * Sets {@code prices}: number of prices.
     *
     * @param prices the value
     * @return this builder
     */
    public Builder prices(long prices) {
      this.prices = prices;
      return this;
    }

    /**
     * Sets {@code payments}: number of payments.
     *
     * @param payments the value
     * @return this builder
     */
    public Builder payments(long payments) {
      this.payments = payments;
      return this;
    }

    /**
     * Sets {@code charges}: number of charges.
     *
     * @param charges the value
     * @return this builder
     */
    public Builder charges(long charges) {
      this.charges = charges;
      return this;
    }

    /**
     * Sets {@code checkoutSessionLineItems}: number of checkout session line items.
     *
     * @param checkoutSessionLineItems the value
     * @return this builder
     */
    public Builder checkoutSessionLineItems(long checkoutSessionLineItems) {
      this.checkoutSessionLineItems = checkoutSessionLineItems;
      return this;
    }

    /**
     * Sets {@code paymentLinkLineItems}: number of payment link line items.
     *
     * @param paymentLinkLineItems the value
     * @return this builder
     */
    public Builder paymentLinkLineItems(long paymentLinkLineItems) {
      this.paymentLinkLineItems = paymentLinkLineItems;
      return this;
    }

    /**
     * Sets {@code invoiceLineItems}: number of invoice line items.
     *
     * @param invoiceLineItems the value
     * @return this builder
     */
    public Builder invoiceLineItems(long invoiceLineItems) {
      this.invoiceLineItems = invoiceLineItems;
      return this;
    }

    /**
     * Sets {@code deletable}: false once anything references the product; archive it instead.
     *
     * @param deletable the value
     * @return this builder
     */
    public Builder deletable(boolean deletable) {
      this.deletable = deletable;
      return this;
    }

    /**
     * Builds the {@link ProductUsage}.
     *
     * @return a new {@link ProductUsage}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ProductUsage build() {
      return new ProductUsage(
          Models.required(productId, "productId"),
          Models.required(prices, "prices"),
          Models.required(payments, "payments"),
          Models.required(charges, "charges"),
          Models.required(checkoutSessionLineItems, "checkoutSessionLineItems"),
          Models.required(paymentLinkLineItems, "paymentLinkLineItems"),
          Models.required(invoiceLineItems, "invoiceLineItems"),
          Models.required(deletable, "deletable"));
    }
  }
}
