package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * Bounds of an amount the payer chooses, minor units.
 *
 * @param minimum Lowest amount accepted.
 * @param maximum Highest amount accepted.
 * @param preset Amount suggested to the payer.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CustomUnitAmount(
    @JsonProperty("minimum") @Nullable Long minimum,
    @JsonProperty("maximum") @Nullable Long maximum,
    @JsonProperty("preset") @Nullable Long preset) {

  /**
   * Starts a {@link CustomUnitAmount}.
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
    builder.minimum = minimum;
    builder.maximum = maximum;
    builder.preset = preset;
    return builder;
  }

  /** Builder of {@link CustomUnitAmount}. */
  public static final class Builder {
    private @Nullable Long minimum;
    private @Nullable Long maximum;
    private @Nullable Long preset;

    private Builder() {}

    /**
     * Sets {@code minimum}: lowest amount accepted.
     *
     * @param minimum the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder minimum(@Nullable Long minimum) {
      this.minimum = minimum;
      return this;
    }

    /**
     * Sets {@code maximum}: highest amount accepted.
     *
     * @param maximum the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder maximum(@Nullable Long maximum) {
      this.maximum = maximum;
      return this;
    }

    /**
     * Sets {@code preset}: amount suggested to the payer.
     *
     * @param preset the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder preset(@Nullable Long preset) {
      this.preset = preset;
      return this;
    }

    /**
     * Builds the {@link CustomUnitAmount}.
     *
     * @return a new {@link CustomUnitAmount}
     */
    public CustomUnitAmount build() {
      return new CustomUnitAmount(minimum, maximum, preset);
    }
  }
}
