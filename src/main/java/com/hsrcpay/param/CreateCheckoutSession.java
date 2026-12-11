package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code checkoutSessions().create(...)}. Give either {@code line_items}, or both
 * {@code amount} and {@code url}.
 */
public final class CreateCheckoutSession extends Params {
  private CreateCheckoutSession(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateCheckoutSession} from its required fields.
   *
   * @param currency Currency of the session.
   * @return a builder
   */
  public static Builder builder(Currency currency) {
    return new Builder(currency);
  }

  /** Builder of {@link CreateCheckoutSession}. */
  public static final class Builder extends Params.Builder<Builder, CreateCheckoutSession> {
    private Builder(Currency currency) {
      set("currency", required(currency, "currency"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): owning account, sent as a query
     * parameter. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code customer_id}: existing customer to pre-fill.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      return set("customer_id", customerId);
    }

    /**
     * Sets {@code amount}: amount in minor units. Required unless {@code line_items} is given.
     *
     * @param amount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amount(@Nullable Long amount) {
      return set("amount", amount);
    }

    /**
     * Sets {@code url}: hosted page URL the payer opens. Required unless {@code line_items} is
     * given.
     *
     * @param url the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder url(@Nullable String url) {
      return set("url", url);
    }

    /**
     * Sets {@code line_items}: catalog prices to sell. The total is their sum; a paid recurring
     * price makes it a subscription.
     *
     * @param lineItems the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lineItems(@Nullable List<CheckoutLineItemInput> lineItems) {
      return set("line_items", lineItems);
    }

    /**
     * Sets {@code success_url}: where the payer is sent after paying.
     *
     * @param successUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder successUrl(@Nullable String successUrl) {
      return set("success_url", successUrl);
    }

    /**
     * Sets {@code cancel_url}: where the payer is sent when leaving.
     *
     * @param cancelUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cancelUrl(@Nullable String cancelUrl) {
      return set("cancel_url", cancelUrl);
    }

    /**
     * Sets {@code return_url}: redirect after completion or cancel.
     *
     * @param returnUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder returnUrl(@Nullable String returnUrl) {
      return set("return_url", returnUrl);
    }

    /**
     * Sets {@code metadata}: free-form metadata, echoed on webhooks and receipts.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code expires_at}: when the session expires, ISO 8601. Defaults to 10 minutes from now.
     *
     * @param expiresAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      return set("expires_at", expiresAt);
    }

    @Override
    public CreateCheckoutSession build() {
      return new CreateCheckoutSession(this);
    }
  }
}
