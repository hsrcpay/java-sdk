package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Revenue of a payment link in one currency.
 *
 * @param currency Currency code.
 * @param amountMinor Revenue in minor units (sent by the API as a decimal string).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentLinkRevenue(
    @JsonProperty(value = "currency", required = true) String currency,
    @JsonFormat(shape = JsonFormat.Shape.STRING)
        @JsonProperty(value = "amount_minor", required = true)
        long amountMinor) {

  /**
   * Starts a {@link PaymentLinkRevenue}.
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
    builder.currency = currency;
    builder.amountMinor = amountMinor;
    return builder;
  }

  /** Builder of {@link PaymentLinkRevenue}. */
  public static final class Builder {
    private @Nullable String currency;
    private @Nullable Long amountMinor;

    private Builder() {}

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
     * Sets {@code amountMinor}: revenue in minor units (sent by the API as a decimal string).
     *
     * @param amountMinor the value
     * @return this builder
     */
    public Builder amountMinor(long amountMinor) {
      this.amountMinor = amountMinor;
      return this;
    }

    /**
     * Builds the {@link PaymentLinkRevenue}.
     *
     * @return a new {@link PaymentLinkRevenue}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentLinkRevenue build() {
      return new PaymentLinkRevenue(
          Models.required(currency, "currency"), Models.required(amountMinor, "amountMinor"));
    }
  }
}
