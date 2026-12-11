package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CardOrigin;
import com.hsrcpay.model.Currency;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code paymentProviderConfigs().feeRules().update(...)}. Fields left unset keep
 * their value.
 */
public final class UpdateFeeRule extends Params {
  private UpdateFeeRule(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateFeeRule} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateFeeRule}
   */
  public static UpdateFeeRule empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateFeeRule}. */
  public static final class Builder extends Params.Builder<Builder, UpdateFeeRule> {
    private Builder() {}

    /**
     * Sets {@code method_key}: method key; {@code null} matches any method.
     *
     * @param methodKey the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder methodKey(@Nullable String methodKey) {
      return setNullable("method_key", methodKey);
    }

    /**
     * Sets {@code installments}: installment count; {@code null} is a single payment.
     *
     * @param installments the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder installments(@Nullable Integer installments) {
      return setNullable("installments", installments);
    }

    /**
     * Sets {@code card_origin}: card origin; {@code null} matches any origin.
     *
     * @param cardOrigin the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder cardOrigin(@Nullable CardOrigin cardOrigin) {
      return setNullable("card_origin", cardOrigin);
    }

    /**
     * Sets {@code currency}: payment currency; {@code null} matches any currency.
     *
     * @param currency the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return setNullable("currency", currency);
    }

    /**
     * Sets {@code percent_bps}: percentage fee in basis points, 0 to 10000.
     *
     * @param percentBps the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder percentBps(@Nullable Integer percentBps) {
      return set("percent_bps", percentBps);
    }

    /**
     * Sets {@code fixed_minor}: fixed fee in minor units of {@code fixed_currency}.
     *
     * @param fixedMinor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder fixedMinor(@Nullable Long fixedMinor) {
      return set("fixed_minor", fixedMinor);
    }

    /**
     * Sets {@code fixed_currency}: currency of the fixed fee.
     *
     * @param fixedCurrency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder fixedCurrency(@Nullable Currency fixedCurrency) {
      return set("fixed_currency", fixedCurrency);
    }

    @Override
    public UpdateFeeRule build() {
      return new UpdateFeeRule(this);
    }
  }
}
