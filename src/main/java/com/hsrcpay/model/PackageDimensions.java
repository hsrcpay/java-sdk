package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Package size and weight of a good.
 *
 * @param height Height.
 * @param length Length.
 * @param weight Weight.
 * @param width Width.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PackageDimensions(
    @JsonProperty(value = "height", required = true) double height,
    @JsonProperty(value = "length", required = true) double length,
    @JsonProperty(value = "weight", required = true) double weight,
    @JsonProperty(value = "width", required = true) double width) {

  /**
   * Starts a {@link PackageDimensions}.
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
    builder.height = height;
    builder.length = length;
    builder.weight = weight;
    builder.width = width;
    return builder;
  }

  /** Builder of {@link PackageDimensions}. */
  public static final class Builder {
    private @Nullable Double height;
    private @Nullable Double length;
    private @Nullable Double weight;
    private @Nullable Double width;

    private Builder() {}

    /**
     * Sets {@code height}: height.
     *
     * @param height the value
     * @return this builder
     */
    public Builder height(double height) {
      this.height = height;
      return this;
    }

    /**
     * Sets {@code length}: length.
     *
     * @param length the value
     * @return this builder
     */
    public Builder length(double length) {
      this.length = length;
      return this;
    }

    /**
     * Sets {@code weight}: weight.
     *
     * @param weight the value
     * @return this builder
     */
    public Builder weight(double weight) {
      this.weight = weight;
      return this;
    }

    /**
     * Sets {@code width}: width.
     *
     * @param width the value
     * @return this builder
     */
    public Builder width(double width) {
      this.width = width;
      return this;
    }

    /**
     * Builds the {@link PackageDimensions}.
     *
     * @return a new {@link PackageDimensions}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PackageDimensions build() {
      return new PackageDimensions(
          Models.required(height, "height"),
          Models.required(length, "length"),
          Models.required(weight, "weight"),
          Models.required(width, "width"));
    }
  }
}
