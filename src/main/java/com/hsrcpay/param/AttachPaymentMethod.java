package com.hsrcpay.param;

import com.hsrcpay.Params;

/** Parameters of {@code paymentMethods().attach(...)}. */
public final class AttachPaymentMethod extends Params {
  private AttachPaymentMethod(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link AttachPaymentMethod} from its required fields.
   *
   * @param customerId Customer to attach the method to.
   * @return a builder
   */
  public static Builder builder(String customerId) {
    return new Builder(customerId);
  }

  /** Builder of {@link AttachPaymentMethod}. */
  public static final class Builder extends Params.Builder<Builder, AttachPaymentMethod> {
    private Builder(String customerId) {
      set("customer_id", required(customerId, "customerId"));
    }

    @Override
    public AttachPaymentMethod build() {
      return new AttachPaymentMethod(this);
    }
  }
}
