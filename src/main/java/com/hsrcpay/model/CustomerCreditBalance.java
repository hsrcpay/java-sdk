package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The credit a customer holds in one currency.
 *
 * @param id Balance id.
 * @param customerId Customer the balance belongs to.
 * @param currency Currency of the balance.
 * @param amount Balance in minor units. The API sends it as an integer string.
 * @param createdAt When the balance was created, ISO 8601.
 * @param updatedAt When the balance last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CustomerCreditBalance(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "customer_id", required = true) String customerId,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonFormat(shape = JsonFormat.Shape.STRING) @JsonProperty(value = "amount", required = true)
        long amount,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link CustomerCreditBalance}.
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
    builder.currency = currency;
    builder.amount = amount;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link CustomerCreditBalance}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String customerId;
    private @Nullable Currency currency;
    private @Nullable Long amount;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: balance id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code customerId}: customer the balance belongs to.
     *
     * @param customerId the value
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code currency}: currency of the balance.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code amount}: balance in minor units. The API sends it as an integer string.
     *
     * @param amount the value
     * @return this builder
     */
    public Builder amount(long amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the balance was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the balance last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link CustomerCreditBalance}.
     *
     * @return a new {@link CustomerCreditBalance}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CustomerCreditBalance build() {
      return new CustomerCreditBalance(
          Models.required(id, "id"),
          Models.required(customerId, "customerId"),
          Models.required(currency, "currency"),
          Models.required(amount, "amount"),
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
