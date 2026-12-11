package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * One row of a tier table.
 *
 * @param upTo Upper bound of the tier; null for the last tier.
 * @param unitAmount Amount per unit in this tier, minor units.
 * @param flatAmount Flat amount for the tier, minor units.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PriceTier(
    @JsonProperty("up_to") @Nullable Long upTo,
    @JsonProperty("unit_amount") @Nullable Long unitAmount,
    @JsonProperty("flat_amount") @Nullable Long flatAmount) {

  /**
   * Starts a {@link PriceTier}.
   *
   * @return a builder with every field unset
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * A builder that starts from this value.
   *
   * @return a builder with the fields of this value
   */
  public Builder toBuilder() {
    Builder builder = new Builder();
    builder.upTo = upTo;
    builder.unitAmount = unitAmount;
    builder.flatAmount = flatAmount;
    return builder;
  }

  /** Builder of {@link PriceTier}. */
  public static final class Builder {
    private @Nullable Long upTo;
    private @Nullable Long unitAmount;
    private @Nullable Long flatAmount;

    private Builder() {}

    /**
     * Sets {@code upTo}: upper bound of the tier; null for the last tier.
     *
     * @param upTo the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder upTo(@Nullable Long upTo) {
      this.upTo = upTo;
      return this;
    }

    /**
     * Sets {@code unitAmount}: amount per unit in this tier, minor units.
     *
     * @param unitAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitAmount(@Nullable Long unitAmount) {
      this.unitAmount = unitAmount;
      return this;
    }

    /**
     * Sets {@code flatAmount}: flat amount for the tier, minor units.
     *
     * @param flatAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder flatAmount(@Nullable Long flatAmount) {
      this.flatAmount = flatAmount;
      return this;
    }

    /**
     * Builds the {@link PriceTier}.
     *
     * @return a new {@link PriceTier}
     */
    public PriceTier build() {
      return new PriceTier(upTo, unitAmount, flatAmount);
    }
  }
}
