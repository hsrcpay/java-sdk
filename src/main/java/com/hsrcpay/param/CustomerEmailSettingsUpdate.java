package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Changes of the {@code customer_emails} section. */
public final class CustomerEmailSettingsUpdate extends Params {
  private CustomerEmailSettingsUpdate(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CustomerEmailSettingsUpdate} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link CustomerEmailSettingsUpdate}
   */
  public static CustomerEmailSettingsUpdate empty() {
    return builder().build();
  }

  /** Builder of {@link CustomerEmailSettingsUpdate}. */
  public static final class Builder extends Params.Builder<Builder, CustomerEmailSettingsUpdate> {
    private Builder() {}

    /**
     * Sets {@code enabled}: master switch for every billing email.
     *
     * @param enabled the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder enabled(@Nullable Boolean enabled) {
      return set("enabled", enabled);
    }

    /**
     * Sets {@code invoice_sent}: email when an invoice is sent for payment.
     *
     * @param invoiceSent the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder invoiceSent(@Nullable Boolean invoiceSent) {
      return set("invoice_sent", invoiceSent);
    }

    /**
     * Sets {@code payment_failed}: email when a payment fails.
     *
     * @param paymentFailed the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentFailed(@Nullable Boolean paymentFailed) {
      return set("payment_failed", paymentFailed);
    }

    /**
     * Sets {@code receipt}: email receipt after a payment.
     *
     * @param receipt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder receipt(@Nullable Boolean receipt) {
      return set("receipt", receipt);
    }

    /**
     * Sets {@code trial_ending}: email before a trial ends.
     *
     * @param trialEnding the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder trialEnding(@Nullable Boolean trialEnding) {
      return set("trial_ending", trialEnding);
    }

    /**
     * Sets {@code upcoming_renewal}: email before a renewal.
     *
     * @param upcomingRenewal the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder upcomingRenewal(@Nullable Boolean upcomingRenewal) {
      return set("upcoming_renewal", upcomingRenewal);
    }

    /**
     * Sets {@code subscription_canceled}: email when a subscription is canceled.
     *
     * @param subscriptionCanceled the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionCanceled(@Nullable Boolean subscriptionCanceled) {
      return set("subscription_canceled", subscriptionCanceled);
    }

    @Override
    public CustomerEmailSettingsUpdate build() {
      return new CustomerEmailSettingsUpdate(this);
    }
  }
}
