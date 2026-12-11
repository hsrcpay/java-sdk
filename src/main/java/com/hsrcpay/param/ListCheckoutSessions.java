package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code checkoutSessions().list(...)}. */
public final class ListCheckoutSessions extends Params {
  private ListCheckoutSessions(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListCheckoutSessions} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListCheckoutSessions}
   */
  public static ListCheckoutSessions empty() {
    return builder().build();
  }

  /** Builder of {@link ListCheckoutSessions}. */
  public static final class Builder extends Params.Builder<Builder, ListCheckoutSessions> {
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

    @Override
    public ListCheckoutSessions build() {
      return new ListCheckoutSessions(this);
    }
  }
}
