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
 * A payment. Amounts are in minor units.
 *
 * @param id Payment id.
 * @param accountId Owning account.
 * @param customerId Customer of the payment.
 * @param productId Catalog product this payment sells.
 * @param priceId Catalog price this payment sells.
 * @param amount Amount in minor units.
 * @param currency Currency of the amount.
 * @param status Status of the payment.
 * @param metadata Metadata of the payment.
 * @param createdAt When the payment was created, ISO 8601.
 * @param updatedAt When the payment last changed, ISO 8601.
 * @param checkoutSessionId Checkout session that created the payment.
 * @param installments Number of installments.
 * @param preferences What the payment asks for: capture, card authentication, pinned configs.
 * @param nextAction What the customer does next while the payment is {@code REQUIRES_ACTION};
 *     {@code null} otherwise.
 * @param routingOrigin What decided the provider order of the last confirm.
 * @param charges Charges of the payment; present with {@code include_charges}.
 * @param latestAttempt Outcome of the active charge; present with {@code include_charges}.
 * @param customer The linked customer; present with {@code include_customer}.
 * @param routingPlans Routing plans of the payment; present with {@code include_routing_plans}.
 * @param events Timeline events of the payment; present with {@code include_events}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Payment(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty("account_id") @Nullable String accountId,
    @JsonProperty("customer_id") @Nullable String customerId,
    @JsonProperty("product_id") @Nullable String productId,
    @JsonProperty("price_id") @Nullable String priceId,
    @JsonProperty(value = "amount", required = true) long amount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "status", required = true) PaymentStatus status,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("checkout_session_id") @Nullable String checkoutSessionId,
    @JsonProperty("installments") @Nullable Integer installments,
    @JsonProperty("preferences") @Nullable PaymentPreferences preferences,
    @JsonProperty("next_action") @Nullable NextAction nextAction,
    @JsonProperty("routing_origin") @Nullable RoutingOrigin routingOrigin,
    @JsonProperty("charges") List<Charge> charges,
    @JsonProperty("latest_attempt") @Nullable ChargeAttempt latestAttempt,
    @JsonProperty("customer") @Nullable JsonNode customer,
    @JsonProperty("routing_plans") List<RoutingPlan> routingPlans,
    @JsonProperty("events") List<JsonNode> events) {

  /** Copies collections so the record stays immutable. */
  public Payment {
    metadata = Models.map(metadata);
    charges = Models.list(charges);
    routingPlans = Models.list(routingPlans);
    events = Models.list(events);
  }

  /**
   * Starts a {@link Payment}.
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
    builder.productId = productId;
    builder.priceId = priceId;
    builder.amount = amount;
    builder.currency = currency;
    builder.status = status;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.checkoutSessionId = checkoutSessionId;
    builder.installments = installments;
    builder.preferences = preferences;
    builder.nextAction = nextAction;
    builder.routingOrigin = routingOrigin;
    builder.charges = charges;
    builder.latestAttempt = latestAttempt;
    builder.customer = customer;
    builder.routingPlans = routingPlans;
    builder.events = events;
    return builder;
  }

  /** Builder of {@link Payment}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String customerId;
    private @Nullable String productId;
    private @Nullable String priceId;
    private @Nullable Long amount;
    private @Nullable Currency currency;
    private @Nullable PaymentStatus status;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable String checkoutSessionId;
    private @Nullable Integer installments;
    private @Nullable PaymentPreferences preferences;
    private @Nullable NextAction nextAction;
    private @Nullable RoutingOrigin routingOrigin;
    private @Nullable List<Charge> charges;
    private @Nullable ChargeAttempt latestAttempt;
    private @Nullable JsonNode customer;
    private @Nullable List<RoutingPlan> routingPlans;
    private @Nullable List<JsonNode> events;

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
     * Sets {@code productId}: catalog product this payment sells.
     *
     * @param productId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      this.productId = productId;
      return this;
    }

    /**
     * Sets {@code priceId}: catalog price this payment sells.
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      this.priceId = priceId;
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
     * Sets {@code preferences}: what the payment asks for: capture, card authentication, pinned
     * configs.
     *
     * @param preferences the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder preferences(@Nullable PaymentPreferences preferences) {
      this.preferences = preferences;
      return this;
    }

    /**
     * Sets {@code nextAction}: what the customer does next while the payment is {@code
     * REQUIRES_ACTION}; {@code null} otherwise.
     *
     * @param nextAction the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder nextAction(@Nullable NextAction nextAction) {
      this.nextAction = nextAction;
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
     * Sets {@code charges}: charges of the payment; present with {@code include_charges}.
     *
     * @param charges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder charges(@Nullable List<Charge> charges) {
      this.charges = charges;
      return this;
    }

    /**
     * Sets {@code latestAttempt}: outcome of the active charge; present with {@code
     * include_charges}.
     *
     * @param latestAttempt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder latestAttempt(@Nullable ChargeAttempt latestAttempt) {
      this.latestAttempt = latestAttempt;
      return this;
    }

    /**
     * Sets {@code customer}: the linked customer; present with {@code include_customer}.
     *
     * @param customer the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customer(@Nullable JsonNode customer) {
      this.customer = customer;
      return this;
    }

    /**
     * Sets {@code routingPlans}: routing plans of the payment; present with {@code
     * include_routing_plans}.
     *
     * @param routingPlans the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder routingPlans(@Nullable List<RoutingPlan> routingPlans) {
      this.routingPlans = routingPlans;
      return this;
    }

    /**
     * Sets {@code events}: timeline events of the payment; present with {@code include_events}.
     *
     * @param events the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder events(@Nullable List<JsonNode> events) {
      this.events = events;
      return this;
    }

    /**
     * Builds the {@link Payment}.
     *
     * @return a new {@link Payment}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Payment build() {
      return new Payment(
          Models.required(id, "id"),
          accountId,
          customerId,
          productId,
          priceId,
          Models.required(amount, "amount"),
          Models.required(currency, "currency"),
          Models.required(status, "status"),
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          checkoutSessionId,
          installments,
          preferences,
          nextAction,
          routingOrigin,
          charges,
          latestAttempt,
          customer,
          routingPlans,
          events);
    }
  }
}
