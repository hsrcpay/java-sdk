package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A person or company that payments, subscriptions and invoices belong to.
 *
 * @param id Customer id.
 * @param accountId Account the customer belongs to.
 * @param name Name.
 * @param email Email address.
 * @param phone Phone number.
 * @param country Country code.
 * @param externalReference Your own id for this customer, unique per account among live customers.
 * @param alternateEmails Further email addresses.
 * @param isGuest Whether this is a guest checkout identity rather than a saved customer.
 * @param metadata Your key-value data.
 * @param deleted Whether the customer was deleted.
 * @param addresses Billing and shipping addresses.
 * @param createdAt When the customer was created, ISO 8601.
 * @param updatedAt When the customer last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Customer(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty("name") @Nullable String name,
    @JsonProperty("email") @Nullable String email,
    @JsonProperty("phone") @Nullable String phone,
    @JsonProperty("country") @Nullable String country,
    @JsonProperty("external_reference") @Nullable String externalReference,
    @JsonProperty("alternate_emails") List<String> alternateEmails,
    @JsonProperty("is_guest") boolean isGuest,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty("deleted") boolean deleted,
    @JsonProperty("addresses") List<CustomerAddress> addresses,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public Customer {
    alternateEmails = Models.list(alternateEmails);
    metadata = Models.map(metadata);
    addresses = Models.list(addresses);
  }

  /**
   * Starts a {@link Customer}.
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
    builder.email = email;
    builder.phone = phone;
    builder.country = country;
    builder.externalReference = externalReference;
    builder.alternateEmails = alternateEmails;
    builder.isGuest = isGuest;
    builder.metadata = metadata;
    builder.deleted = deleted;
    builder.addresses = addresses;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Customer}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String name;
    private @Nullable String email;
    private @Nullable String phone;
    private @Nullable String country;
    private @Nullable String externalReference;
    private @Nullable List<String> alternateEmails;
    private @Nullable Boolean isGuest;
    private @Nullable Map<String, Object> metadata;
    private @Nullable Boolean deleted;
    private @Nullable List<CustomerAddress> addresses;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: customer id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the customer belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code name}: name.
     *
     * @param name the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets {@code email}: email address.
     *
     * @param email the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder email(@Nullable String email) {
      this.email = email;
      return this;
    }

    /**
     * Sets {@code phone}: phone number.
     *
     * @param phone the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder phone(@Nullable String phone) {
      this.phone = phone;
      return this;
    }

    /**
     * Sets {@code country}: country code.
     *
     * @param country the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder country(@Nullable String country) {
      this.country = country;
      return this;
    }

    /**
     * Sets {@code externalReference}: your own id for this customer, unique per account among live
     * customers.
     *
     * @param externalReference the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder externalReference(@Nullable String externalReference) {
      this.externalReference = externalReference;
      return this;
    }

    /**
     * Sets {@code alternateEmails}: further email addresses.
     *
     * @param alternateEmails the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder alternateEmails(@Nullable List<String> alternateEmails) {
      this.alternateEmails = alternateEmails;
      return this;
    }

    /**
     * Sets {@code isGuest}: whether this is a guest checkout identity rather than a saved customer.
     *
     * @param isGuest the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder isGuest(@Nullable Boolean isGuest) {
      this.isGuest = isGuest;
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
     * Sets {@code deleted}: whether the customer was deleted.
     *
     * @param deleted the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder deleted(@Nullable Boolean deleted) {
      this.deleted = deleted;
      return this;
    }

    /**
     * Sets {@code addresses}: billing and shipping addresses.
     *
     * @param addresses the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder addresses(@Nullable List<CustomerAddress> addresses) {
      this.addresses = addresses;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the customer was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the customer last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Customer}.
     *
     * @return a new {@link Customer}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Customer build() {
      return new Customer(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          name,
          email,
          phone,
          country,
          externalReference,
          alternateEmails,
          isGuest == null ? false : isGuest,
          metadata,
          deleted == null ? false : deleted,
          addresses,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
