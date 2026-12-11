package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One change of a setting.
 *
 * @param id Entry id.
 * @param accountId Account of the setting.
 * @param actorType Who made the change.
 * @param actorId Id of the user, key or system process.
 * @param action What the change did.
 * @param resourceType Always {@code account_setting}.
 * @param resourceId The setting key.
 * @param scopeType Scope of the change, for example {@code account}.
 * @param scopeId Id of the scope.
 * @param before Value before the change.
 * @param after Value after the change.
 * @param requestId Request that made the change.
 * @param createdAt When the change was made, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SettingsAuditEntry(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "actor_type", required = true) SettingsAuditActorType actorType,
    @JsonProperty(value = "actor_id", required = true) String actorId,
    @JsonProperty(value = "action", required = true) SettingsAuditAction action,
    @JsonProperty(value = "resource_type", required = true) String resourceType,
    @JsonProperty(value = "resource_id", required = true) String resourceId,
    @JsonProperty(value = "scope_type", required = true) String scopeType,
    @JsonProperty(value = "scope_id", required = true) String scopeId,
    @JsonProperty("before") @Nullable JsonNode before,
    @JsonProperty("after") @Nullable JsonNode after,
    @JsonProperty("request_id") @Nullable String requestId,
    @JsonProperty(value = "created_at", required = true) String createdAt) {

  /**
   * Starts a {@link SettingsAuditEntry}.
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
    builder.id = id;
    builder.accountId = accountId;
    builder.actorType = actorType;
    builder.actorId = actorId;
    builder.action = action;
    builder.resourceType = resourceType;
    builder.resourceId = resourceId;
    builder.scopeType = scopeType;
    builder.scopeId = scopeId;
    builder.before = before;
    builder.after = after;
    builder.requestId = requestId;
    builder.createdAt = createdAt;
    return builder;
  }

  /** Builder of {@link SettingsAuditEntry}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable SettingsAuditActorType actorType;
    private @Nullable String actorId;
    private @Nullable SettingsAuditAction action;
    private @Nullable String resourceType;
    private @Nullable String resourceId;
    private @Nullable String scopeType;
    private @Nullable String scopeId;
    private @Nullable JsonNode before;
    private @Nullable JsonNode after;
    private @Nullable String requestId;
    private @Nullable String createdAt;

    private Builder() {}

    /**
     * Sets {@code id}: entry id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account of the setting.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code actorType}: who made the change.
     *
     * @param actorType the value
     * @return this builder
     */
    public Builder actorType(@Nullable SettingsAuditActorType actorType) {
      this.actorType = actorType;
      return this;
    }

    /**
     * Sets {@code actorId}: id of the user, key or system process.
     *
     * @param actorId the value
     * @return this builder
     */
    public Builder actorId(@Nullable String actorId) {
      this.actorId = actorId;
      return this;
    }

    /**
     * Sets {@code action}: what the change did.
     *
     * @param action the value
     * @return this builder
     */
    public Builder action(@Nullable SettingsAuditAction action) {
      this.action = action;
      return this;
    }

    /**
     * Sets {@code resourceType}: always {@code account_setting}.
     *
     * @param resourceType the value
     * @return this builder
     */
    public Builder resourceType(@Nullable String resourceType) {
      this.resourceType = resourceType;
      return this;
    }

    /**
     * Sets {@code resourceId}: the setting key.
     *
     * @param resourceId the value
     * @return this builder
     */
    public Builder resourceId(@Nullable String resourceId) {
      this.resourceId = resourceId;
      return this;
    }

    /**
     * Sets {@code scopeType}: scope of the change, for example {@code account}.
     *
     * @param scopeType the value
     * @return this builder
     */
    public Builder scopeType(@Nullable String scopeType) {
      this.scopeType = scopeType;
      return this;
    }

    /**
     * Sets {@code scopeId}: id of the scope.
     *
     * @param scopeId the value
     * @return this builder
     */
    public Builder scopeId(@Nullable String scopeId) {
      this.scopeId = scopeId;
      return this;
    }

    /**
     * Sets {@code before}: value before the change.
     *
     * @param before the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder before(@Nullable JsonNode before) {
      this.before = before;
      return this;
    }

    /**
     * Sets {@code after}: value after the change.
     *
     * @param after the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder after(@Nullable JsonNode after) {
      this.after = after;
      return this;
    }

    /**
     * Sets {@code requestId}: request that made the change.
     *
     * @param requestId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder requestId(@Nullable String requestId) {
      this.requestId = requestId;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the change was made, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Builds the {@link SettingsAuditEntry}.
     *
     * @return a new {@link SettingsAuditEntry}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public SettingsAuditEntry build() {
      return new SettingsAuditEntry(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(actorType, "actorType"),
          Models.required(actorId, "actorId"),
          Models.required(action, "action"),
          Models.required(resourceType, "resourceType"),
          Models.required(resourceId, "resourceId"),
          Models.required(scopeType, "scopeType"),
          Models.required(scopeId, "scopeId"),
          before,
          after,
          requestId,
          Models.required(createdAt, "createdAt"));
    }
  }
}
