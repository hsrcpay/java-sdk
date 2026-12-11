package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One setting with its value, default and constraints.
 *
 * @param key Setting key, for example {@code currencies.default}.
 * @param group Group the setting is shown in.
 * @param type Value type, for example {@code number}, {@code boolean} or {@code enum}.
 * @param label Human-readable name.
 * @param description What the setting does.
 * @param value The effective value.
 * @param defaultValue The value when not overridden.
 * @param isOverridden Whether the account overrides the default.
 * @param schema Constraints of the value.
 * @param ceiling Highest value the platform allows this account, for numeric settings.
 * @param sensitive Whether the setting is sensitive. A secret key cannot change a sensitive
 *     setting.
 * @param updatedAt When the override was last changed, ISO 8601. {@code null} when not overridden.
 * @param updatedBy Who last changed the override.
 * @param hints Extra hints for showing the setting.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AccountSetting(
    @JsonProperty(value = "key", required = true) String key,
    @JsonProperty(value = "group", required = true) String group,
    @JsonProperty(value = "type", required = true) String type,
    @JsonProperty(value = "label", required = true) String label,
    @JsonProperty(value = "description", required = true) String description,
    @JsonProperty("value") @Nullable JsonNode value,
    @JsonProperty("default") @Nullable JsonNode defaultValue,
    @JsonProperty("is_overridden") boolean isOverridden,
    @JsonProperty("schema") @Nullable SettingSchema schema,
    @JsonProperty("ceiling") @Nullable Double ceiling,
    @JsonProperty("sensitive") boolean sensitive,
    @JsonProperty("updated_at") @Nullable String updatedAt,
    @JsonProperty("updated_by") @Nullable String updatedBy,
    @JsonProperty("hints") @Nullable JsonNode hints) {

  /**
   * Starts a {@link AccountSetting}.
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
    builder.group = group;
    builder.type = type;
    builder.label = label;
    builder.description = description;
    builder.value = value;
    builder.defaultValue = defaultValue;
    builder.isOverridden = isOverridden;
    builder.schema = schema;
    builder.ceiling = ceiling;
    builder.sensitive = sensitive;
    builder.updatedAt = updatedAt;
    builder.updatedBy = updatedBy;
    builder.hints = hints;
    return builder;
  }

  /** Builder of {@link AccountSetting}. */
  public static final class Builder {
    private @Nullable String key;
    private @Nullable String group;
    private @Nullable String type;
    private @Nullable String label;
    private @Nullable String description;
    private @Nullable JsonNode value;
    private @Nullable JsonNode defaultValue;
    private @Nullable Boolean isOverridden;
    private @Nullable SettingSchema schema;
    private @Nullable Double ceiling;
    private @Nullable Boolean sensitive;
    private @Nullable String updatedAt;
    private @Nullable String updatedBy;
    private @Nullable JsonNode hints;

    private Builder() {}

    /**
     * Sets {@code key}: setting key, for example {@code currencies.default}.
     *
     * @param key the value
     * @return this builder
     */
    public Builder key(@Nullable String key) {
      this.key = key;
      return this;
    }

    /**
     * Sets {@code group}: group the setting is shown in.
     *
     * @param group the value
     * @return this builder
     */
    public Builder group(@Nullable String group) {
      this.group = group;
      return this;
    }

    /**
     * Sets {@code type}: value type, for example {@code number}, {@code boolean} or {@code enum}.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable String type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code label}: human-readable name.
     *
     * @param label the value
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    /**
     * Sets {@code description}: what the setting does.
     *
     * @param description the value
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets {@code value}: the effective value.
     *
     * @param value the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder value(@Nullable JsonNode value) {
      this.value = value;
      return this;
    }

    /**
     * Sets {@code defaultValue}: the value when not overridden.
     *
     * @param defaultValue the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder defaultValue(@Nullable JsonNode defaultValue) {
      this.defaultValue = defaultValue;
      return this;
    }

    /**
     * Sets {@code isOverridden}: whether the account overrides the default.
     *
     * @param isOverridden the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder isOverridden(@Nullable Boolean isOverridden) {
      this.isOverridden = isOverridden;
      return this;
    }

    /**
     * Sets {@code schema}: constraints of the value.
     *
     * @param schema the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder schema(@Nullable SettingSchema schema) {
      this.schema = schema;
      return this;
    }

    /**
     * Sets {@code ceiling}: highest value the platform allows this account, for numeric settings.
     *
     * @param ceiling the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder ceiling(@Nullable Double ceiling) {
      this.ceiling = ceiling;
      return this;
    }

    /**
     * Sets {@code sensitive}: whether the setting is sensitive. A secret key cannot change a
     * sensitive setting.
     *
     * @param sensitive the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder sensitive(@Nullable Boolean sensitive) {
      this.sensitive = sensitive;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the override was last changed, ISO 8601. {@code null} when not
     * overridden.
     *
     * @param updatedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code updatedBy}: who last changed the override.
     *
     * @param updatedBy the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder updatedBy(@Nullable String updatedBy) {
      this.updatedBy = updatedBy;
      return this;
    }

    /**
     * Sets {@code hints}: extra hints for showing the setting.
     *
     * @param hints the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder hints(@Nullable JsonNode hints) {
      this.hints = hints;
      return this;
    }

    /**
     * Builds the {@link AccountSetting}.
     *
     * @return a new {@link AccountSetting}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public AccountSetting build() {
      return new AccountSetting(
          Models.required(key, "key"),
          Models.required(group, "group"),
          Models.required(type, "type"),
          Models.required(label, "label"),
          Models.required(description, "description"),
          value,
          defaultValue,
          isOverridden == null ? false : isOverridden,
          schema,
          ceiling,
          sensitive == null ? false : sensitive,
          updatedAt,
          updatedBy,
          hints);
    }
  }
}
