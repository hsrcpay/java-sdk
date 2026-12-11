package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code paymentLinks().open(...)}. */
public final class OpenPaymentLink extends Params {
  private OpenPaymentLink(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link OpenPaymentLink} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link OpenPaymentLink}
   */
  public static OpenPaymentLink empty() {
    return builder().build();
  }

  /** Builder of {@link OpenPaymentLink}. */
  public static final class Builder extends Params.Builder<Builder, OpenPaymentLink> {
    private Builder() {}

    /**
     * Sets {@code checkout_base_url}: origin of the hosted checkout app. Leave it out when the
     * platform sets it.
     *
     * @param checkoutBaseUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder checkoutBaseUrl(@Nullable String checkoutBaseUrl) {
      return set("checkout_base_url", checkoutBaseUrl);
    }

    @Override
    public OpenPaymentLink build() {
      return new OpenPaymentLink(this);
    }
  }
}
