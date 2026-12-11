package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The current payment of a session, on hosted checkout reads.
 *
 * @param id Payment id.
 * @param status Status of the payment, such as {@code SUCCEEDED}.
 * @param nextAction What the payer has to do next (3D Secure, a redirect, a QR code, a transfer),
 *     if anything.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CheckoutSessionPayment(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "status", required = true) PaymentStatus status,
    @JsonProperty("next_action") @Nullable NextAction nextAction) {

  /**
   * Starts a {@link CheckoutSessionPayment}.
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
    builder.status = status;
    builder.nextAction = nextAction;
    return builder;
  }

  /** Builder of {@link CheckoutSessionPayment}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable PaymentStatus status;
    private @Nullable NextAction nextAction;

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
     * Sets {@code status}: status of the payment, such as {@code SUCCEEDED}.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable PaymentStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code nextAction}: what the payer has to do next (3D Secure, a redirect, a QR code, a
     * transfer), if anything.
     *
     * @param nextAction the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder nextAction(@Nullable NextAction nextAction) {
      this.nextAction = nextAction;
      return this;
    }

    /**
     * Builds the {@link CheckoutSessionPayment}.
     *
     * @return a new {@link CheckoutSessionPayment}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CheckoutSessionPayment build() {
      return new CheckoutSessionPayment(
          Models.required(id, "id"), Models.required(status, "status"), nextAction);
    }
  }
}
