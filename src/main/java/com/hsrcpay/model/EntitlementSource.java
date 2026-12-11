package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One source of an active entitlement.
 *
 * @param type Kind of source.
 * @param id Id of the subscription item or grant.
 * @param value The value this source gives.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record EntitlementSource(
    @JsonProperty(value = "type", required = true) EntitlementSourceType type,
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "value", required = true) EntitlementValue value) {

  /**
   * Starts a {@link EntitlementSource}.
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
    builder.type = type;
    builder.id = id;
    builder.value = value;
    return builder;
  }

  /** Builder of {@link EntitlementSource}. */
  public static final class Builder {
    private @Nullable EntitlementSourceType type;
    private @Nullable String id;
    private @Nullable EntitlementValue value;

    private Builder() {}

    /**
     * Sets {@code type}: kind of source.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable EntitlementSourceType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code id}: id of the subscription item or grant.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code value}: the value this source gives.
     *
     * @param value the value
     * @return this builder
     */
    public Builder value(@Nullable EntitlementValue value) {
      this.value = value;
      return this;
    }

    /**
     * Builds the {@link EntitlementSource}.
     *
     * @return a new {@link EntitlementSource}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public EntitlementSource build() {
      return new EntitlementSource(
          Models.required(type, "type"),
          Models.required(id, "id"),
          Models.required(value, "value"));
    }
  }
}
