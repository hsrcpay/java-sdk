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
 * A connection of the account to a payment provider.
 *
 * @param id Config id.
 * @param accountId Account the config belongs to.
 * @param name Display name.
 * @param providerIdentifier Identifier of the provider in the catalog.
 * @param status Whether the config takes payments.
 * @param webhookUrl URL to paste into the provider's dashboard so it can send notifications. {@code
 *     null} when the provider sends none.
 * @param credentials The credentials, masked: a secret field comes back as <code>
 *     &#123; "secret": true, "set": bool, "hint": .. &#125;</code>, the other fields as stored.
 * @param options Non-secret provider settings.
 * @param allowedCapabilities The methods the merchant contract allows, a subset of the provider
 *     capabilities. Amounts in it are decimal strings.
 * @param definitionHashAtWrite Hash of the provider definition the config was last written against.
 * @param definitionIssues What the current provider definition no longer accepts in this config.
 *     Empty when the config is valid.
 * @param metadata Your key-value data.
 * @param deleted Whether the config is deleted.
 * @param createdAt When the config was created, ISO 8601.
 * @param updatedAt When the config last changed, ISO 8601.
 * @param feeRules The fee rules, without labels. Present on {@code retrieve}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentProviderConfig(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty(value = "provider_identifier", required = true) String providerIdentifier,
    @JsonProperty(value = "status", required = true) PaymentProviderConfigStatus status,
    @JsonProperty("webhook_url") @Nullable String webhookUrl,
    @JsonProperty("credentials") Map<String, JsonNode> credentials,
    @JsonProperty("options") Map<String, JsonNode> options,
    @JsonProperty("allowed_capabilities") List<JsonNode> allowedCapabilities,
    @JsonProperty(value = "definition_hash_at_write", required = true) String definitionHashAtWrite,
    @JsonProperty("definition_issues") List<DefinitionIssue> definitionIssues,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty("deleted") boolean deleted,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("fee_rules") List<FeeRule> feeRules) {

  /** Copies collections so the record stays immutable. */
  public PaymentProviderConfig {
    credentials = Models.map(credentials);
    options = Models.map(options);
    allowedCapabilities = Models.list(allowedCapabilities);
    definitionIssues = Models.list(definitionIssues);
    metadata = Models.map(metadata);
    feeRules = Models.list(feeRules);
  }

  /**
   * Starts a {@link PaymentProviderConfig}.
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
    builder.name = name;
    builder.providerIdentifier = providerIdentifier;
    builder.status = status;
    builder.webhookUrl = webhookUrl;
    builder.credentials = credentials;
    builder.options = options;
    builder.allowedCapabilities = allowedCapabilities;
    builder.definitionHashAtWrite = definitionHashAtWrite;
    builder.definitionIssues = definitionIssues;
    builder.metadata = metadata;
    builder.deleted = deleted;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.feeRules = feeRules;
    return builder;
  }

  /** Builder of {@link PaymentProviderConfig}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String name;
    private @Nullable String providerIdentifier;
    private @Nullable PaymentProviderConfigStatus status;
    private @Nullable String webhookUrl;
    private @Nullable Map<String, JsonNode> credentials;
    private @Nullable Map<String, JsonNode> options;
    private @Nullable List<JsonNode> allowedCapabilities;
    private @Nullable String definitionHashAtWrite;
    private @Nullable List<DefinitionIssue> definitionIssues;
    private @Nullable Map<String, Object> metadata;
    private @Nullable Boolean deleted;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable List<FeeRule> feeRules;

    private Builder() {}

    /**
     * Sets {@code id}: config id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the config belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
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
     * Sets {@code providerIdentifier}: identifier of the provider in the catalog.
     *
     * @param providerIdentifier the value
     * @return this builder
     */
    public Builder providerIdentifier(@Nullable String providerIdentifier) {
      this.providerIdentifier = providerIdentifier;
      return this;
    }

    /**
     * Sets {@code status}: whether the config takes payments.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable PaymentProviderConfigStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code webhookUrl}: URL to paste into the provider's dashboard so it can send
     * notifications. {@code null} when the provider sends none.
     *
     * @param webhookUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder webhookUrl(@Nullable String webhookUrl) {
      this.webhookUrl = webhookUrl;
      return this;
    }

    /**
     * Sets {@code credentials}: the credentials, masked: a secret field comes back as <code>
     * &#123; "secret": true, "set": bool, "hint": .. &#125;</code>, the other fields as stored.
     *
     * @param credentials the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder credentials(@Nullable Map<String, JsonNode> credentials) {
      this.credentials = credentials;
      return this;
    }

    /**
     * Sets {@code options}: non-secret provider settings.
     *
     * @param options the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder options(@Nullable Map<String, JsonNode> options) {
      this.options = options;
      return this;
    }

    /**
     * Sets {@code allowedCapabilities}: the methods the merchant contract allows, a subset of the
     * provider capabilities. Amounts in it are decimal strings.
     *
     * @param allowedCapabilities the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder allowedCapabilities(@Nullable List<JsonNode> allowedCapabilities) {
      this.allowedCapabilities = allowedCapabilities;
      return this;
    }

    /**
     * Sets {@code definitionHashAtWrite}: hash of the provider definition the config was last
     * written against.
     *
     * @param definitionHashAtWrite the value
     * @return this builder
     */
    public Builder definitionHashAtWrite(@Nullable String definitionHashAtWrite) {
      this.definitionHashAtWrite = definitionHashAtWrite;
      return this;
    }

    /**
     * Sets {@code definitionIssues}: what the current provider definition no longer accepts in this
     * config. Empty when the config is valid.
     *
     * @param definitionIssues the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder definitionIssues(@Nullable List<DefinitionIssue> definitionIssues) {
      this.definitionIssues = definitionIssues;
      return this;
    }

    /**
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code deleted}: whether the config is deleted.
     *
     * @param deleted the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder deleted(@Nullable Boolean deleted) {
      this.deleted = deleted;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the config was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the config last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code feeRules}: the fee rules, without labels. Present on {@code retrieve}.
     *
     * @param feeRules the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder feeRules(@Nullable List<FeeRule> feeRules) {
      this.feeRules = feeRules;
      return this;
    }

    /**
     * Builds the {@link PaymentProviderConfig}.
     *
     * @return a new {@link PaymentProviderConfig}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentProviderConfig build() {
      return new PaymentProviderConfig(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(name, "name"),
          Models.required(providerIdentifier, "providerIdentifier"),
          Models.required(status, "status"),
          webhookUrl,
          credentials,
          options,
          allowedCapabilities,
          Models.required(definitionHashAtWrite, "definitionHashAtWrite"),
          definitionIssues,
          metadata,
          deleted == null ? false : deleted,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          feeRules);
    }
  }
}
