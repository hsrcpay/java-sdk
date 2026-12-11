package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * An amount range in minor units. The API sends the bounds as decimal strings; both forms are read.
 *
 * @param min Smallest amount.
 * @param max Largest amount.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AmountRange(
    @JsonProperty("min") @Nullable Long min, @JsonProperty("max") @Nullable Long max) {

  /**
   * Starts a {@link AmountRange}.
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

  /** Builder of {@link AmountRange}. */
  public static final class Builder {
    private @Nullable Long min;
    private @Nullable Long max;

    private Builder() {}

    /**
     * Sets {@code min}: smallest amount.
     *
     * @param min the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder min(@Nullable Long min) {
      this.min = min;
      return this;
    }

    /**
     * Sets {@code max}: largest amount.
     *
     * @param max the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder max(@Nullable Long max) {
      this.max = max;
      return this;
    }

    /**
     * Builds the {@link AmountRange}.
     *
     * @return a new {@link AmountRange}
     */
    public AmountRange build() {
      return new AmountRange(min, max);
    }
  }
}
