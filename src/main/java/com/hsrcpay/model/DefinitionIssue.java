package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Something in a config that the current provider definition no longer accepts.
 *
 * @param path Path of the field, for example {@code credentials.api_key}.
 * @param code Machine-readable reason.
 * @param message Human-readable reason.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DefinitionIssue(
    @JsonProperty(value = "path", required = true) String path,
    @JsonProperty(value = "code", required = true) String code,
    @JsonProperty(value = "message", required = true) String message) {

  /**
   * Starts a {@link DefinitionIssue}.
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
    builder.code = code;
    builder.message = message;
    return builder;
  }

  /** Builder of {@link DefinitionIssue}. */
  public static final class Builder {
    private @Nullable String path;
    private @Nullable String code;
    private @Nullable String message;

    private Builder() {}

    /**
     * Sets {@code path}: path of the field, for example {@code credentials.api_key}.
     *
     * @param path the value
     * @return this builder
     */
    public Builder path(@Nullable String path) {
      this.path = path;
      return this;
    }

    /**
     * Sets {@code code}: machine-readable reason.
     *
     * @param code the value
     * @return this builder
     */
    public Builder code(@Nullable String code) {
      this.code = code;
      return this;
    }

    /**
     * Sets {@code message}: human-readable reason.
     *
     * @param message the value
     * @return this builder
     */
    public Builder message(@Nullable String message) {
      this.message = message;
      return this;
    }

    /**
     * Builds the {@link DefinitionIssue}.
     *
     * @return a new {@link DefinitionIssue}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public DefinitionIssue build() {
      return new DefinitionIssue(
          Models.required(path, "path"),
          Models.required(code, "code"),
          Models.required(message, "message"));
    }
  }
}
