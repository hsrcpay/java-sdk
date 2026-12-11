package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code refunds().list(...)}. */
public final class ListRefunds extends Params {
  private ListRefunds(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListRefunds} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListRefunds}
   */
  public static ListRefunds empty() {
    return builder().build();
  }

  /** Builder of {@link ListRefunds}. */
  public static final class Builder extends Params.Builder<Builder, ListRefunds> {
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
     * Sets {@code payment_id}: only refunds of this payment.
     *
     * @param paymentId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentId(@Nullable String paymentId) {
      return set("payment_id", paymentId);
    }

    /**
     * Sets {@code charge_id}: only refunds of this charge.
     *
     * @param chargeId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder chargeId(@Nullable String chargeId) {
      return set("charge_id", chargeId);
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
    public ListRefunds build() {
      return new ListRefunds(this);
    }
  }
}
