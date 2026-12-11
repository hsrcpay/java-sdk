package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A custom field the hosted checkout asks for.
 *
 * @param key Key of the value in {@code custom_fields_values}.
 * @param label Label shown to the payer.
 * @param type Input type.
 * @param required Whether the payer must fill it in.
 * @param placeholder Placeholder text.
 * @param displayOrder Position in the form.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CustomFieldSnapshot(
    @JsonProperty(value = "key", required = true) String key,
    @JsonProperty(value = "label", required = true) String label,
    @JsonProperty(value = "type", required = true) CustomFieldType type,
    @JsonProperty(value = "required", required = true) boolean required,
    @JsonProperty("placeholder") @Nullable String placeholder,
    @JsonProperty("display_order") @Nullable Long displayOrder) {

  /**
   * Starts a {@link CustomFieldSnapshot}.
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
    builder.type = type;
    builder.required = required;
    builder.placeholder = placeholder;
    builder.displayOrder = displayOrder;
    return builder;
  }

  /** Builder of {@link CustomFieldSnapshot}. */
  public static final class Builder {
    private @Nullable String key;
    private @Nullable String label;
    private @Nullable CustomFieldType type;
    private @Nullable Boolean required;
    private @Nullable String placeholder;
    private @Nullable Long displayOrder;

    private Builder() {}

    /**
     * Sets {@code key}: key of the value in {@code custom_fields_values}.
     *
     * @param key the value
     * @return this builder
     */
    public Builder key(@Nullable String key) {
      this.key = key;
      return this;
    }

    /**
     * Sets {@code label}: label shown to the payer.
     *
     * @param label the value
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    /**
     * Sets {@code type}: input type.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable CustomFieldType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code required}: whether the payer must fill it in.
     *
     * @param required the value
     * @return this builder
     */
    public Builder required(boolean required) {
      this.required = required;
      return this;
    }

    /**
     * Sets {@code placeholder}: placeholder text.
     *
     * @param placeholder the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder placeholder(@Nullable String placeholder) {
      this.placeholder = placeholder;
      return this;
    }

    /**
     * Sets {@code displayOrder}: position in the form.
     *
     * @param displayOrder the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder displayOrder(@Nullable Long displayOrder) {
      this.displayOrder = displayOrder;
      return this;
    }

    /**
     * Builds the {@link CustomFieldSnapshot}.
     *
     * @return a new {@link CustomFieldSnapshot}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CustomFieldSnapshot build() {
      return new CustomFieldSnapshot(
          Models.required(key, "key"),
          Models.required(label, "label"),
          Models.required(type, "type"),
          Models.required(required, "required"),
          placeholder,
          displayOrder);
    }
  }
}
