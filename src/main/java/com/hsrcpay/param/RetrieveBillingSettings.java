package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code billingSettings().retrieveWith(...)}. */
public final class RetrieveBillingSettings extends Params {
  private RetrieveBillingSettings(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RetrieveBillingSettings} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RetrieveBillingSettings}
   */
  public static RetrieveBillingSettings empty() {
    return builder().build();
  }

  /** Builder of {@link RetrieveBillingSettings}. */
  public static final class Builder extends Params.Builder<Builder, RetrieveBillingSettings> {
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
    public RetrieveBillingSettings build() {
      return new RetrieveBillingSettings(this);
    }
  }
}
