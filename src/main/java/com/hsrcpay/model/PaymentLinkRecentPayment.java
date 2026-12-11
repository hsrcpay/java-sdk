package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A recent payment of a payment link.
 *
 * @param id Payment id.
 * @param amountMinor Amount in minor units (sent by the API as a decimal string).
 * @param currency Currency code.
 * @param status Status of the payment.
 * @param checkoutSessionId The checkout session of the payment.
 * @param customerLabel Who paid, as shown in the dashboard.
 * @param createdAt When the payment was created, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentLinkRecentPayment(
    @JsonProperty(value = "id", required = true) String id,
    @JsonFormat(shape = JsonFormat.Shape.STRING)
        @JsonProperty(value = "amount_minor", required = true)
        long amountMinor,
    @JsonProperty(value = "currency", required = true) String currency,
    @JsonProperty(value = "status", required = true) String status,
    @JsonProperty("checkout_session_id") @Nullable String checkoutSessionId,
    @JsonProperty("customer_label") @Nullable String customerLabel,
    @JsonProperty(value = "created_at", required = true) String createdAt) {

  /**
   * Starts a {@link PaymentLinkRecentPayment}.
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
    builder.amountMinor = amountMinor;
    builder.currency = currency;
    builder.status = status;
    builder.checkoutSessionId = checkoutSessionId;
    builder.customerLabel = customerLabel;
    builder.createdAt = createdAt;
    return builder;
  }

  /** Builder of {@link PaymentLinkRecentPayment}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable Long amountMinor;
    private @Nullable String currency;
    private @Nullable String status;
    private @Nullable String checkoutSessionId;
    private @Nullable String customerLabel;
    private @Nullable String createdAt;

    private Builder() {}

    /**
     * Sets {@code id}: payment id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code amountMinor}: amount in minor units (sent by the API as a decimal string).
     *
     * @param amountMinor the value
     * @return this builder
     */
    public Builder amountMinor(long amountMinor) {
      this.amountMinor = amountMinor;
      return this;
    }

    /**
     * Sets {@code currency}: currency code.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable String currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code status}: status of the payment.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable String status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code checkoutSessionId}: the checkout session of the payment.
     *
     * @param checkoutSessionId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder checkoutSessionId(@Nullable String checkoutSessionId) {
      this.checkoutSessionId = checkoutSessionId;
      return this;
    }

    /**
     * Sets {@code customerLabel}: who paid, as shown in the dashboard.
     *
     * @param customerLabel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerLabel(@Nullable String customerLabel) {
      this.customerLabel = customerLabel;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the payment was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Builds the {@link PaymentLinkRecentPayment}.
     *
     * @return a new {@link PaymentLinkRecentPayment}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentLinkRecentPayment build() {
      return new PaymentLinkRecentPayment(
          Models.required(id, "id"),
          Models.required(amountMinor, "amountMinor"),
          Models.required(currency, "currency"),
          Models.required(status, "status"),
          checkoutSessionId,
          customerLabel,
          Models.required(createdAt, "createdAt"));
    }
  }
}
