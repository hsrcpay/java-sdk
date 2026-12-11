package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Usage of one customer in one window.
 *
 * @param windowStart Start of the window, ISO 8601.
 * @param windowEnd End of the window, ISO 8601.
 * @param value Usage in the meter's aggregation, as a decimal string.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record MeterEventSummary(
    @JsonProperty(value = "window_start", required = true) String windowStart,
    @JsonProperty(value = "window_end", required = true) String windowEnd,
    @JsonProperty(value = "value", required = true) String value) {

  /**
   * Starts a {@link MeterEventSummary}.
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
    builder.windowStart = windowStart;
    builder.windowEnd = windowEnd;
    builder.value = value;
    return builder;
  }

  /** Builder of {@link MeterEventSummary}. */
  public static final class Builder {
    private @Nullable String windowStart;
    private @Nullable String windowEnd;
    private @Nullable String value;

    private Builder() {}

    /**
     * Sets {@code windowStart}: start of the window, ISO 8601.
     *
     * @param windowStart the value
     * @return this builder
     */
    public Builder windowStart(@Nullable String windowStart) {
      this.windowStart = windowStart;
      return this;
    }

    /**
     * Sets {@code windowEnd}: end of the window, ISO 8601.
     *
     * @param windowEnd the value
     * @return this builder
     */
    public Builder windowEnd(@Nullable String windowEnd) {
      this.windowEnd = windowEnd;
      return this;
    }

    /**
     * Sets {@code value}: usage in the meter's aggregation, as a decimal string.
     *
     * @param value the value
     * @return this builder
     */
    public Builder value(@Nullable String value) {
      this.value = value;
      return this;
    }

    /**
     * Builds the {@link MeterEventSummary}.
     *
     * @return a new {@link MeterEventSummary}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public MeterEventSummary build() {
      return new MeterEventSummary(
          Models.required(windowStart, "windowStart"),
          Models.required(windowEnd, "windowEnd"),
          Models.required(value, "value"));
    }
  }
}
