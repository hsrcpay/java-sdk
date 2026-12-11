package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import org.jspecify.annotations.Nullable;

/** Filter of {@code customers().credits().balanceWith(...)}. */
public final class ListCreditBalances extends Params {
  private ListCreditBalances(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListCreditBalances} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListCreditBalances}
   */
  public static ListCreditBalances empty() {
    return builder().build();
  }

  /** Builder of {@link ListCreditBalances}. */
  public static final class Builder extends Params.Builder<Builder, ListCreditBalances> {
    private Builder() {}

    /**
     * Sets {@code currency}: only the balance in this currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    @Override
    public ListCreditBalances build() {
      return new ListCreditBalances(this);
    }
  }
}
