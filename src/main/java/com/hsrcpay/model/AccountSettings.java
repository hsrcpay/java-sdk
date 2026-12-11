package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Every setting of an account for one mode.
 *
 * @param mode The mode the values belong to: the mode of the key.
 * @param settings The settings.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AccountSettings(
    @JsonProperty(value = "mode", required = true) SettingsMode mode,
    @JsonProperty("settings") List<AccountSetting> settings) {

  /** Copies collections so the record stays immutable. */
  public AccountSettings {
    settings = Models.list(settings);
  }

  /**
   * Starts a {@link AccountSettings}.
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
    builder.mode = mode;
    builder.settings = settings;
    return builder;
  }

  /** Builder of {@link AccountSettings}. */
  public static final class Builder {
    private @Nullable SettingsMode mode;
    private @Nullable List<AccountSetting> settings;

    private Builder() {}

    /**
     * Sets {@code mode}: the mode the values belong to: the mode of the key.
     *
     * @param mode the value
     * @return this builder
     */
    public Builder mode(@Nullable SettingsMode mode) {
      this.mode = mode;
      return this;
    }

    /**
     * Sets {@code settings}: the settings.
     *
     * @param settings the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder settings(@Nullable List<AccountSetting> settings) {
      this.settings = settings;
      return this;
    }

    /**
     * Builds the {@link AccountSettings}.
     *
     * @return a new {@link AccountSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public AccountSettings build() {
      return new AccountSettings(Models.required(mode, "mode"), settings);
    }
  }
}
