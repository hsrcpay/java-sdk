package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The payment embedded in a routing plan (core fields only).
 *
 * @param id Payment id.
 * @param accountId Owning account.
 * @param customerId Customer of the payment.
 * @param amount Amount in minor units.
 * @param currency Currency of the amount.
 * @param status Status of the payment.
 * @param metadata Metadata of the payment.
 * @param createdAt When the payment was created, ISO 8601.
 * @param updatedAt When the payment last changed, ISO 8601.
 * @param checkoutSessionId Checkout session that created the payment.
 * @param installments Number of installments.
 * @param routingOrigin What decided the provider order of the last confirm.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RoutingPlanPayment(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty("account_id") @Nullable String accountId,
    @JsonProperty("customer_id") @Nullable String customerId,
    @JsonProperty(value = "amount", required = true) long amount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "status", required = true) PaymentStatus status,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("checkout_session_id") @Nullable String checkoutSessionId,
    @JsonProperty("installments") @Nullable Integer installments,
    @JsonProperty("routing_origin") @Nullable RoutingOrigin routingOrigin) {

  /** Copies collections so the record stays immutable. */
  public RoutingPlanPayment {
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link RoutingPlanPayment}.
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
    builder.customerId = customerId;
    builder.amount = amount;
    builder.currency = currency;
    builder.status = status;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.checkoutSessionId = checkoutSessionId;
    builder.installments = installments;
    builder.routingOrigin = routingOrigin;
    return builder;
  }

  /** Builder of {@link RoutingPlanPayment}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String customerId;
    private @Nullable Long amount;
    private @Nullable Currency currency;
    private @Nullable PaymentStatus status;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable String checkoutSessionId;
    private @Nullable Integer installments;
    private @Nullable RoutingOrigin routingOrigin;

    private Builder() {}

    /**
     * Sets {@code id}: payment id.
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
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code customerId}: customer of the payment.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code amount}: amount in minor units.
     *
     * @param amount the value
     * @return this builder
     */
    public Builder amount(long amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Sets {@code currency}: currency of the amount.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code status}: status of the payment.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable PaymentStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code metadata}: metadata of the payment.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the payment was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the payment last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code checkoutSessionId}: checkout session that created the payment.
     *
     * @param checkoutSessionId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder checkoutSessionId(@Nullable String checkoutSessionId) {
      this.checkoutSessionId = checkoutSessionId;
      return this;
    }

    /**
     * Sets {@code installments}: number of installments.
     *
     * @param installments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installments(@Nullable Integer installments) {
      this.installments = installments;
      return this;
    }

    /**
     * Sets {@code routingOrigin}: what decided the provider order of the last confirm.
     *
     * @param routingOrigin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder routingOrigin(@Nullable RoutingOrigin routingOrigin) {
      this.routingOrigin = routingOrigin;
      return this;
    }

    /**
     * Builds the {@link RoutingPlanPayment}.
     *
     * @return a new {@link RoutingPlanPayment}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RoutingPlanPayment build() {
      return new RoutingPlanPayment(
          Models.required(id, "id"),
          accountId,
          customerId,
          Models.required(amount, "amount"),
          Models.required(currency, "currency"),
          Models.required(status, "status"),
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          checkoutSessionId,
          installments,
          routingOrigin);
    }
  }
}
