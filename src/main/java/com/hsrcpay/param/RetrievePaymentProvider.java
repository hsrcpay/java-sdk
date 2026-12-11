package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Mode of {@code paymentProviders().retrieveWith(...)}. */
public final class RetrievePaymentProvider extends Params {
  private RetrievePaymentProvider(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RetrievePaymentProvider} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RetrievePaymentProvider}
   */
  public static RetrievePaymentProvider empty() {
    return builder().build();
  }

  /** Builder of {@link RetrievePaymentProvider}. */
  public static final class Builder extends Params.Builder<Builder, RetrievePaymentProvider> {
    private Builder() {}

    /**
     * Sets {@code sandbox_mode} (sent in the query string): {@code true} for the sandbox
     * definition, {@code false} for production. Not together with {@code account_id}.
     *
     * @param sandboxMode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder sandboxMode(@Nullable Boolean sandboxMode) {
      return setQuery("sandbox_mode", sandboxMode);
    }

    /**
     * Sets {@code account_id}: reads the provider in this account's mode (a test account is
     * sandbox). Not together with {@code sandbox_mode}.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public RetrievePaymentProvider build() {
      return new RetrievePaymentProvider(this);
    }
  }
}
