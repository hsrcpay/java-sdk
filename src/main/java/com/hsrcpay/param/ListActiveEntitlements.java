package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Options of {@code customers().entitlements().activeWith(...)}. */
public final class ListActiveEntitlements extends Params {
  private ListActiveEntitlements(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListActiveEntitlements} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListActiveEntitlements}
   */
  public static ListActiveEntitlements empty() {
    return builder().build();
  }

  /** Builder of {@link ListActiveEntitlements}. */
  public static final class Builder extends Params.Builder<Builder, ListActiveEntitlements> {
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

    @Override
    public ListActiveEntitlements build() {
      return new ListActiveEntitlements(this);
    }
  }
}
