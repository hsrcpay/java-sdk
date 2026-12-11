package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.InvoiceReason;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code invoices().create(...)}. */
public final class CreateInvoice extends Params {
  private CreateInvoice(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateInvoice} from its required fields.
   *
   * @param customerId The customer to bill.
   * @param currency Currency of every amount.
   * @return a builder
   */
  public static Builder builder(String customerId, Currency currency) {
    return new Builder(customerId, currency);
  }

  /** Builder of {@link CreateInvoice}. */
  public static final class Builder extends Params.Builder<Builder, CreateInvoice> {
    private Builder(String customerId, Currency currency) {
      set("customer_id", required(customerId, "customerId"));
      set("currency", required(currency, "currency"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account to attach the invoice to.
     * Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code subscription_id}: the subscription the invoice bills.
     *
     * @param subscriptionId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionId(@Nullable String subscriptionId) {
      return set("subscription_id", subscriptionId);
    }

    /**
     * Sets {@code reason}: why the invoice is created. Defaults to {@code manual}.
     *
     * @param reason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reason(@Nullable InvoiceReason reason) {
      return set("reason", reason);
    }

    /**
     * Sets {@code description}: description shown on the invoice.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      return set("description", description);
    }

    /**
     * Sets {@code metadata}: metadata of the invoice.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code lines}: line items of the draft.
     *
     * @param lines the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lines(@Nullable List<NewInvoiceLine> lines) {
      return set("lines", lines);
    }

    @Override
    public CreateInvoice build() {
      return new CreateInvoice(this);
    }
  }
}
