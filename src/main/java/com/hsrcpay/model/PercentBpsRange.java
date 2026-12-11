package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Allowed range of a percentage in basis points.
 *
 * @param min Smallest value.
 * @param max Largest value.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PercentBpsRange(
    @JsonProperty(value = "min", required = true) int min,
    @JsonProperty(value = "max", required = true) int max) {

  /**
   * Starts a {@link PercentBpsRange}.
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
    builder.min = min;
    builder.max = max;
    return builder;
  }

  /** Builder of {@link PercentBpsRange}. */
  public static final class Builder {
    private @Nullable Integer min;
    private @Nullable Integer max;

    private Builder() {}

    /**
     * Sets {@code min}: smallest value.
     *
     * @param min the value
     * @return this builder
     */
    public Builder min(int min) {
      this.min = min;
      return this;
    }

    /**
     * Sets {@code max}: largest value.
     *
     * @param max the value
     * @return this builder
     */
    public Builder max(int max) {
      this.max = max;
      return this;
    }

    /**
     * Builds the {@link PercentBpsRange}.
     *
     * @return a new {@link PercentBpsRange}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PercentBpsRange build() {
      return new PercentBpsRange(Models.required(min, "min"), Models.required(max, "max"));
    }
  }
}
