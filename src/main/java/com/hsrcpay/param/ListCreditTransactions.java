package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.CustomerCreditTransactionType;
import org.jspecify.annotations.Nullable;

/** Filters of {@code customers().credits().transactions(...)}. */
public final class ListCreditTransactions extends Params {
  private ListCreditTransactions(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListCreditTransactions} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListCreditTransactions}
   */
  public static ListCreditTransactions empty() {
    return builder().build();
  }

  /** Builder of {@link ListCreditTransactions}. */
  public static final class Builder extends Params.Builder<Builder, ListCreditTransactions> {
    private Builder() {}

    /**
     * Sets {@code page}: page number, starting at 1.
     *
     * @param page the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder page(@Nullable Integer page) {
      return set("page", page);
    }

    /**
     * Sets {@code limit}: page size.
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    /**
     * Sets {@code currency}: only transactions in this currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    /**
     * Sets {@code type}: only transactions of this type.
     *
     * @param type the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder type(@Nullable CustomerCreditTransactionType type) {
      return set("type", type);
    }

    @Override
    public ListCreditTransactions build() {
      return new ListCreditTransactions(this);
    }
  }
}
