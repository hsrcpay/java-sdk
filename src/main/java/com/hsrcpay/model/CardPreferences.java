package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Card options of {@code PaymentPreferences}.
 *
 * @param authentication 3D Secure use: {@code automatic} (default), {@code required} or {@code
 *     off}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CardPreferences(
    @JsonProperty(value = "authentication", required = true) CardAuthentication authentication) {

  /**
   * Starts a {@link CardPreferences}.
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
    builder.authentication = authentication;
    return builder;
  }

  /** Builder of {@link CardPreferences}. */
  public static final class Builder {
    private @Nullable CardAuthentication authentication;

    private Builder() {}

    /**
     * Sets {@code authentication}: 3D Secure use: {@code automatic} (default), {@code required} or
     * {@code off}.
     *
     * @param authentication the value
     * @return this builder
     */
    public Builder authentication(@Nullable CardAuthentication authentication) {
      this.authentication = authentication;
      return this;
    }

    /**
     * Builds the {@link CardPreferences}.
     *
     * @return a new {@link CardPreferences}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CardPreferences build() {
      return new CardPreferences(Models.required(authentication, "authentication"));
    }
  }
}
