package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Package pricing: the quantity is divided before billing.
 *
 * @param divideBy Units per package.
 * @param round How a fractional number of packages is rounded.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransformQuantity(
    @JsonProperty(value = "divide_by", required = true) long divideBy,
    @JsonProperty(value = "round", required = true) TransformQuantityRound round) {

  /**
   * Starts a {@link TransformQuantity}.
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
    builder.divideBy = divideBy;
    builder.round = round;
    return builder;
  }

  /** Builder of {@link TransformQuantity}. */
  public static final class Builder {
    private @Nullable Long divideBy;
    private @Nullable TransformQuantityRound round;

    private Builder() {}

    /**
     * Sets {@code divideBy}: units per package.
     *
     * @param divideBy the value
     * @return this builder
     */
    public Builder divideBy(long divideBy) {
      this.divideBy = divideBy;
      return this;
    }

    /**
     * Sets {@code round}: how a fractional number of packages is rounded.
     *
     * @param round the value
     * @return this builder
     */
    public Builder round(@Nullable TransformQuantityRound round) {
      this.round = round;
      return this;
    }

    /**
     * Builds the {@link TransformQuantity}.
     *
     * @return a new {@link TransformQuantity}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public TransformQuantity build() {
      return new TransformQuantity(
          Models.required(divideBy, "divideBy"), Models.required(round, "round"));
    }
  }
}
