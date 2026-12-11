package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code billingSettings().update(...)}. Every section is optional. */
public final class UpdateBillingSettings extends Params {
  private UpdateBillingSettings(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateBillingSettings} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateBillingSettings}
   */
  public static UpdateBillingSettings empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateBillingSettings}. */
  public static final class Builder extends Params.Builder<Builder, UpdateBillingSettings> {
    private Builder() {}

    /**
     * Sets {@code account_id} (sent in the query string): account to update. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code collection}: how invoices are collected.
     *
     * @param collection the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder collection(@Nullable CollectionSettingsUpdate collection) {
      return set("collection", collection);
    }

    /**
     * Sets {@code dunning}: retries after a failed payment.
     *
     * @param dunning the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder dunning(@Nullable DunningSettingsUpdate dunning) {
      return set("dunning", dunning);
    }

    /**
     * Sets {@code trial}: trial behavior.
     *
     * @param trial the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder trial(@Nullable TrialSettingsUpdate trial) {
      return set("trial", trial);
    }

    /**
     * Sets {@code renewal}: renewal reminders.
     *
     * @param renewal the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder renewal(@Nullable RenewalSettingsUpdate renewal) {
      return set("renewal", renewal);
    }

    /**
     * Sets {@code proration}: proration of plan changes.
     *
     * @param proration the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder proration(@Nullable ProrationSettingsUpdate proration) {
      return set("proration", proration);
    }

    /**
     * Sets {@code invoice}: invoice numbering.
     *
     * @param invoice the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder invoice(@Nullable InvoiceSettingsUpdate invoice) {
      return set("invoice", invoice);
    }

    /**
     * Sets {@code customer_emails}: billing emails sent to customers.
     *
     * @param customerEmails the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerEmails(@Nullable CustomerEmailSettingsUpdate customerEmails) {
      return set("customer_emails", customerEmails);
    }

    @Override
    public UpdateBillingSettings build() {
      return new UpdateBillingSettings(this);
    }
  }
}
