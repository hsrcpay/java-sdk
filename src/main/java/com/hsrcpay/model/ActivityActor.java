package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Who did an action.
 *
 * @param type Type of the actor.
 * @param id Set only for the account's own keys; other actor ids stay hidden.
 * @param label Masked label of the actor. Platform actions show as the platform.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ActivityActor(
    @JsonProperty(value = "type", required = true) ActivityActorType type,
    @JsonProperty("id") @Nullable String id,
    @JsonProperty("label") @Nullable String label) {

  /**
   * Starts a {@link ActivityActor}.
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

  /** Builder of {@link ActivityActor}. */
  public static final class Builder {
    private @Nullable ActivityActorType type;
    private @Nullable String id;
    private @Nullable String label;

    private Builder() {}

    /**
     * Sets {@code type}: type of the actor.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable ActivityActorType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code id}: set only for the account's own keys; other actor ids stay hidden.
     *
     * @param id the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code label}: masked label of the actor. Platform actions show as the platform.
     *
     * @param label the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    /**
     * Builds the {@link ActivityActor}.
     *
     * @return a new {@link ActivityActor}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ActivityActor build() {
      return new ActivityActor(Models.required(type, "type"), id, label);
    }
  }
}
