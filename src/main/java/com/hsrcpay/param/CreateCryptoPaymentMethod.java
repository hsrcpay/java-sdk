package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** A crypto method to create. Sent with {@code kind: "crypto"}. */
public final class CreateCryptoPaymentMethod extends Params {
  private CreateCryptoPaymentMethod(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateCryptoPaymentMethod} from its required fields.
   *
   * @param asset Asset, for example {@code usdc}.
   * @param network Network, for example {@code solana}.
   * @return a builder
   */
  public static Builder builder(String asset, String network) {
    return new Builder(asset, network);
  }

  /** Builder of {@link CreateCryptoPaymentMethod}. */
  public static final class Builder extends Params.Builder<Builder, CreateCryptoPaymentMethod> {
    private Builder(String asset, String network) {
      set("asset", required(asset, "asset"));
      set("network", required(network, "network"));
    }

    /**
     * Sets {@code account_id}: account to create the method in. Defaults to the account of the API
     * key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code customer_id}: customer that owns the method.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      return set("customer_id", customerId);
    }

    /**
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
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
    public CreateCryptoPaymentMethod build() {
      return new CreateCryptoPaymentMethod(this);
    }
  }
}
