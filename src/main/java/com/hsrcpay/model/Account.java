package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A merchant account.
 *
 * @param id Account id.
 * @param workspaceId Workspace the account belongs to.
 * @param name Display name.
 * @param country Country of the account.
 * @param currency Default currency.
 * @param timezone IANA time zone, for example {@code Europe/Istanbul}.
 * @param prodAccountId Sandbox accounts: the live account this one belongs to.
 * @param deleted Whether the account is deleted.
 * @param metadata Your key-value data.
 * @param createdAt When the account was created, ISO 8601.
 * @param updatedAt When the account last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Account(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty("workspace_id") @Nullable String workspaceId,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty(value = "country", required = true) AccountCountry country,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "timezone", required = true) String timezone,
    @JsonProperty("prod_account_id") @Nullable String prodAccountId,
    @JsonProperty("deleted") boolean deleted,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public Account {
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link Account}.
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
    builder.workspaceId = workspaceId;
    builder.name = name;
    builder.country = country;
    builder.currency = currency;
    builder.timezone = timezone;
    builder.prodAccountId = prodAccountId;
    builder.deleted = deleted;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Account}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String workspaceId;
    private @Nullable String name;
    private @Nullable AccountCountry country;
    private @Nullable Currency currency;
    private @Nullable String timezone;
    private @Nullable String prodAccountId;
    private @Nullable Boolean deleted;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: account id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code workspaceId}: workspace the account belongs to.
     *
     * @param workspaceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder workspaceId(@Nullable String workspaceId) {
      this.workspaceId = workspaceId;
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
     * Sets {@code country}: country of the account.
     *
     * @param country the value
     * @return this builder
     */
    public Builder country(@Nullable AccountCountry country) {
      this.country = country;
      return this;
    }

    /**
     * Sets {@code currency}: default currency.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code timezone}: IANA time zone, for example {@code Europe/Istanbul}.
     *
     * @param timezone the value
     * @return this builder
     */
    public Builder timezone(@Nullable String timezone) {
      this.timezone = timezone;
      return this;
    }

    /**
     * Sets {@code prodAccountId}: sandbox accounts: the live account this one belongs to.
     *
     * @param prodAccountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder prodAccountId(@Nullable String prodAccountId) {
      this.prodAccountId = prodAccountId;
      return this;
    }

    /**
     * Sets {@code deleted}: whether the account is deleted.
     *
     * @param deleted the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder deleted(@Nullable Boolean deleted) {
      this.deleted = deleted;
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
     * Sets {@code createdAt}: when the account was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the account last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Account}.
     *
     * @return a new {@link Account}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Account build() {
      return new Account(
          Models.required(id, "id"),
          workspaceId,
          Models.required(name, "name"),
          Models.required(country, "country"),
          Models.required(currency, "currency"),
          Models.required(timezone, "timezone"),
          prodAccountId,
          deleted == null ? false : deleted,
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
