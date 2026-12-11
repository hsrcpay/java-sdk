package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Options of {@code disputes().retrieveWith(...)}. */
public final class RetrieveDispute extends Params {
  private RetrieveDispute(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RetrieveDispute} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RetrieveDispute}
   */
  public static RetrieveDispute empty() {
    return builder().build();
  }

  /** Builder of {@link RetrieveDispute}. */
  public static final class Builder extends Params.Builder<Builder, RetrieveDispute> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account of the dispute. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public RetrieveDispute build() {
      return new RetrieveDispute(this);
    }
  }
}
