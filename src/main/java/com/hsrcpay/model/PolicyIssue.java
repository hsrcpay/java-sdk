package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A validation finding of a rule list.
 *
 * @param path Path into the request body, for example {@code rules[2].then.configIds[0]}.
 * @param code Machine-readable code.
 * @param message Message.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PolicyIssue(
    @JsonProperty(value = "path", required = true) String path,
    @JsonProperty(value = "code", required = true) String code,
    @JsonProperty(value = "message", required = true) String message) {

  /**
   * Starts a {@link PolicyIssue}.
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

  /** Builder of {@link PolicyIssue}. */
  public static final class Builder {
    private @Nullable String path;
    private @Nullable String code;
    private @Nullable String message;

    private Builder() {}

    /**
     * Sets {@code path}: path into the request body, for example {@code
     * rules[2].then.configIds[0]}.
     *
     * @param path the value
     * @return this builder
     */
    public Builder path(@Nullable String path) {
      this.path = path;
      return this;
    }

    /**
     * Sets {@code code}: machine-readable code.
     *
     * @param code the value
     * @return this builder
     */
    public Builder code(@Nullable String code) {
      this.code = code;
      return this;
    }

    /**
     * Sets {@code message}: message.
     *
     * @param message the value
     * @return this builder
     */
    public Builder message(@Nullable String message) {
      this.message = message;
      return this;
    }

    /**
     * Builds the {@link PolicyIssue}.
     *
     * @return a new {@link PolicyIssue}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PolicyIssue build() {
      return new PolicyIssue(
          Models.required(path, "path"),
          Models.required(code, "code"),
          Models.required(message, "message"));
    }
  }
}
