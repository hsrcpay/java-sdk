package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The billing defaults of an account.
 *
 * @param collection How invoices are collected.
 * @param dunning Retries after a failed payment.
 * @param trial Trial behavior.
 * @param renewal Renewal reminders.
 * @param proration Proration of plan changes.
 * @param invoice Invoice numbering.
 * @param customerEmails Billing emails sent to customers.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record BillingSettings(
    @JsonProperty(value = "collection", required = true) CollectionSettings collection,
    @JsonProperty(value = "dunning", required = true) DunningSettings dunning,
    @JsonProperty(value = "trial", required = true) TrialSettings trial,
    @JsonProperty(value = "renewal", required = true) RenewalSettings renewal,
    @JsonProperty(value = "proration", required = true) ProrationSettings proration,
    @JsonProperty(value = "invoice", required = true) InvoiceSettings invoice,
    @JsonProperty(value = "customer_emails", required = true)
        CustomerEmailSettings customerEmails) {

  /**
   * Starts a {@link BillingSettings}.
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
    builder.collection = collection;
    builder.dunning = dunning;
    builder.trial = trial;
    builder.renewal = renewal;
    builder.proration = proration;
    builder.invoice = invoice;
    builder.customerEmails = customerEmails;
    return builder;
  }

  /** Builder of {@link BillingSettings}. */
  public static final class Builder {
    private @Nullable CollectionSettings collection;
    private @Nullable DunningSettings dunning;
    private @Nullable TrialSettings trial;
    private @Nullable RenewalSettings renewal;
    private @Nullable ProrationSettings proration;
    private @Nullable InvoiceSettings invoice;
    private @Nullable CustomerEmailSettings customerEmails;

    private Builder() {}

    /**
     * Sets {@code collection}: how invoices are collected.
     *
     * @param collection the value
     * @return this builder
     */
    public Builder collection(@Nullable CollectionSettings collection) {
      this.collection = collection;
      return this;
    }

    /**
     * Sets {@code dunning}: retries after a failed payment.
     *
     * @param dunning the value
     * @return this builder
     */
    public Builder dunning(@Nullable DunningSettings dunning) {
      this.dunning = dunning;
      return this;
    }

    /**
     * Sets {@code trial}: trial behavior.
     *
     * @param trial the value
     * @return this builder
     */
    public Builder trial(@Nullable TrialSettings trial) {
      this.trial = trial;
      return this;
    }

    /**
     * Sets {@code renewal}: renewal reminders.
     *
     * @param renewal the value
     * @return this builder
     */
    public Builder renewal(@Nullable RenewalSettings renewal) {
      this.renewal = renewal;
      return this;
    }

    /**
     * Sets {@code proration}: proration of plan changes.
     *
     * @param proration the value
     * @return this builder
     */
    public Builder proration(@Nullable ProrationSettings proration) {
      this.proration = proration;
      return this;
    }

    /**
     * Sets {@code invoice}: invoice numbering.
     *
     * @param invoice the value
     * @return this builder
     */
    public Builder invoice(@Nullable InvoiceSettings invoice) {
      this.invoice = invoice;
      return this;
    }

    /**
     * Sets {@code customerEmails}: billing emails sent to customers.
     *
     * @param customerEmails the value
     * @return this builder
     */
    public Builder customerEmails(@Nullable CustomerEmailSettings customerEmails) {
      this.customerEmails = customerEmails;
      return this;
    }

    /**
     * Builds the {@link BillingSettings}.
     *
     * @return a new {@link BillingSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public BillingSettings build() {
      return new BillingSettings(
          Models.required(collection, "collection"),
          Models.required(dunning, "dunning"),
          Models.required(trial, "trial"),
          Models.required(renewal, "renewal"),
          Models.required(proration, "proration"),
          Models.required(invoice, "invoice"),
          Models.required(customerEmails, "customerEmails"));
    }
  }
}
