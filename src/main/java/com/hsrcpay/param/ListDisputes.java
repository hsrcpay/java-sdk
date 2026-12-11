package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.DisputeStatus;
import org.jspecify.annotations.Nullable;

/** Filters of {@code disputes().list(...)}. */
public final class ListDisputes extends Params {
  private ListDisputes(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListDisputes} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListDisputes}
   */
  public static ListDisputes empty() {
    return builder().build();
  }

  /** Builder of {@link ListDisputes}. */
  public static final class Builder extends Params.Builder<Builder, ListDisputes> {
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
     * Sets {@code status}: only disputes in this status.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable DisputeStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code payment_id}: only disputes of this payment.
     *
     * @param paymentId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentId(@Nullable String paymentId) {
      return set("payment_id", paymentId);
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
    public ListDisputes build() {
      return new ListDisputes(this);
    }
  }
}
