package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A unit that entitlements refer to.
 *
 * @param id Feature id.
 * @param accountId Owning account.
 * @param lookupKey Key unique per account: lowercase letters, digits, {@code _}, {@code .} or
 *     {@code -}.
 * @param name Display name.
 * @param description Description.
 * @param type Kind of feature.
 * @param aggregation How several sources merge.
 * @param configKind Value shape of a {@code config} feature.
 * @param allowedValues Values a {@code config} feature may take (texts, numbers or booleans).
 * @param unitLabel Unit name of {@code capacity} and {@code credit} features.
 * @param meterId Meter of {@code metered} and {@code credit} features.
 * @param status Lifecycle of the feature.
 * @param metadata Free-form metadata.
 * @param createdAt When the feature was created, ISO 8601.
 * @param updatedAt When the feature last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Feature(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "lookup_key", required = true) String lookupKey,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty("description") @Nullable String description,
    @JsonProperty(value = "type", required = true) FeatureType type,
    @JsonProperty(value = "aggregation", required = true) FeatureAggregation aggregation,
    @JsonProperty("config_kind") @Nullable FeatureConfigKind configKind,
    @JsonProperty("allowed_values") List<JsonNode> allowedValues,
    @JsonProperty("unit_label") @Nullable String unitLabel,
    @JsonProperty("meter_id") @Nullable String meterId,
    @JsonProperty(value = "status", required = true) FeatureStatus status,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public Feature {
    allowedValues = Models.list(allowedValues);
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link Feature}.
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
    builder.lookupKey = lookupKey;
    builder.name = name;
    builder.description = description;
    builder.type = type;
    builder.aggregation = aggregation;
    builder.configKind = configKind;
    builder.allowedValues = allowedValues;
    builder.unitLabel = unitLabel;
    builder.meterId = meterId;
    builder.status = status;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Feature}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String lookupKey;
    private @Nullable String name;
    private @Nullable String description;
    private @Nullable FeatureType type;
    private @Nullable FeatureAggregation aggregation;
    private @Nullable FeatureConfigKind configKind;
    private @Nullable List<JsonNode> allowedValues;
    private @Nullable String unitLabel;
    private @Nullable String meterId;
    private @Nullable FeatureStatus status;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: feature id.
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
     * Sets {@code lookupKey}: key unique per account: lowercase letters, digits, {@code _}, {@code
     * .} or {@code -}.
     *
     * @param lookupKey the value
     * @return this builder
     */
    public Builder lookupKey(@Nullable String lookupKey) {
      this.lookupKey = lookupKey;
      return this;
    }

    /**
     * Sets {@code name}: display name.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets {@code description}: description.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets {@code type}: kind of feature.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable FeatureType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code aggregation}: how several sources merge.
     *
     * @param aggregation the value
     * @return this builder
     */
    public Builder aggregation(@Nullable FeatureAggregation aggregation) {
      this.aggregation = aggregation;
      return this;
    }

    /**
     * Sets {@code configKind}: value shape of a {@code config} feature.
     *
     * @param configKind the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder configKind(@Nullable FeatureConfigKind configKind) {
      this.configKind = configKind;
      return this;
    }

    /**
     * Sets {@code allowedValues}: values a {@code config} feature may take (texts, numbers or
     * booleans).
     *
     * @param allowedValues the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder allowedValues(@Nullable List<JsonNode> allowedValues) {
      this.allowedValues = allowedValues;
      return this;
    }

    /**
     * Sets {@code unitLabel}: unit name of {@code capacity} and {@code credit} features.
     *
     * @param unitLabel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitLabel(@Nullable String unitLabel) {
      this.unitLabel = unitLabel;
      return this;
    }

    /**
     * Sets {@code meterId}: meter of {@code metered} and {@code credit} features.
     *
     * @param meterId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder meterId(@Nullable String meterId) {
      this.meterId = meterId;
      return this;
    }

    /**
     * Sets {@code status}: lifecycle of the feature.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable FeatureStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code metadata}: free-form metadata.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the feature was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the feature last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Feature}.
     *
     * @return a new {@link Feature}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Feature build() {
      return new Feature(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(lookupKey, "lookupKey"),
          Models.required(name, "name"),
          description,
          Models.required(type, "type"),
          Models.required(aggregation, "aggregation"),
          configKind,
          allowedValues,
          unitLabel,
          meterId,
          Models.required(status, "status"),
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
