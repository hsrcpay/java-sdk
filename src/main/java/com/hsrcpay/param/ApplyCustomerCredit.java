package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code customers().credits().apply(...)}. */
public final class ApplyCustomerCredit extends Params {
  private ApplyCustomerCredit(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ApplyCustomerCredit} from its required fields.
   *
   * @param invoiceId Draft invoice of the customer to apply credit to.
   * @return a builder
   */
  public static Builder builder(String invoiceId) {
    return new Builder(invoiceId);
  }

  /** Builder of {@link ApplyCustomerCredit}. */
  public static final class Builder extends Params.Builder<Builder, ApplyCustomerCredit> {
    private Builder(String invoiceId) {
      set("invoice_id", required(invoiceId, "invoiceId"));
    }

    /**
     * Sets {@code max_amount}: most credit to apply, in minor units.
     *
     * @param maxAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder maxAmount(@Nullable Long maxAmount) {
      return set("max_amount", maxAmount);
    }

    @Override
    public ApplyCustomerCredit build() {
      return new ApplyCustomerCredit(this);
    }
  }
}
