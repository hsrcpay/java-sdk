package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Value of a {@code config} feature.
 *
 * @param value A text, number, boolean or list of texts, matching the feature's {@code
 *     config_kind}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ConfigEntitlement(@JsonProperty(value = "value", required = true) JsonNode value) {

  /**
   * Starts a {@link ConfigEntitlement}.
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
    builder.value = value;
    return builder;
  }

  /** Builder of {@link ConfigEntitlement}. */
  public static final class Builder {
    private @Nullable JsonNode value;

    private Builder() {}

    /**
     * Sets {@code value}: a text, number, boolean or list of texts, matching the feature's {@code
     * config_kind}.
     *
     * @param value the value
     * @return this builder
     */
    public Builder value(@Nullable JsonNode value) {
      this.value = value;
      return this;
    }

    /**
     * Builds the {@link ConfigEntitlement}.
     *
     * @return a new {@link ConfigEntitlement}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ConfigEntitlement build() {
      return new ConfigEntitlement(Models.required(value, "value"));
    }
  }
}
