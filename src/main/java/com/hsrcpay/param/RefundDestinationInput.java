package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Where a crypto refund is sent. */
public final class RefundDestinationInput extends Params {
  private RefundDestinationInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RefundDestinationInput} from its required fields.
   *
   * @param address Receiving address.
   * @param network Network of the address; must match the payment's network.
   * @return a builder
   */
  public static Builder builder(String address, String network) {
    return new Builder(address, network);
  }

  /** Builder of {@link RefundDestinationInput}. */
  public static final class Builder extends Params.Builder<Builder, RefundDestinationInput> {
    private Builder(String address, String network) {
      set("address", required(address, "address"));
      set("network", required(network, "network"));
    }

    /**
     * Sets {@code asset}: asset code, for example {@code usdc}.
     *
     * @param asset the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder asset(@Nullable String asset) {
      return set("asset", asset);
    }

    /**
     * Sets {@code memo}: memo or destination tag some networks need.
     *
     * @param memo the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder memo(@Nullable String memo) {
      return set("memo", memo);
    }

    @Override
    public RefundDestinationInput build() {
      return new RefundDestinationInput(this);
    }
  }
}
