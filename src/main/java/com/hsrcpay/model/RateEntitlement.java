package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Value of a {@code rate} feature.
 *
 * @param limit Requests allowed per window.
 * @param window Window of the limit.
 * @param burst Extra requests allowed in a burst.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RateEntitlement(
    @JsonProperty(value = "limit", required = true) long limit,
    @JsonProperty(value = "window", required = true) RateWindow window,
    @JsonProperty("burst") @Nullable Long burst) {

  /**
   * Starts a {@link RateEntitlement}.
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
    builder.limit = limit;
    builder.window = window;
    builder.burst = burst;
    return builder;
  }

  /** Builder of {@link RateEntitlement}. */
  public static final class Builder {
    private @Nullable Long limit;
    private @Nullable RateWindow window;
    private @Nullable Long burst;

    private Builder() {}

    /**
     * Sets {@code limit}: requests allowed per window.
     *
     * @param limit the value
     * @return this builder
     */
    public Builder limit(long limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Sets {@code window}: window of the limit.
     *
     * @param window the value
     * @return this builder
     */
    public Builder window(@Nullable RateWindow window) {
      this.window = window;
      return this;
    }

    /**
     * Sets {@code burst}: extra requests allowed in a burst.
     *
     * @param burst the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder burst(@Nullable Long burst) {
      this.burst = burst;
      return this;
    }

    /**
     * Builds the {@link RateEntitlement}.
     *
     * @return a new {@link RateEntitlement}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RateEntitlement build() {
      return new RateEntitlement(
          Models.required(limit, "limit"), Models.required(window, "window"), burst);
    }
  }
}
