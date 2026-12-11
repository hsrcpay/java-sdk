package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code paymentProviderConfigs().routingWith(...)}. */
public final class GetConfigRouting extends Params {
  private GetConfigRouting(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link GetConfigRouting} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link GetConfigRouting}
   */
  public static GetConfigRouting empty() {
    return builder().build();
  }

  /** Builder of {@link GetConfigRouting}. */
  public static final class Builder extends Params.Builder<Builder, GetConfigRouting> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account whose routing policy is read. Defaults to the account of the
     * API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public GetConfigRouting build() {
      return new GetConfigRouting(this);
    }
  }
}
