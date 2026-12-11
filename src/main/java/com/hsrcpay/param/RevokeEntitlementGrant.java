package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Options of {@code customers().entitlements().grants().revokeWith(...)}. */
public final class RevokeEntitlementGrant extends Params {
  private RevokeEntitlementGrant(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RevokeEntitlementGrant} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RevokeEntitlementGrant}
   */
  public static RevokeEntitlementGrant empty() {
    return builder().build();
  }

  /** Builder of {@link RevokeEntitlementGrant}. */
  public static final class Builder extends Params.Builder<Builder, RevokeEntitlementGrant> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account of the customer. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public RevokeEntitlementGrant build() {
      return new RevokeEntitlementGrant(this);
    }
  }
}
