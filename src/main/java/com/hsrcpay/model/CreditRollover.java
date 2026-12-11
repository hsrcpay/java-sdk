package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Whether unused credits carry over to the next period.
 *
 * @param enabled Whether credits carry over.
 * @param max Most credits carried over, as a decimal string.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreditRollover(
    @JsonProperty(value = "enabled", required = true) boolean enabled,
    @JsonProperty("max") @Nullable String max) {

  /**
   * Starts a {@link CreditRollover}.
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
    builder.enabled = enabled;
    builder.max = max;
    return builder;
  }

  /** Builder of {@link CreditRollover}. */
  public static final class Builder {
    private @Nullable Boolean enabled;
    private @Nullable String max;

    private Builder() {}

    /**
     * Sets {@code enabled}: whether credits carry over.
     *
     * @param enabled the value
     * @return this builder
     */
    public Builder enabled(boolean enabled) {
      this.enabled = enabled;
      return this;
    }

    /**
     * Sets {@code max}: most credits carried over, as a decimal string.
     *
     * @param max the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder max(@Nullable String max) {
      this.max = max;
      return this;
    }

    /**
     * Builds the {@link CreditRollover}.
     *
     * @return a new {@link CreditRollover}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CreditRollover build() {
      return new CreditRollover(Models.required(enabled, "enabled"), max);
    }
  }
}
