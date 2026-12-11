package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One credentials or options field of a provider.
 *
 * @param key Key of the field in {@code credentials} or {@code options}.
 * @param label Display name.
 * @param secret Whether the value is a secret. Secret values are never returned.
 * @param required Whether the field must be given.
 * @param helpText Help text for the field.
 * @param placeholder Example value.
 * @param order Display order.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProviderField(
    @JsonProperty(value = "key", required = true) String key,
    @JsonProperty(value = "label", required = true) String label,
    @JsonProperty("secret") boolean secret,
    @JsonProperty("required") boolean required,
    @JsonProperty("help_text") @Nullable String helpText,
    @JsonProperty("placeholder") @Nullable String placeholder,
    @JsonProperty("order") @Nullable Long order) {

  /**
   * Starts a {@link ProviderField}.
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
    builder.key = key;
    builder.label = label;
    builder.secret = secret;
    builder.required = required;
    builder.helpText = helpText;
    builder.placeholder = placeholder;
    builder.order = order;
    return builder;
  }

  /** Builder of {@link ProviderField}. */
  public static final class Builder {
    private @Nullable String key;
    private @Nullable String label;
    private @Nullable Boolean secret;
    private @Nullable Boolean required;
    private @Nullable String helpText;
    private @Nullable String placeholder;
    private @Nullable Long order;

    private Builder() {}

    /**
     * Sets {@code key}: key of the field in {@code credentials} or {@code options}.
     *
     * @param key the value
     * @return this builder
     */
    public Builder key(@Nullable String key) {
      this.key = key;
      return this;
    }

    /**
     * Sets {@code label}: display name.
     *
     * @param label the value
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    /**
     * Sets {@code secret}: whether the value is a secret. Secret values are never returned.
     *
     * @param secret the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder secret(@Nullable Boolean secret) {
      this.secret = secret;
      return this;
    }

    /**
     * Sets {@code required}: whether the field must be given.
     *
     * @param required the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder required(@Nullable Boolean required) {
      this.required = required;
      return this;
    }

    /**
     * Sets {@code helpText}: help text for the field.
     *
     * @param helpText the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder helpText(@Nullable String helpText) {
      this.helpText = helpText;
      return this;
    }

    /**
     * Sets {@code placeholder}: example value.
     *
     * @param placeholder the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder placeholder(@Nullable String placeholder) {
      this.placeholder = placeholder;
      return this;
    }

    /**
     * Sets {@code order}: display order.
     *
     * @param order the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder order(@Nullable Long order) {
      this.order = order;
      return this;
    }

    /**
     * Builds the {@link ProviderField}.
     *
     * @return a new {@link ProviderField}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ProviderField build() {
      return new ProviderField(
          Models.required(key, "key"),
          Models.required(label, "label"),
          secret == null ? false : secret,
          required == null ? false : required,
          helpText,
          placeholder,
          order);
    }
  }
}
