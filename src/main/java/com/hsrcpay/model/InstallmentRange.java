package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * An installment count range.
 *
 * @param min Smallest count.
 * @param max Largest count.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record InstallmentRange(
    @JsonProperty("min") @Nullable Integer min, @JsonProperty("max") @Nullable Integer max) {

  /**
   * Starts a {@link InstallmentRange}.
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

  /** Builder of {@link InstallmentRange}. */
  public static final class Builder {
    private @Nullable Integer min;
    private @Nullable Integer max;

    private Builder() {}

    /**
     * Sets {@code min}: smallest count.
     *
     * @param min the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder min(@Nullable Integer min) {
      this.min = min;
      return this;
    }

    /**
     * Sets {@code max}: largest count.
     *
     * @param max the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder max(@Nullable Integer max) {
      this.max = max;
      return this;
    }

    /**
     * Builds the {@link InstallmentRange}.
     *
     * @return a new {@link InstallmentRange}
     */
    public InstallmentRange build() {
      return new InstallmentRange(min, max);
    }
  }
}
