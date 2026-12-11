package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A feature value given to one customer outside their subscription.
 *
 * @param id Grant id.
 * @param accountId Account the grant belongs to.
 * @param customerId Customer the grant belongs to.
 * @param featureId Feature granted.
 * @param value The granted value.
 * @param mode How the grant combines with subscription entitlements.
 * @param reason Why the grant was made.
 * @param startsAt When the grant starts, ISO 8601.
 * @param expiresAt When the grant ends, ISO 8601. {@code null} means open-ended; a revoked grant
 *     has it set.
 * @param createdBy Who made the grant.
 * @param createdAt When the grant was created, ISO 8601.
 * @param updatedAt When the grant last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record EntitlementGrant(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "customer_id", required = true) String customerId,
    @JsonProperty(value = "feature_id", required = true) String featureId,
    @JsonProperty(value = "value", required = true) EntitlementValue value,
    @JsonProperty(value = "mode", required = true) GrantMode mode,
    @JsonProperty("reason") @Nullable String reason,
    @JsonProperty(value = "starts_at", required = true) String startsAt,
    @JsonProperty("expires_at") @Nullable String expiresAt,
    @JsonProperty("created_by") @Nullable String createdBy,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link EntitlementGrant}.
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
    builder.customerId = customerId;
    builder.featureId = featureId;
    builder.value = value;
    builder.mode = mode;
    builder.reason = reason;
    builder.startsAt = startsAt;
    builder.expiresAt = expiresAt;
    builder.createdBy = createdBy;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link EntitlementGrant}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String customerId;
    private @Nullable String featureId;
    private @Nullable EntitlementValue value;
    private @Nullable GrantMode mode;
    private @Nullable String reason;
    private @Nullable String startsAt;
    private @Nullable String expiresAt;
    private @Nullable String createdBy;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: grant id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the grant belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code customerId}: customer the grant belongs to.
     *
     * @param customerId the value
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code featureId}: feature granted.
     *
     * @param featureId the value
     * @return this builder
     */
    public Builder featureId(@Nullable String featureId) {
      this.featureId = featureId;
      return this;
    }

    /**
     * Sets {@code value}: the granted value.
     *
     * @param value the value
     * @return this builder
     */
    public Builder value(@Nullable EntitlementValue value) {
      this.value = value;
      return this;
    }

    /**
     * Sets {@code mode}: how the grant combines with subscription entitlements.
     *
     * @param mode the value
     * @return this builder
     */
    public Builder mode(@Nullable GrantMode mode) {
      this.mode = mode;
      return this;
    }

    /**
     * Sets {@code reason}: why the grant was made.
     *
     * @param reason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reason(@Nullable String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Sets {@code startsAt}: when the grant starts, ISO 8601.
     *
     * @param startsAt the value
     * @return this builder
     */
    public Builder startsAt(@Nullable String startsAt) {
      this.startsAt = startsAt;
      return this;
    }

    /**
     * Sets {@code expiresAt}: when the grant ends, ISO 8601. {@code null} means open-ended; a
     * revoked grant has it set.
     *
     * @param expiresAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      this.expiresAt = expiresAt;
      return this;
    }

    /**
     * Sets {@code createdBy}: who made the grant.
     *
     * @param createdBy the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder createdBy(@Nullable String createdBy) {
      this.createdBy = createdBy;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the grant was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the grant last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link EntitlementGrant}.
     *
     * @return a new {@link EntitlementGrant}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public EntitlementGrant build() {
      return new EntitlementGrant(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(customerId, "customerId"),
          Models.required(featureId, "featureId"),
          Models.required(value, "value"),
          Models.required(mode, "mode"),
          reason,
          Models.required(startsAt, "startsAt"),
          expiresAt,
          createdBy,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
