package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The result of {@code payments().confirm(...)}.
 *
 * @param payment The payment after the confirm, with its charges.
 * @param confirmResult What the confirm did.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ConfirmedPayment(
    @JsonProperty(value = "payment", required = true) Payment payment,
    @JsonProperty(value = "confirmResult", required = true) ConfirmResult confirmResult) {

  /**
   * Starts a {@link ConfirmedPayment}.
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
    builder.payment = payment;
    builder.confirmResult = confirmResult;
    return builder;
  }

  /** Builder of {@link ConfirmedPayment}. */
  public static final class Builder {
    private @Nullable Payment payment;
    private @Nullable ConfirmResult confirmResult;

    private Builder() {}

    /**
     * Sets {@code payment}: the payment after the confirm, with its charges.
     *
     * @param payment the value
     * @return this builder
     */
    public Builder payment(@Nullable Payment payment) {
      this.payment = payment;
      return this;
    }

    /**
     * Sets {@code confirmResult}: what the confirm did.
     *
     * @param confirmResult the value
     * @return this builder
     */
    public Builder confirmResult(@Nullable ConfirmResult confirmResult) {
      this.confirmResult = confirmResult;
      return this;
    }

    /**
     * Builds the {@link ConfirmedPayment}.
     *
     * @return a new {@link ConfirmedPayment}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ConfirmedPayment build() {
      return new ConfirmedPayment(
          Models.required(payment, "payment"), Models.required(confirmResult, "confirmResult"));
    }
  }
}
