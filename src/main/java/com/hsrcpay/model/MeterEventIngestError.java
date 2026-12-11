package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Why an ingested event is invalid.
 *
 * @param code Machine-readable code, for example {@code invalid_event}.
 * @param message What is wrong.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record MeterEventIngestError(
    @JsonProperty(value = "code", required = true) String code,
    @JsonProperty(value = "message", required = true) String message) {

  /**
   * Starts a {@link MeterEventIngestError}.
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
    builder.code = code;
    builder.message = message;
    return builder;
  }

  /** Builder of {@link MeterEventIngestError}. */
  public static final class Builder {
    private @Nullable String code;
    private @Nullable String message;

    private Builder() {}

    /**
     * Sets {@code code}: machine-readable code, for example {@code invalid_event}.
     *
     * @param code the value
     * @return this builder
     */
    public Builder code(@Nullable String code) {
      this.code = code;
      return this;
    }

    /**
     * Sets {@code message}: what is wrong.
     *
     * @param message the value
     * @return this builder
     */
    public Builder message(@Nullable String message) {
      this.message = message;
      return this;
    }

    /**
     * Builds the {@link MeterEventIngestError}.
     *
     * @return a new {@link MeterEventIngestError}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public MeterEventIngestError build() {
      return new MeterEventIngestError(
          Models.required(code, "code"), Models.required(message, "message"));
    }
  }
}
