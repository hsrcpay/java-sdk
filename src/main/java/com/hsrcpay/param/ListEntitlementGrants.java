package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code customers().entitlements().grants().list(...)}. */
public final class ListEntitlementGrants extends Params {
  private ListEntitlementGrants(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListEntitlementGrants} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListEntitlementGrants}
   */
  public static ListEntitlementGrants empty() {
    return builder().build();
  }

  /** Builder of {@link ListEntitlementGrants}. */
  public static final class Builder extends Params.Builder<Builder, ListEntitlementGrants> {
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
     * Sets {@code account_id}: account to read. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public ListEntitlementGrants build() {
      return new ListEntitlementGrants(this);
    }
  }
}
