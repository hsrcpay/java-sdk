package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * Timing of the provider call of a charge.
 *
 * @param duration Duration of the provider call.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ChargePerformance(@JsonProperty("duration") @Nullable Double duration) {

  /**
   * Starts a {@link ChargePerformance}.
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
    builder.duration = duration;
    return builder;
  }

  /** Builder of {@link ChargePerformance}. */
  public static final class Builder {
    private @Nullable Double duration;

    private Builder() {}

    /**
     * Sets {@code duration}: duration of the provider call.
     *
     * @param duration the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder duration(@Nullable Double duration) {
      this.duration = duration;
      return this;
    }

    /**
     * Builds the {@link ChargePerformance}.
     *
     * @return a new {@link ChargePerformance}
     */
    public ChargePerformance build() {
      return new ChargePerformance(duration);
    }
  }
}
