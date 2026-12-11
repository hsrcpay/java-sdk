package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.WalletBrand;
import org.jspecify.annotations.Nullable;

/** A wallet the customer pays with. */
public final class WalletInput extends Params {
  private WalletInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link WalletInput} from its required fields.
   *
   * @param brand Wallet brand.
   * @return a builder
   */
  public static Builder builder(WalletBrand brand) {
    return new Builder(brand);
  }

  /** Builder of {@link WalletInput}. */
  public static final class Builder extends Params.Builder<Builder, WalletInput> {
    private Builder(WalletBrand brand) {
      set("brand", required(brand, "brand"));
    }

    /**
     * Sets {@code handle}: the customer's account in the brand's own form (cashtag, Papara number,
     * account email). Stored masked.
     *
     * @param handle the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder handle(@Nullable String handle) {
      return set("handle", handle);
    }

    /**
     * Sets {@code cashtag}: cash App's name for {@code handle}.
     *
     * @param cashtag the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cashtag(@Nullable String cashtag) {
      return set("cashtag", cashtag);
    }

    @Override
    public WalletInput build() {
      return new WalletInput(this);
    }
  }
}
