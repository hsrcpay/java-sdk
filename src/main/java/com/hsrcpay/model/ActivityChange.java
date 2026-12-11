package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One field change of an action.
 *
 * @param path Path of the field, for example {@code metadata.order_id}.
 * @param before Value before.
 * @param after Value after.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ActivityChange(
    @JsonProperty(value = "path", required = true) String path,
    @JsonProperty("before") @Nullable JsonNode before,
    @JsonProperty("after") @Nullable JsonNode after) {

  /**
   * Starts a {@link ActivityChange}.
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
    builder.path = path;
    builder.before = before;
    builder.after = after;
    return builder;
  }

  /** Builder of {@link ActivityChange}. */
  public static final class Builder {
    private @Nullable String path;
    private @Nullable JsonNode before;
    private @Nullable JsonNode after;

    private Builder() {}

    /**
     * Sets {@code path}: path of the field, for example {@code metadata.order_id}.
     *
     * @param path the value
     * @return this builder
     */
    public Builder path(@Nullable String path) {
      this.path = path;
      return this;
    }

    /**
     * Sets {@code before}: value before.
     *
     * @param before the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder before(@Nullable JsonNode before) {
      this.before = before;
      return this;
    }

    /**
     * Sets {@code after}: value after.
     *
     * @param after the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder after(@Nullable JsonNode after) {
      this.after = after;
      return this;
    }

    /**
     * Builds the {@link ActivityChange}.
     *
     * @return a new {@link ActivityChange}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ActivityChange build() {
      return new ActivityChange(Models.required(path, "path"), before, after);
    }
  }
}
