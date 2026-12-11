package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Proration of plan changes.
 *
 * @param defaultBehavior Used by a plan change that does not give {@code proration_behavior}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProrationSettings(
    @JsonProperty(value = "default_behavior", required = true) ProrationBehavior defaultBehavior) {

  /**
   * Starts a {@link ProrationSettings}.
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
    builder.defaultBehavior = defaultBehavior;
    return builder;
  }

  /** Builder of {@link ProrationSettings}. */
  public static final class Builder {
    private @Nullable ProrationBehavior defaultBehavior;

    private Builder() {}

    /**
     * Sets {@code defaultBehavior}: used by a plan change that does not give {@code
     * proration_behavior}.
     *
     * @param defaultBehavior the value
     * @return this builder
     */
    public Builder defaultBehavior(@Nullable ProrationBehavior defaultBehavior) {
      this.defaultBehavior = defaultBehavior;
      return this;
    }

    /**
     * Builds the {@link ProrationSettings}.
     *
     * @return a new {@link ProrationSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ProrationSettings build() {
      return new ProrationSettings(Models.required(defaultBehavior, "defaultBehavior"));
    }
  }
}
