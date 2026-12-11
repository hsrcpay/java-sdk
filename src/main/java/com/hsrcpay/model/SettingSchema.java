package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Constraints of a setting value.
 *
 * @param min Smallest allowed number.
 * @param max Largest allowed number.
 * @param step Step between allowed numbers.
 * @param unit Unit of the number, for example {@code seconds}.
 * @param options Allowed values of an enum setting.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SettingSchema(
    @JsonProperty("min") @Nullable Double min,
    @JsonProperty("max") @Nullable Double max,
    @JsonProperty("step") @Nullable Double step,
    @JsonProperty("unit") @Nullable String unit,
    @JsonProperty("options") List<String> options) {

  /** Copies collections so the record stays immutable. */
  public SettingSchema {
    options = Models.list(options);
  }

  /**
   * Starts a {@link SettingSchema}.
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
    builder.min = min;
    builder.max = max;
    builder.step = step;
    builder.unit = unit;
    builder.options = options;
    return builder;
  }

  /** Builder of {@link SettingSchema}. */
  public static final class Builder {
    private @Nullable Double min;
    private @Nullable Double max;
    private @Nullable Double step;
    private @Nullable String unit;
    private @Nullable List<String> options;

    private Builder() {}

    /**
     * Sets {@code min}: smallest allowed number.
     *
     * @param min the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder min(@Nullable Double min) {
      this.min = min;
      return this;
    }

    /**
     * Sets {@code max}: largest allowed number.
     *
     * @param max the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder max(@Nullable Double max) {
      this.max = max;
      return this;
    }

    /**
     * Sets {@code step}: step between allowed numbers.
     *
     * @param step the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder step(@Nullable Double step) {
      this.step = step;
      return this;
    }

    /**
     * Sets {@code unit}: unit of the number, for example {@code seconds}.
     *
     * @param unit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unit(@Nullable String unit) {
      this.unit = unit;
      return this;
    }

    /**
     * Sets {@code options}: allowed values of an enum setting.
     *
     * @param options the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder options(@Nullable List<String> options) {
      this.options = options;
      return this;
    }

    /**
     * Builds the {@link SettingSchema}.
     *
     * @return a new {@link SettingSchema}
     */
    public SettingSchema build() {
      return new SettingSchema(min, max, step, unit, options);
    }
  }
}
