package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The result of {@code prepare}.
 *
 * @param checkoutSession The session, now {@code PROCESSING}.
 * @param payment The payment to confirm with {@code payments().confirm(...)}. The API sends it as
 *     stored, not in the shape of {@code Payment}, so it is kept as JSON: read its {@code id}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PreparedCheckout(
    @JsonProperty(value = "checkout_session", required = true) CheckoutSession checkoutSession,
    @JsonProperty(value = "payment", required = true) JsonNode payment) {

  /**
   * Starts a {@link PreparedCheckout}.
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
    builder.payment = payment;
    return builder;
  }

  /** Builder of {@link PreparedCheckout}. */
  public static final class Builder {
    private @Nullable CheckoutSession checkoutSession;
    private @Nullable JsonNode payment;

    private Builder() {}

    /**
     * Sets {@code checkoutSession}: the session, now {@code PROCESSING}.
     *
     * @param checkoutSession the value
     * @return this builder
     */
    public Builder checkoutSession(@Nullable CheckoutSession checkoutSession) {
      this.checkoutSession = checkoutSession;
      return this;
    }

    /**
     * Sets {@code payment}: the payment to confirm with {@code payments().confirm(...)}. The API
     * sends it as stored, not in the shape of {@code Payment}, so it is kept as JSON: read its
     * {@code id}.
     *
     * @param payment the value
     * @return this builder
     */
    public Builder payment(@Nullable JsonNode payment) {
      this.payment = payment;
      return this;
    }

    /**
     * Builds the {@link PreparedCheckout}.
     *
     * @return a new {@link PreparedCheckout}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PreparedCheckout build() {
      return new PreparedCheckout(
          Models.required(checkoutSession, "checkoutSession"), Models.required(payment, "payment"));
    }
  }
}
