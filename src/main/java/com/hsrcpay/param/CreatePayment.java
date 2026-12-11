package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.PaymentPreferences;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code payments().create(...)}. Every field is optional. */
public final class CreatePayment extends Params {
  private CreatePayment(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreatePayment} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link CreatePayment}
   */
  public static CreatePayment empty() {
    return builder().build();
  }

  /** Builder of {@link CreatePayment}. */
  public static final class Builder extends Params.Builder<Builder, CreatePayment> {
    private Builder() {}

    /**
     * Sets {@code account_id} (sent in the query string): account that owns the new payment.
     * Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code amount}: amount in minor units, at least 10. Leave it out when {@code price_id}
     * sets the amount.
     *
     * @param amount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amount(@Nullable Long amount) {
      return set("amount", amount);
    }

    /**
     * Sets {@code currency}: currency. Defaults to the account's default currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    /**
     * Sets {@code customer_id}: existing customer to attach.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      return set("customer_id", customerId);
    }

    /**
     * Sets {@code product_id}: catalog product this payment sells.
     *
     * @param productId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      return set("product_id", productId);
    }

    /**
     * Sets {@code price_id}: catalog price this payment sells. Without {@code amount}, its unit
     * amount is charged.
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      return set("price_id", priceId);
    }

    /**
     * Sets {@code preferences}: what the payment asks for.
     *
     * @param preferences the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder preferences(@Nullable PaymentPreferences preferences) {
      return set("preferences", preferences);
    }

    /**
     * Sets {@code installments}: number of installments, 1 to 64. Needs automatic capture.
     *
     * @param installments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installments(@Nullable Integer installments) {
      return set("installments", installments);
    }

    /**
     * Sets {@code metadata}: at most 100 keys.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public CreatePayment build() {
      return new CreatePayment(this);
    }
  }
}
