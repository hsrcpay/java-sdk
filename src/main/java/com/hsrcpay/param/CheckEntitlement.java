package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code entitlements().check(...)}. Give exactly one of {@code customer_id} or
 * {@code customer_external_reference}.
 */
public final class CheckEntitlement extends Params {
  private CheckEntitlement(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CheckEntitlement} from its required fields.
   *
   * @param lookupKey Lookup key of the feature.
   * @return a builder
   */
  public static Builder builder(String lookupKey) {
    return new Builder(lookupKey);
  }

  /** Builder of {@link CheckEntitlement}. */
  public static final class Builder extends Params.Builder<Builder, CheckEntitlement> {
    private Builder(String lookupKey) {
      set("lookup_key", required(lookupKey, "lookupKey"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account to check in. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code customer_id}: customer id.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      return set("customer_id", customerId);
    }

    /**
     * Sets {@code customer_external_reference}: your own id of the customer, instead of {@code
     * customer_id}.
     *
     * @param customerExternalReference the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerExternalReference(@Nullable String customerExternalReference) {
      return set("customer_external_reference", customerExternalReference);
    }

    /**
     * Sets {@code quantity}: units the customer wants to use. Defaults to 1.
     *
     * @param quantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder quantity(@Nullable Long quantity) {
      return set("quantity", quantity);
    }

    /**
     * Sets {@code current_usage}: capacity features only: how many units are in use now.
     *
     * @param currentUsage the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currentUsage(@Nullable Long currentUsage) {
      return set("current_usage", currentUsage);
    }

    /**
     * Sets {@code consume}: records the credit consumption when the check passes. Needs {@code
     * idempotency_key}.
     *
     * @param consume the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder consume(@Nullable Boolean consume) {
      return set("consume", consume);
    }

    /**
     * Sets {@code idempotency_key}: required with {@code consume}. Repeating the key replays the
     * first result and debits once.
     *
     * @param idempotencyKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder idempotencyKey(@Nullable String idempotencyKey) {
      return set("idempotency_key", idempotencyKey);
    }

    @Override
    public CheckEntitlement build() {
      return new CheckEntitlement(this);
    }
  }
}
