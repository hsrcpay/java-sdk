package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code checkoutSessions().prepare(...)} on {@code PublicClient}. */
public final class PrepareCheckoutSession extends Params {
  private PrepareCheckoutSession(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link PrepareCheckoutSession} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link PrepareCheckoutSession}
   */
  public static PrepareCheckoutSession empty() {
    return builder().build();
  }

  /** Builder of {@link PrepareCheckoutSession}. */
  public static final class Builder extends Params.Builder<Builder, PrepareCheckoutSession> {
    private Builder() {}

    /**
     * Sets {@code payer}: what the payer entered.
     *
     * @param payer the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payer(@Nullable CheckoutPayer payer) {
      return set("payer", payer);
    }

    @Override
    public PrepareCheckoutSession build() {
      return new PrepareCheckoutSession(this);
    }
  }
}
