package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The result of {@code open}.
 *
 * @param checkoutSession The new checkout session.
 * @param redirectUrl Hosted checkout URL to send the payer to.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record OpenedPaymentLink(
    @JsonProperty(value = "checkout_session", required = true) CheckoutSession checkoutSession,
    @JsonProperty(value = "redirect_url", required = true) String redirectUrl) {

  /**
   * Starts a {@link OpenedPaymentLink}.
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
    builder.checkoutSession = checkoutSession;
    builder.redirectUrl = redirectUrl;
    return builder;
  }

  /** Builder of {@link OpenedPaymentLink}. */
  public static final class Builder {
    private @Nullable CheckoutSession checkoutSession;
    private @Nullable String redirectUrl;

    private Builder() {}

    /**
     * Sets {@code checkoutSession}: the new checkout session.
     *
     * @param checkoutSession the value
     * @return this builder
     */
    public Builder checkoutSession(@Nullable CheckoutSession checkoutSession) {
      this.checkoutSession = checkoutSession;
      return this;
    }

    /**
     * Sets {@code redirectUrl}: hosted checkout URL to send the payer to.
     *
     * @param redirectUrl the value
     * @return this builder
     */
    public Builder redirectUrl(@Nullable String redirectUrl) {
      this.redirectUrl = redirectUrl;
      return this;
    }

    /**
     * Builds the {@link OpenedPaymentLink}.
     *
     * @return a new {@link OpenedPaymentLink}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public OpenedPaymentLink build() {
      return new OpenedPaymentLink(
          Models.required(checkoutSession, "checkoutSession"),
          Models.required(redirectUrl, "redirectUrl"));
    }
  }
}
