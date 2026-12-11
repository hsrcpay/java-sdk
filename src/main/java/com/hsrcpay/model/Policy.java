package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A version of the routing policy with its rules.
 *
 * @param id Policy version id.
 * @param accountId Owning account.
 * @param version Version number.
 * @param status Status of the version.
 * @param layout Flow editor state, returned as it was sent.
 * @param createdBy Who saved the version.
 * @param createdAt When the version was saved, ISO 8601.
 * @param rules Rules in priority order.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Policy(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "version", required = true) int version,
    @JsonProperty(value = "status", required = true) PolicyStatus status,
    @JsonProperty("layout") @Nullable JsonNode layout,
    @JsonProperty("created_by") @Nullable String createdBy,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty("rules") List<PolicyRule> rules) {

  /** Copies collections so the record stays immutable. */
  public Policy {
    rules = Models.list(rules);
  }

  /**
   * Starts a {@link Policy}.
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
    builder.version = version;
    builder.status = status;
    builder.layout = layout;
    builder.createdBy = createdBy;
    builder.createdAt = createdAt;
    builder.rules = rules;
    return builder;
  }

  /** Builder of {@link Policy}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable Integer version;
    private @Nullable PolicyStatus status;
    private @Nullable JsonNode layout;
    private @Nullable String createdBy;
    private @Nullable String createdAt;
    private @Nullable List<PolicyRule> rules;

    private Builder() {}

    /**
     * Sets {@code id}: policy version id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: owning account.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code version}: version number.
     *
     * @param version the value
     * @return this builder
     */
    public Builder version(int version) {
      this.version = version;
      return this;
    }

    /**
     * Sets {@code status}: status of the version.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable PolicyStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code layout}: flow editor state, returned as it was sent.
     *
     * @param layout the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder layout(@Nullable JsonNode layout) {
      this.layout = layout;
      return this;
    }

    /**
     * Sets {@code createdBy}: who saved the version.
     *
     * @param createdBy the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder createdBy(@Nullable String createdBy) {
      this.createdBy = createdBy;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the version was saved, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code rules}: rules in priority order.
     *
     * @param rules the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder rules(@Nullable List<PolicyRule> rules) {
      this.rules = rules;
      return this;
    }

    /**
     * Builds the {@link Policy}.
     *
     * @return a new {@link Policy}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Policy build() {
      return new Policy(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(version, "version"),
          Models.required(status, "status"),
          layout,
          createdBy,
          Models.required(createdAt, "createdAt"),
          rules);
    }
  }
}
