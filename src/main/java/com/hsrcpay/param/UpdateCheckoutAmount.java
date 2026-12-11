package com.hsrcpay.param;

import com.hsrcpay.Params;

/** Parameters of {@code checkoutSessions().updateAmount(...)} on {@code PublicClient}. */
public final class UpdateCheckoutAmount extends Params {
  private UpdateCheckoutAmount(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateCheckoutAmount} from its required fields.
   *
   * @param amount Amount the payer chose, minor units, within the session bounds.
   * @return a builder
   */
  public static Builder builder(long amount) {
    return new Builder(amount);
  }

  /** Builder of {@link UpdateCheckoutAmount}. */
  public static final class Builder extends Params.Builder<Builder, UpdateCheckoutAmount> {
    private Builder(long amount) {
      set("amount", required(amount, "amount"));
    }

    @Override
    public UpdateCheckoutAmount build() {
      return new UpdateCheckoutAmount(this);
    }
  }
}
