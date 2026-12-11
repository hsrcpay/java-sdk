package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Value of a {@code capacity} feature.
 *
 * @param limit Number of units, or unlimited.
 * @param perUnit Whether the limit is multiplied by the quantity bought.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CapacityEntitlement(
    @JsonProperty(value = "limit", required = true) Limit limit,
    @JsonProperty("per_unit") @Nullable Boolean perUnit) {

  /**
   * Starts a {@link CapacityEntitlement}.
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
    builder.perUnit = perUnit;
    return builder;
  }

  /** Builder of {@link CapacityEntitlement}. */
  public static final class Builder {
    private @Nullable Limit limit;
    private @Nullable Boolean perUnit;

    private Builder() {}

    /**
     * Sets {@code limit}: number of units, or unlimited.
     *
     * @param limit the value
     * @return this builder
     */
    public Builder limit(@Nullable Limit limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Sets {@code perUnit}: whether the limit is multiplied by the quantity bought.
     *
     * @param perUnit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder perUnit(@Nullable Boolean perUnit) {
      this.perUnit = perUnit;
      return this;
    }

    /**
     * Builds the {@link CapacityEntitlement}.
     *
     * @return a new {@link CapacityEntitlement}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CapacityEntitlement build() {
      return new CapacityEntitlement(Models.required(limit, "limit"), perUnit);
    }
  }
}
