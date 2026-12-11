package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A provider of the catalog.
 *
 * @param identifier Stable identifier, for example {@code stripe}. Use it as {@code
 *     provider_identifier} of a config.
 * @param name Display name.
 * @param family Provider family; several identifiers can share one.
 * @param countries Where the provider operates.
 * @param environments Environments the provider runs in.
 * @param definitionHash Hash of the provider definition. Configs record the hash they were written
 *     against.
 * @param credentialsFields Credential fields a config needs.
 * @param optionsFields Option fields a config can set.
 * @param credentialsSchema JSON Schema of the credentials.
 * @param optionsSchema JSON Schema of the options.
 * @param ingest How the provider sends notifications back.
 * @param methodKinds Method kinds the provider supports.
 * @param methodKeys Method keys the provider supports, for example {@code card:visa} or {@code
 *     wallet:cash_app_pay}.
 * @param capabilities Everything the provider can do, per method. Amounts in it are decimal
 *     strings.
 * @param suggestedAllowedCapabilities What a new config should start with: every method, with only
 *     the card flows the provider gives to every merchant. Same shape as {@code capabilities}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentProvider(
    @JsonProperty(value = "identifier", required = true) String identifier,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty(value = "family", required = true) String family,
    @JsonProperty(value = "countries", required = true) ProviderCountries countries,
    @JsonProperty("environments") List<ProviderEnvironment> environments,
    @JsonProperty(value = "definition_hash", required = true) String definitionHash,
    @JsonProperty("credentials_fields") List<ProviderField> credentialsFields,
    @JsonProperty("options_fields") List<ProviderField> optionsFields,
    @JsonProperty("credentials_schema") @Nullable JsonNode credentialsSchema,
    @JsonProperty("options_schema") @Nullable JsonNode optionsSchema,
    @JsonProperty("ingest") @Nullable JsonNode ingest,
    @JsonProperty("method_kinds") List<MethodKind> methodKinds,
    @JsonProperty("method_keys") List<String> methodKeys,
    @JsonProperty("capabilities") List<JsonNode> capabilities,
    @JsonProperty("suggested_allowed_capabilities") List<JsonNode> suggestedAllowedCapabilities) {

  /** Copies collections so the record stays immutable. */
  public PaymentProvider {
    environments = Models.list(environments);
    credentialsFields = Models.list(credentialsFields);
    optionsFields = Models.list(optionsFields);
    methodKinds = Models.list(methodKinds);
    methodKeys = Models.list(methodKeys);
    capabilities = Models.list(capabilities);
    suggestedAllowedCapabilities = Models.list(suggestedAllowedCapabilities);
  }

  /**
   * Starts a {@link PaymentProvider}.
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
    builder.identifier = identifier;
    builder.name = name;
    builder.family = family;
    builder.countries = countries;
    builder.environments = environments;
    builder.definitionHash = definitionHash;
    builder.credentialsFields = credentialsFields;
    builder.optionsFields = optionsFields;
    builder.credentialsSchema = credentialsSchema;
    builder.optionsSchema = optionsSchema;
    builder.ingest = ingest;
    builder.methodKinds = methodKinds;
    builder.methodKeys = methodKeys;
    builder.capabilities = capabilities;
    builder.suggestedAllowedCapabilities = suggestedAllowedCapabilities;
    return builder;
  }

  /** Builder of {@link PaymentProvider}. */
  public static final class Builder {
    private @Nullable String identifier;
    private @Nullable String name;
    private @Nullable String family;
    private @Nullable ProviderCountries countries;
    private @Nullable List<ProviderEnvironment> environments;
    private @Nullable String definitionHash;
    private @Nullable List<ProviderField> credentialsFields;
    private @Nullable List<ProviderField> optionsFields;
    private @Nullable JsonNode credentialsSchema;
    private @Nullable JsonNode optionsSchema;
    private @Nullable JsonNode ingest;
    private @Nullable List<MethodKind> methodKinds;
    private @Nullable List<String> methodKeys;
    private @Nullable List<JsonNode> capabilities;
    private @Nullable List<JsonNode> suggestedAllowedCapabilities;

    private Builder() {}

    /**
     * Sets {@code identifier}: stable identifier, for example {@code stripe}. Use it as {@code
     * provider_identifier} of a config.
     *
     * @param identifier the value
     * @return this builder
     */
    public Builder identifier(@Nullable String identifier) {
      this.identifier = identifier;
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
     * Sets {@code family}: provider family; several identifiers can share one.
     *
     * @param family the value
     * @return this builder
     */
    public Builder family(@Nullable String family) {
      this.family = family;
      return this;
    }

    /**
     * Sets {@code countries}: where the provider operates.
     *
     * @param countries the value
     * @return this builder
     */
    public Builder countries(@Nullable ProviderCountries countries) {
      this.countries = countries;
      return this;
    }

    /**
     * Sets {@code environments}: environments the provider runs in.
     *
     * @param environments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder environments(@Nullable List<ProviderEnvironment> environments) {
      this.environments = environments;
      return this;
    }

    /**
     * Sets {@code definitionHash}: hash of the provider definition. Configs record the hash they
     * were written against.
     *
     * @param definitionHash the value
     * @return this builder
     */
    public Builder definitionHash(@Nullable String definitionHash) {
      this.definitionHash = definitionHash;
      return this;
    }

    /**
     * Sets {@code credentialsFields}: credential fields a config needs.
     *
     * @param credentialsFields the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder credentialsFields(@Nullable List<ProviderField> credentialsFields) {
      this.credentialsFields = credentialsFields;
      return this;
    }

    /**
     * Sets {@code optionsFields}: option fields a config can set.
     *
     * @param optionsFields the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder optionsFields(@Nullable List<ProviderField> optionsFields) {
      this.optionsFields = optionsFields;
      return this;
    }

    /**
     * Sets {@code credentialsSchema}: JSON Schema of the credentials.
     *
     * @param credentialsSchema the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder credentialsSchema(@Nullable JsonNode credentialsSchema) {
      this.credentialsSchema = credentialsSchema;
      return this;
    }

    /**
     * Sets {@code optionsSchema}: JSON Schema of the options.
     *
     * @param optionsSchema the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder optionsSchema(@Nullable JsonNode optionsSchema) {
      this.optionsSchema = optionsSchema;
      return this;
    }

    /**
     * Sets {@code ingest}: how the provider sends notifications back.
     *
     * @param ingest the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder ingest(@Nullable JsonNode ingest) {
      this.ingest = ingest;
      return this;
    }

    /**
     * Sets {@code methodKinds}: method kinds the provider supports.
     *
     * @param methodKinds the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKinds(@Nullable List<MethodKind> methodKinds) {
      this.methodKinds = methodKinds;
      return this;
    }

    /**
     * Sets {@code methodKeys}: method keys the provider supports, for example {@code card:visa} or
     * {@code wallet:cash_app_pay}.
     *
     * @param methodKeys the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKeys(@Nullable List<String> methodKeys) {
      this.methodKeys = methodKeys;
      return this;
    }

    /**
     * Sets {@code capabilities}: everything the provider can do, per method. Amounts in it are
     * decimal strings.
     *
     * @param capabilities the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder capabilities(@Nullable List<JsonNode> capabilities) {
      this.capabilities = capabilities;
      return this;
    }

    /**
     * Sets {@code suggestedAllowedCapabilities}: what a new config should start with: every method,
     * with only the card flows the provider gives to every merchant. Same shape as {@code
     * capabilities}.
     *
     * @param suggestedAllowedCapabilities the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder suggestedAllowedCapabilities(
        @Nullable List<JsonNode> suggestedAllowedCapabilities) {
      this.suggestedAllowedCapabilities = suggestedAllowedCapabilities;
      return this;
    }

    /**
     * Builds the {@link PaymentProvider}.
     *
     * @return a new {@link PaymentProvider}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentProvider build() {
      return new PaymentProvider(
          Models.required(identifier, "identifier"),
          Models.required(name, "name"),
          Models.required(family, "family"),
          Models.required(countries, "countries"),
          environments,
          Models.required(definitionHash, "definitionHash"),
          credentialsFields,
          optionsFields,
          credentialsSchema,
          optionsSchema,
          ingest,
          methodKinds,
          methodKeys,
          capabilities,
          suggestedAllowedCapabilities);
    }
  }
}
