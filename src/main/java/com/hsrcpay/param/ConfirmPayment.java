package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.PaymentMethodInput;
import com.hsrcpay.model.PaymentPreferences;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code payments().confirm(...)}. */
public final class ConfirmPayment extends Params {
  private ConfirmPayment(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ConfirmPayment} from its required fields.
   *
   * @param paymentMethod The payment method to charge.
   * @return a builder
   */
  public static Builder builder(PaymentMethodInput paymentMethod) {
    return new Builder(paymentMethod);
  }

  /** Builder of {@link ConfirmPayment}. */
  public static final class Builder extends Params.Builder<Builder, ConfirmPayment> {
    private Builder(PaymentMethodInput paymentMethod) {
      set("payment_method", required(paymentMethod, "paymentMethod"));
    }

    /**
     * Sets {@code preferences}: override of the payment's preferences for this confirm.
     *
     * @param preferences the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder preferences(@Nullable PaymentPreferences preferences) {
      return set("preferences", preferences);
    }

    /**
     * Sets {@code payer_identity}: the payer's IP address and user agent, for risk checks and 3D
     * Secure.
     *
     * @param payerIdentity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerIdentity(@Nullable PayerIdentity payerIdentity) {
      return set("payer_identity", payerIdentity);
    }

    @Override
    public ConfirmPayment build() {
      return new ConfirmPayment(this);
    }
  }
}
