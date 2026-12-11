package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** One row of a tier table, for {@code PriceData.tiers()} and {@code CreatePrice.tiers()}. */
public final class PriceTierInput extends Params {
  private PriceTierInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link PriceTierInput} from its required fields.
   *
   * @param upTo Upper bound of the tier; {@code null} for the last tier.
   * @return a builder
   */
  public static Builder builder(Long upTo) {
    return new Builder(upTo);
  }

  /** Builder of {@link PriceTierInput}. */
  public static final class Builder extends Params.Builder<Builder, PriceTierInput> {
    private Builder(Long upTo) {
      set("up_to", required(upTo, "upTo"));
    }

    /**
     * Sets {@code unit_amount}: amount per unit in this tier, minor units.
     *
     * @param unitAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitAmount(@Nullable Long unitAmount) {
      return set("unit_amount", unitAmount);
    }

    /**
     * Sets {@code flat_amount}: flat amount for the tier, minor units.
     *
     * @param flatAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder flatAmount(@Nullable Long flatAmount) {
      return set("flat_amount", flatAmount);
    }

    @Override
    public PriceTierInput build() {
      return new PriceTierInput(this);
    }
  }
}
