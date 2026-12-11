package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import org.jspecify.annotations.Nullable;

/** Filters of {@code reports().paymentsSummary(...)}. */
public final class GetPaymentsSummary extends Params {
  private GetPaymentsSummary(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link GetPaymentsSummary} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link GetPaymentsSummary}
   */
  public static GetPaymentsSummary empty() {
    return builder().build();
  }

  /** Builder of {@link GetPaymentsSummary}. */
  public static final class Builder extends Params.Builder<Builder, GetPaymentsSummary> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account to read. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code from}: first UTC day, {@code YYYY-MM-DD}. Defaults to 30 days ending on {@code
     * to}.
     *
     * @param from the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder from(@Nullable String from) {
      return set("from", from);
    }

    /**
     * Sets {@code to}: last UTC day, included, {@code YYYY-MM-DD}. Defaults to today.
     *
     * @param to the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder to(@Nullable String to) {
      return set("to", to);
    }

    /**
     * Sets {@code currency}: only this currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    @Override
    public GetPaymentsSummary build() {
      return new GetPaymentsSummary(this);
    }
  }
}
