package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CardOrigin;
import com.hsrcpay.model.Currency;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code paymentProviderConfigs().feeRules().create(...)}. Match fields left unset
 * match anything.
 */
public final class CreateFeeRule extends Params {
  private CreateFeeRule(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateFeeRule} from its required fields.
   *
   * @param percentBps Percentage fee in basis points, 0 to 10000 (290 is 2.90%).
   * @param fixedMinor Fixed fee in minor units of {@code fixed_currency}.
   * @param fixedCurrency Currency of the fixed fee.
   * @return a builder
   */
  public static Builder builder(int percentBps, long fixedMinor, Currency fixedCurrency) {
    return new Builder(percentBps, fixedMinor, fixedCurrency);
  }

  /** Builder of {@link CreateFeeRule}. */
  public static final class Builder extends Params.Builder<Builder, CreateFeeRule> {
    private Builder(int percentBps, long fixedMinor, Currency fixedCurrency) {
      set("percent_bps", required(percentBps, "percentBps"));
      set("fixed_minor", required(fixedMinor, "fixedMinor"));
      set("fixed_currency", required(fixedCurrency, "fixedCurrency"));
    }

    /**
     * Sets {@code method_key}: a method key the config allows (see {@code
     * feeRules().options(...)}).
     *
     * @param methodKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKey(@Nullable String methodKey) {
      return set("method_key", methodKey);
    }

    /**
     * Sets {@code installments}: installment count, 2 or more, for a method that offers it. Unset
     * is a single payment.
     *
     * @param installments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installments(@Nullable Integer installments) {
      return set("installments", installments);
    }

    /**
     * Sets {@code card_origin}: card origin. Card methods only.
     *
     * @param cardOrigin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cardOrigin(@Nullable CardOrigin cardOrigin) {
      return set("card_origin", cardOrigin);
    }

    /**
     * Sets {@code currency}: payment currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    @Override
    public CreateFeeRule build() {
      return new CreateFeeRule(this);
    }
  }
}
