package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A billing or shipping address of a customer.
 *
 * @param id Address id.
 * @param customerId Customer the address belongs to.
 * @param type What the address is used for.
 * @param isDefault Whether this is the default address of its type.
 * @param label Your label for the address.
 * @param country Country code.
 * @param city City.
 * @param state State or province.
 * @param line1 First address line.
 * @param line2 Second address line.
 * @param zip Postal code.
 * @param deleted Whether the address was deleted.
 * @param deletedAt When the address was deleted, ISO 8601.
 * @param createdAt When the address was created, ISO 8601.
 * @param updatedAt When the address last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CustomerAddress(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "customer_id", required = true) String customerId,
    @JsonProperty(value = "type", required = true) AddressType type,
    @JsonProperty("is_default") boolean isDefault,
    @JsonProperty("label") @Nullable String label,
    @JsonProperty(value = "country", required = true) String country,
    @JsonProperty("city") @Nullable String city,
    @JsonProperty("state") @Nullable String state,
    @JsonProperty("line1") @Nullable String line1,
    @JsonProperty("line2") @Nullable String line2,
    @JsonProperty("zip") @Nullable String zip,
    @JsonProperty("deleted") boolean deleted,
    @JsonProperty("deleted_at") @Nullable String deletedAt,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link CustomerAddress}.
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
    builder.customerId = customerId;
    builder.type = type;
    builder.isDefault = isDefault;
    builder.label = label;
    builder.country = country;
    builder.city = city;
    builder.state = state;
    builder.line1 = line1;
    builder.line2 = line2;
    builder.zip = zip;
    builder.deleted = deleted;
    builder.deletedAt = deletedAt;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link CustomerAddress}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String customerId;
    private @Nullable AddressType type;
    private @Nullable Boolean isDefault;
    private @Nullable String label;
    private @Nullable String country;
    private @Nullable String city;
    private @Nullable String state;
    private @Nullable String line1;
    private @Nullable String line2;
    private @Nullable String zip;
    private @Nullable Boolean deleted;
    private @Nullable String deletedAt;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: address id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code customerId}: customer the address belongs to.
     *
     * @param customerId the value
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code type}: what the address is used for.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable AddressType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code isDefault}: whether this is the default address of its type.
     *
     * @param isDefault the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder isDefault(@Nullable Boolean isDefault) {
      this.isDefault = isDefault;
      return this;
    }

    /**
     * Sets {@code label}: your label for the address.
     *
     * @param label the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    /**
     * Sets {@code country}: country code.
     *
     * @param country the value
     * @return this builder
     */
    public Builder country(@Nullable String country) {
      this.country = country;
      return this;
    }

    /**
     * Sets {@code city}: city.
     *
     * @param city the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder city(@Nullable String city) {
      this.city = city;
      return this;
    }

    /**
     * Sets {@code state}: state or province.
     *
     * @param state the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder state(@Nullable String state) {
      this.state = state;
      return this;
    }

    /**
     * Sets {@code line1}: first address line.
     *
     * @param line1 the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder line1(@Nullable String line1) {
      this.line1 = line1;
      return this;
    }

    /**
     * Sets {@code line2}: second address line.
     *
     * @param line2 the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder line2(@Nullable String line2) {
      this.line2 = line2;
      return this;
    }

    /**
     * Sets {@code zip}: postal code.
     *
     * @param zip the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder zip(@Nullable String zip) {
      this.zip = zip;
      return this;
    }

    /**
     * Sets {@code deleted}: whether the address was deleted.
     *
     * @param deleted the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder deleted(@Nullable Boolean deleted) {
      this.deleted = deleted;
      return this;
    }

    /**
     * Sets {@code deletedAt}: when the address was deleted, ISO 8601.
     *
     * @param deletedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder deletedAt(@Nullable String deletedAt) {
      this.deletedAt = deletedAt;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the address was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the address last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link CustomerAddress}.
     *
     * @return a new {@link CustomerAddress}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CustomerAddress build() {
      return new CustomerAddress(
          Models.required(id, "id"),
          Models.required(customerId, "customerId"),
          Models.required(type, "type"),
          isDefault == null ? false : isDefault,
          label,
          Models.required(country, "country"),
          city,
          state,
          line1,
          line2,
          zip,
          deleted == null ? false : deleted,
          deletedAt,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
