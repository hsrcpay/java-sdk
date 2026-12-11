package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A provider config as a transaction shows it: identity and state, never credentials.
 *
 * @param id Provider config id.
 * @param accountId Owning account.
 * @param name Name of the config.
 * @param providerIdentifier Provider, for example {@code stripe}.
 * @param status Status of the config.
 * @param deleted Whether the config was deleted.
 * @param createdAt When the config was created, ISO 8601.
 * @param updatedAt When the config last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransactionProviderConfig(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty(value = "provider_identifier", required = true) String providerIdentifier,
    @JsonProperty(value = "status", required = true) String status,
    @JsonProperty("deleted") boolean deleted,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link TransactionProviderConfig}.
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
    builder.deleted = deleted;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link TransactionProviderConfig}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String name;
    private @Nullable String providerIdentifier;
    private @Nullable String status;
    private @Nullable Boolean deleted;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: provider config id.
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
     * Sets {@code name}: name of the config.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets {@code providerIdentifier}: provider, for example {@code stripe}.
     *
     * @param providerIdentifier the value
     * @return this builder
     */
    public Builder providerIdentifier(@Nullable String providerIdentifier) {
      this.providerIdentifier = providerIdentifier;
      return this;
    }

    /**
     * Sets {@code status}: status of the config.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable String status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code deleted}: whether the config was deleted.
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
     * Builds the {@link TransactionProviderConfig}.
     *
     * @return a new {@link TransactionProviderConfig}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public TransactionProviderConfig build() {
      return new TransactionProviderConfig(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(name, "name"),
          Models.required(providerIdentifier, "providerIdentifier"),
          Models.required(status, "status"),
          deleted == null ? false : deleted,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
