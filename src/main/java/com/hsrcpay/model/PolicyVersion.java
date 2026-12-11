package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One entry of the version history.
 *
 * @param id Policy version id.
 * @param version Version number.
 * @param status Status of the version.
 * @param createdBy Who saved the version.
 * @param createdAt When the version was saved, ISO 8601.
 * @param ruleCount Number of rules.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PolicyVersion(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "version", required = true) int version,
    @JsonProperty(value = "status", required = true) PolicyStatus status,
    @JsonProperty("created_by") @Nullable String createdBy,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "rule_count", required = true) int ruleCount) {

  /**
   * Starts a {@link PolicyVersion}.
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
    builder.version = version;
    builder.status = status;
    builder.createdBy = createdBy;
    builder.createdAt = createdAt;
    builder.ruleCount = ruleCount;
    return builder;
  }

  /** Builder of {@link PolicyVersion}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable Integer version;
    private @Nullable PolicyStatus status;
    private @Nullable String createdBy;
    private @Nullable String createdAt;
    private @Nullable Integer ruleCount;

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
     * Sets {@code ruleCount}: number of rules.
     *
     * @param ruleCount the value
     * @return this builder
     */
    public Builder ruleCount(int ruleCount) {
      this.ruleCount = ruleCount;
      return this;
    }

    /**
     * Builds the {@link PolicyVersion}.
     *
     * @return a new {@link PolicyVersion}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PolicyVersion build() {
      return new PolicyVersion(
          Models.required(id, "id"),
          Models.required(version, "version"),
          Models.required(status, "status"),
          createdBy,
          Models.required(createdAt, "createdAt"),
          Models.required(ruleCount, "ruleCount"));
    }
  }
}
