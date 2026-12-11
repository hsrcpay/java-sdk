package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.RefundReason;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code payments().refund(...)}. Every field is optional. */
public final class RefundPayment extends Params {
  private RefundPayment(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RefundPayment} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RefundPayment}
   */
  public static RefundPayment empty() {
    return builder().build();
  }

  /** Builder of {@link RefundPayment}. */
  public static final class Builder extends Params.Builder<Builder, RefundPayment> {
    private Builder() {}

    /**
     * Sets {@code reason}: why the payment is refunded.
     *
     * @param reason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reason(@Nullable RefundReason reason) {
      return set("reason", reason);
    }

    /**
     * Sets {@code reason_other}: free text, with the reason {@code OTHER}.
     *
     * @param reasonOther the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reasonOther(@Nullable String reasonOther) {
      return set("reason_other", reasonOther);
    }

    /**
     * Sets {@code metadata}: metadata of the refund.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code destination}: crypto payments: where the funds go. Needed when the provider
     * refunds to an address.
     *
     * @param destination the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder destination(@Nullable RefundDestinationInput destination) {
      return set("destination", destination);
    }

    /**
     * Sets {@code overpay_return}: crypto payments: refund only the overpaid difference. Needs a
     * destination.
     *
     * @param overpayReturn the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder overpayReturn(@Nullable Boolean overpayReturn) {
      return set("overpay_return", overpayReturn);
    }

    @Override
    public RefundPayment build() {
      return new RefundPayment(this);
    }
  }
}
