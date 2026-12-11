package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A second resource an action pointed at.
 *
 * @param type Resource type.
 * @param id Resource id.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ActivityTarget(
    @JsonProperty(value = "type", required = true) String type,
    @JsonProperty("id") @Nullable String id) {

  /**
   * Starts a {@link ActivityTarget}.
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
    return builder;
  }

  /** Builder of {@link ActivityTarget}. */
  public static final class Builder {
    private @Nullable String type;
    private @Nullable String id;

    private Builder() {}

    /**
     * Sets {@code type}: resource type.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable String type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code id}: resource id.
     *
     * @param id the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Builds the {@link ActivityTarget}.
     *
     * @return a new {@link ActivityTarget}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ActivityTarget build() {
      return new ActivityTarget(Models.required(type, "type"), id);
    }
  }
}
