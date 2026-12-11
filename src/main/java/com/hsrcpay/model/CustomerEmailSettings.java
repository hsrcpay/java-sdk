package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Billing emails sent to the merchant's customers.
 *
 * @param enabled Master switch for every billing email.
 * @param invoiceSent Email when an invoice is sent for payment.
 * @param paymentFailed Email when a payment fails.
 * @param receipt Email receipt after a payment.
 * @param trialEnding Email before a trial ends.
 * @param upcomingRenewal Email before a renewal.
 * @param subscriptionCanceled Email when a subscription is canceled.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CustomerEmailSettings(
    @JsonProperty(value = "enabled", required = true) boolean enabled,
    @JsonProperty(value = "invoice_sent", required = true) boolean invoiceSent,
    @JsonProperty(value = "payment_failed", required = true) boolean paymentFailed,
    @JsonProperty(value = "receipt", required = true) boolean receipt,
    @JsonProperty(value = "trial_ending", required = true) boolean trialEnding,
    @JsonProperty(value = "upcoming_renewal", required = true) boolean upcomingRenewal,
    @JsonProperty(value = "subscription_canceled", required = true) boolean subscriptionCanceled) {

  /**
   * Starts a {@link CustomerEmailSettings}.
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
    builder.enabled = enabled;
    builder.invoiceSent = invoiceSent;
    builder.paymentFailed = paymentFailed;
    builder.receipt = receipt;
    builder.trialEnding = trialEnding;
    builder.upcomingRenewal = upcomingRenewal;
    builder.subscriptionCanceled = subscriptionCanceled;
    return builder;
  }

  /** Builder of {@link CustomerEmailSettings}. */
  public static final class Builder {
    private @Nullable Boolean enabled;
    private @Nullable Boolean invoiceSent;
    private @Nullable Boolean paymentFailed;
    private @Nullable Boolean receipt;
    private @Nullable Boolean trialEnding;
    private @Nullable Boolean upcomingRenewal;
    private @Nullable Boolean subscriptionCanceled;

    private Builder() {}

    /**
     * Sets {@code enabled}: master switch for every billing email.
     *
     * @param enabled the value
     * @return this builder
     */
    public Builder enabled(boolean enabled) {
      this.enabled = enabled;
      return this;
    }

    /**
     * Sets {@code invoiceSent}: email when an invoice is sent for payment.
     *
     * @param invoiceSent the value
     * @return this builder
     */
    public Builder invoiceSent(boolean invoiceSent) {
      this.invoiceSent = invoiceSent;
      return this;
    }

    /**
     * Sets {@code paymentFailed}: email when a payment fails.
     *
     * @param paymentFailed the value
     * @return this builder
     */
    public Builder paymentFailed(boolean paymentFailed) {
      this.paymentFailed = paymentFailed;
      return this;
    }

    /**
     * Sets {@code receipt}: email receipt after a payment.
     *
     * @param receipt the value
     * @return this builder
     */
    public Builder receipt(boolean receipt) {
      this.receipt = receipt;
      return this;
    }

    /**
     * Sets {@code trialEnding}: email before a trial ends.
     *
     * @param trialEnding the value
     * @return this builder
     */
    public Builder trialEnding(boolean trialEnding) {
      this.trialEnding = trialEnding;
      return this;
    }

    /**
     * Sets {@code upcomingRenewal}: email before a renewal.
     *
     * @param upcomingRenewal the value
     * @return this builder
     */
    public Builder upcomingRenewal(boolean upcomingRenewal) {
      this.upcomingRenewal = upcomingRenewal;
      return this;
    }

    /**
     * Sets {@code subscriptionCanceled}: email when a subscription is canceled.
     *
     * @param subscriptionCanceled the value
     * @return this builder
     */
    public Builder subscriptionCanceled(boolean subscriptionCanceled) {
      this.subscriptionCanceled = subscriptionCanceled;
      return this;
    }

    /**
     * Builds the {@link CustomerEmailSettings}.
     *
     * @return a new {@link CustomerEmailSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CustomerEmailSettings build() {
      return new CustomerEmailSettings(
          Models.required(enabled, "enabled"),
          Models.required(invoiceSent, "invoiceSent"),
          Models.required(paymentFailed, "paymentFailed"),
          Models.required(receipt, "receipt"),
          Models.required(trialEnding, "trialEnding"),
          Models.required(upcomingRenewal, "upcomingRenewal"),
          Models.required(subscriptionCanceled, "subscriptionCanceled"));
    }
  }
}
