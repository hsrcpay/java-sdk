package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code customers().entitlements().creditLedger().list(...)}. */
public final class ListCreditLedger extends Params {
  private ListCreditLedger(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListCreditLedger} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListCreditLedger}
   */
  public static ListCreditLedger empty() {
    return builder().build();
  }

  /** Builder of {@link ListCreditLedger}. */
  public static final class Builder extends Params.Builder<Builder, ListCreditLedger> {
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
     * Sets {@code limit}: page size, up to 100. Defaults to 10.
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    /**
     * Sets {@code feature}: only entries of the credit feature with this lookup key.
     *
     * @param feature the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder feature(@Nullable String feature) {
      return set("feature", feature);
    }

    /**
     * Sets {@code account_id}: account to read. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public ListCreditLedger build() {
      return new ListCreditLedger(this);
    }
  }
}
