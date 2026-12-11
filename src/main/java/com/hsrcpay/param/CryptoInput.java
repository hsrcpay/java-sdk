package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** A crypto asset and network the customer pays with. */
public final class CryptoInput extends Params {
  private CryptoInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CryptoInput} from its required fields.
   *
   * @param asset Asset code, for example {@code usdc}.
   * @param network Network, for example {@code solana}.
   * @return a builder
   */
  public static Builder builder(String asset, String network) {
    return new Builder(asset, network);
  }

  /** Builder of {@link CryptoInput}. */
  public static final class Builder extends Params.Builder<Builder, CryptoInput> {
    private Builder(String asset, String network) {
      set("asset", required(asset, "asset"));
      set("network", required(network, "network"));
    }

    /**
     * Sets {@code payer_address}: address the customer pays from, when known.
     *
     * @param payerAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerAddress(@Nullable String payerAddress) {
      return set("payer_address", payerAddress);
    }

    /**
     * Sets {@code refund_address}: where an overpay return or a refund goes.
     *
     * @param refundAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder refundAddress(@Nullable String refundAddress) {
      return set("refund_address", refundAddress);
    }

    @Override
    public CryptoInput build() {
      return new CryptoInput(this);
    }
  }
}
