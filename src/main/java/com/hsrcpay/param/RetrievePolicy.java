package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/**
 * Options of {@code routingPolicy().retrieveWith(...)} and {@code versions().retrieveWith(...)}.
 */
public final class RetrievePolicy extends Params {
  private RetrievePolicy(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RetrievePolicy} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RetrievePolicy}
   */
  public static RetrievePolicy empty() {
    return builder().build();
  }

  /** Builder of {@link RetrievePolicy}. */
  public static final class Builder extends Params.Builder<Builder, RetrievePolicy> {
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
    public RetrievePolicy build() {
      return new RetrievePolicy(this);
    }
  }
}
