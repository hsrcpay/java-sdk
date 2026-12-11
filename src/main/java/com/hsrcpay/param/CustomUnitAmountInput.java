package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Bounds of an amount the payer chooses, minor units. */
public final class CustomUnitAmountInput extends Params {
  private CustomUnitAmountInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CustomUnitAmountInput} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link CustomUnitAmountInput}
   */
  public static CustomUnitAmountInput empty() {
    return builder().build();
  }

  /** Builder of {@link CustomUnitAmountInput}. */
  public static final class Builder extends Params.Builder<Builder, CustomUnitAmountInput> {
    private Builder() {}

    /**
     * Sets {@code minimum}: lowest amount accepted.
     *
     * @param minimum the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder minimum(@Nullable Long minimum) {
      return set("minimum", minimum);
    }

    /**
     * Sets {@code maximum}: highest amount accepted.
     *
     * @param maximum the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder maximum(@Nullable Long maximum) {
      return set("maximum", maximum);
    }

    /**
     * Sets {@code preset}: amount suggested to the payer.
     *
     * @param preset the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder preset(@Nullable Long preset) {
      return set("preset", preset);
    }

    @Override
    public CustomUnitAmountInput build() {
      return new CustomUnitAmountInput(this);
    }
  }
}
