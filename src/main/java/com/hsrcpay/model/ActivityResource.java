package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The resource of an activity event.
 *
 * @param type Resource type, for example {@code payment}.
 * @param id Resource id.
 * @param label Readable label of the resource.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ActivityResource(
    @JsonProperty(value = "type", required = true) String type,
    @JsonProperty("id") @Nullable String id,
    @JsonProperty("label") @Nullable String label) {

  /**
   * Starts a {@link ActivityResource}.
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
    builder.label = label;
    return builder;
  }

  /** Builder of {@link ActivityResource}. */
  public static final class Builder {
    private @Nullable String type;
    private @Nullable String id;
    private @Nullable String label;

    private Builder() {}

    /**
     * Sets {@code type}: resource type, for example {@code payment}.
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
     * Sets {@code label}: readable label of the resource.
     *
     * @param label the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    /**
     * Builds the {@link ActivityResource}.
     *
     * @return a new {@link ActivityResource}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ActivityResource build() {
      return new ActivityResource(Models.required(type, "type"), id, label);
    }
  }
}
