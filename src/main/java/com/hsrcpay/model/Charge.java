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
 * One provider attempt of a payment.
 *
 * @param id Charge id.
 * @param paymentId The payment this charge belongs to.
 * @param paymentMethodId The payment method that was charged.
 * @param customerId Customer of the payment.
 * @param accountId Owning account.
 * @param productId Catalog product sold by the parent payment.
 * @param priceId Catalog price sold by the parent payment.
 * @param status Status of the charge.
 * @param amount Amount in minor units.
 * @param authorizedAmount Authorized amount in minor units.
 * @param capturedAmount Captured amount in minor units.
 * @param refundedAmount Refunded amount in minor units.
 * @param currency Currency of the amounts.
 * @param installments Number of installments.
 * @param security Security details reported by the provider.
 * @param transaction Transaction details reported by the provider.
 * @param exchanges Provider exchanges of the charge.
 * @param details Further provider details.
 * @param performance Timing of the provider call.
 * @param metadata Metadata of the charge.
 * @param routingPlanId The routing plan the charge ran in.
 * @param routingOrigin What decided the provider order.
 * @param attemptNo Monotonic attempt number within the payment.
 * @param previousChargeId The charge this attempt followed.
 * @param attemptReason Why this attempt was made.
 * @param declineClass Class of the decline; {@code null} when the attempt did not fail.
 * @param providerIdentifier Provider that ran the attempt, for example {@code stripe}.
 * @param paymentProviderConfigId Provider config that ran the attempt.
 * @param methodKey Method key with the processing network, for example {@code card:visa}.
 * @param operation Provider operation of the attempt.
 * @param captureMode How the charge is captured.
 * @param customerAction What the customer did on this attempt.
 * @param definitionHash Hash of the provider definition the attempt was planned with.
 * @param execution Snapshot of the execution step the attempt ran (never credentials).
 * @param quote Crypto charges: the provider quote and the amount received on chain.
 * @param createdAt When the charge was created, ISO 8601.
 * @param updatedAt When the charge last changed, ISO 8601.
 * @param completedAt When the attempt reached an outcome, ISO 8601.
 * @param supersededAt When a newer attempt replaced this one, ISO 8601.
 * @param attempt Outcome summary of this attempt.
 * @param attemptDetails Provider records of the attempt; present with {@code
 *     include_attempt_details}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Charge(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty("payment_id") @Nullable String paymentId,
    @JsonProperty("payment_method_id") @Nullable String paymentMethodId,
    @JsonProperty("customer_id") @Nullable String customerId,
    @JsonProperty("account_id") @Nullable String accountId,
    @JsonProperty("product_id") @Nullable String productId,
    @JsonProperty("price_id") @Nullable String priceId,
    @JsonProperty(value = "status", required = true) ChargeStatus status,
    @JsonProperty(value = "amount", required = true) long amount,
    @JsonProperty(value = "authorized_amount", required = true) long authorizedAmount,
    @JsonProperty(value = "captured_amount", required = true) long capturedAmount,
    @JsonProperty(value = "refunded_amount", required = true) long refundedAmount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "installments", required = true) int installments,
    @JsonProperty("security") @Nullable JsonNode security,
    @JsonProperty("transaction") @Nullable JsonNode transaction,
    @JsonProperty("exchanges") List<JsonNode> exchanges,
    @JsonProperty("details") @Nullable JsonNode details,
    @JsonProperty("performance") @Nullable ChargePerformance performance,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty("routing_plan_id") @Nullable String routingPlanId,
    @JsonProperty("routing_origin") @Nullable RoutingOrigin routingOrigin,
    @JsonProperty("attempt_no") @Nullable Integer attemptNo,
    @JsonProperty("previous_charge_id") @Nullable String previousChargeId,
    @JsonProperty("attempt_reason") @Nullable ChargeAttemptReason attemptReason,
    @JsonProperty("decline_class") @Nullable DeclineClass declineClass,
    @JsonProperty(value = "provider_identifier", required = true) String providerIdentifier,
    @JsonProperty(value = "payment_provider_config_id", required = true)
        String paymentProviderConfigId,
    @JsonProperty(value = "method_key", required = true) String methodKey,
    @JsonProperty(value = "operation", required = true) ChargeOperation operation,
    @JsonProperty(value = "capture_mode", required = true) CaptureMode captureMode,
    @JsonProperty(value = "customer_action", required = true) CustomerAction customerAction,
    @JsonProperty(value = "definition_hash", required = true) String definitionHash,
    @JsonProperty("execution") @Nullable JsonNode execution,
    @JsonProperty("quote") @Nullable CryptoQuote quote,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("completed_at") @Nullable String completedAt,
    @JsonProperty("superseded_at") @Nullable String supersededAt,
    @JsonProperty("attempt") @Nullable ChargeAttempt attempt,
    @JsonProperty("attempt_details") @Nullable ChargeAttemptDetails attemptDetails) {

  /** Copies collections so the record stays immutable. */
  public Charge {
    exchanges = Models.list(exchanges);
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link Charge}.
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
    builder.paymentId = paymentId;
    builder.paymentMethodId = paymentMethodId;
    builder.customerId = customerId;
    builder.accountId = accountId;
    builder.productId = productId;
    builder.priceId = priceId;
    builder.status = status;
    builder.amount = amount;
    builder.authorizedAmount = authorizedAmount;
    builder.capturedAmount = capturedAmount;
    builder.refundedAmount = refundedAmount;
    builder.currency = currency;
    builder.installments = installments;
    builder.security = security;
    builder.transaction = transaction;
    builder.exchanges = exchanges;
    builder.details = details;
    builder.performance = performance;
    builder.metadata = metadata;
    builder.routingPlanId = routingPlanId;
    builder.routingOrigin = routingOrigin;
    builder.attemptNo = attemptNo;
    builder.previousChargeId = previousChargeId;
    builder.attemptReason = attemptReason;
    builder.declineClass = declineClass;
    builder.providerIdentifier = providerIdentifier;
    builder.paymentProviderConfigId = paymentProviderConfigId;
    builder.methodKey = methodKey;
    builder.operation = operation;
    builder.captureMode = captureMode;
    builder.customerAction = customerAction;
    builder.definitionHash = definitionHash;
    builder.execution = execution;
    builder.quote = quote;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.completedAt = completedAt;
    builder.supersededAt = supersededAt;
    builder.attempt = attempt;
    builder.attemptDetails = attemptDetails;
    return builder;
  }

  /** Builder of {@link Charge}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String paymentId;
    private @Nullable String paymentMethodId;
    private @Nullable String customerId;
    private @Nullable String accountId;
    private @Nullable String productId;
    private @Nullable String priceId;
    private @Nullable ChargeStatus status;
    private @Nullable Long amount;
    private @Nullable Long authorizedAmount;
    private @Nullable Long capturedAmount;
    private @Nullable Long refundedAmount;
    private @Nullable Currency currency;
    private @Nullable Integer installments;
    private @Nullable JsonNode security;
    private @Nullable JsonNode transaction;
    private @Nullable List<JsonNode> exchanges;
    private @Nullable JsonNode details;
    private @Nullable ChargePerformance performance;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String routingPlanId;
    private @Nullable RoutingOrigin routingOrigin;
    private @Nullable Integer attemptNo;
    private @Nullable String previousChargeId;
    private @Nullable ChargeAttemptReason attemptReason;
    private @Nullable DeclineClass declineClass;
    private @Nullable String providerIdentifier;
    private @Nullable String paymentProviderConfigId;
    private @Nullable String methodKey;
    private @Nullable ChargeOperation operation;
    private @Nullable CaptureMode captureMode;
    private @Nullable CustomerAction customerAction;
    private @Nullable String definitionHash;
    private @Nullable JsonNode execution;
    private @Nullable CryptoQuote quote;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable String completedAt;
    private @Nullable String supersededAt;
    private @Nullable ChargeAttempt attempt;
    private @Nullable ChargeAttemptDetails attemptDetails;

    private Builder() {}

    /**
     * Sets {@code id}: charge id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code paymentId}: the payment this charge belongs to.
     *
     * @param paymentId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentId(@Nullable String paymentId) {
      this.paymentId = paymentId;
      return this;
    }

    /**
     * Sets {@code paymentMethodId}: the payment method that was charged.
     *
     * @param paymentMethodId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentMethodId(@Nullable String paymentMethodId) {
      this.paymentMethodId = paymentMethodId;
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
     * Sets {@code productId}: catalog product sold by the parent payment.
     *
     * @param productId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      this.productId = productId;
      return this;
    }

    /**
     * Sets {@code priceId}: catalog price sold by the parent payment.
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      this.priceId = priceId;
      return this;
    }

    /**
     * Sets {@code status}: status of the charge.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable ChargeStatus status) {
      this.status = status;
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
     * Sets {@code authorizedAmount}: authorized amount in minor units.
     *
     * @param authorizedAmount the value
     * @return this builder
     */
    public Builder authorizedAmount(long authorizedAmount) {
      this.authorizedAmount = authorizedAmount;
      return this;
    }

    /**
     * Sets {@code capturedAmount}: captured amount in minor units.
     *
     * @param capturedAmount the value
     * @return this builder
     */
    public Builder capturedAmount(long capturedAmount) {
      this.capturedAmount = capturedAmount;
      return this;
    }

    /**
     * Sets {@code refundedAmount}: refunded amount in minor units.
     *
     * @param refundedAmount the value
     * @return this builder
     */
    public Builder refundedAmount(long refundedAmount) {
      this.refundedAmount = refundedAmount;
      return this;
    }

    /**
     * Sets {@code currency}: currency of the amounts.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code installments}: number of installments.
     *
     * @param installments the value
     * @return this builder
     */
    public Builder installments(int installments) {
      this.installments = installments;
      return this;
    }

    /**
     * Sets {@code security}: security details reported by the provider.
     *
     * @param security the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder security(@Nullable JsonNode security) {
      this.security = security;
      return this;
    }

    /**
     * Sets {@code transaction}: transaction details reported by the provider.
     *
     * @param transaction the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder transaction(@Nullable JsonNode transaction) {
      this.transaction = transaction;
      return this;
    }

    /**
     * Sets {@code exchanges}: provider exchanges of the charge.
     *
     * @param exchanges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder exchanges(@Nullable List<JsonNode> exchanges) {
      this.exchanges = exchanges;
      return this;
    }

    /**
     * Sets {@code details}: further provider details.
     *
     * @param details the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder details(@Nullable JsonNode details) {
      this.details = details;
      return this;
    }

    /**
     * Sets {@code performance}: timing of the provider call.
     *
     * @param performance the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder performance(@Nullable ChargePerformance performance) {
      this.performance = performance;
      return this;
    }

    /**
     * Sets {@code metadata}: metadata of the charge.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code routingPlanId}: the routing plan the charge ran in.
     *
     * @param routingPlanId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder routingPlanId(@Nullable String routingPlanId) {
      this.routingPlanId = routingPlanId;
      return this;
    }

    /**
     * Sets {@code routingOrigin}: what decided the provider order.
     *
     * @param routingOrigin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder routingOrigin(@Nullable RoutingOrigin routingOrigin) {
      this.routingOrigin = routingOrigin;
      return this;
    }

    /**
     * Sets {@code attemptNo}: monotonic attempt number within the payment.
     *
     * @param attemptNo the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder attemptNo(@Nullable Integer attemptNo) {
      this.attemptNo = attemptNo;
      return this;
    }

    /**
     * Sets {@code previousChargeId}: the charge this attempt followed.
     *
     * @param previousChargeId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder previousChargeId(@Nullable String previousChargeId) {
      this.previousChargeId = previousChargeId;
      return this;
    }

    /**
     * Sets {@code attemptReason}: why this attempt was made.
     *
     * @param attemptReason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder attemptReason(@Nullable ChargeAttemptReason attemptReason) {
      this.attemptReason = attemptReason;
      return this;
    }

    /**
     * Sets {@code declineClass}: class of the decline; {@code null} when the attempt did not fail.
     *
     * @param declineClass the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder declineClass(@Nullable DeclineClass declineClass) {
      this.declineClass = declineClass;
      return this;
    }

    /**
     * Sets {@code providerIdentifier}: provider that ran the attempt, for example {@code stripe}.
     *
     * @param providerIdentifier the value
     * @return this builder
     */
    public Builder providerIdentifier(@Nullable String providerIdentifier) {
      this.providerIdentifier = providerIdentifier;
      return this;
    }

    /**
     * Sets {@code paymentProviderConfigId}: provider config that ran the attempt.
     *
     * @param paymentProviderConfigId the value
     * @return this builder
     */
    public Builder paymentProviderConfigId(@Nullable String paymentProviderConfigId) {
      this.paymentProviderConfigId = paymentProviderConfigId;
      return this;
    }

    /**
     * Sets {@code methodKey}: method key with the processing network, for example {@code
     * card:visa}.
     *
     * @param methodKey the value
     * @return this builder
     */
    public Builder methodKey(@Nullable String methodKey) {
      this.methodKey = methodKey;
      return this;
    }

    /**
     * Sets {@code operation}: provider operation of the attempt.
     *
     * @param operation the value
     * @return this builder
     */
    public Builder operation(@Nullable ChargeOperation operation) {
      this.operation = operation;
      return this;
    }

    /**
     * Sets {@code captureMode}: how the charge is captured.
     *
     * @param captureMode the value
     * @return this builder
     */
    public Builder captureMode(@Nullable CaptureMode captureMode) {
      this.captureMode = captureMode;
      return this;
    }

    /**
     * Sets {@code customerAction}: what the customer did on this attempt.
     *
     * @param customerAction the value
     * @return this builder
     */
    public Builder customerAction(@Nullable CustomerAction customerAction) {
      this.customerAction = customerAction;
      return this;
    }

    /**
     * Sets {@code definitionHash}: hash of the provider definition the attempt was planned with.
     *
     * @param definitionHash the value
     * @return this builder
     */
    public Builder definitionHash(@Nullable String definitionHash) {
      this.definitionHash = definitionHash;
      return this;
    }

    /**
     * Sets {@code execution}: snapshot of the execution step the attempt ran (never credentials).
     *
     * @param execution the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder execution(@Nullable JsonNode execution) {
      this.execution = execution;
      return this;
    }

    /**
     * Sets {@code quote}: crypto charges: the provider quote and the amount received on chain.
     *
     * @param quote the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder quote(@Nullable CryptoQuote quote) {
      this.quote = quote;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the charge was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the charge last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code completedAt}: when the attempt reached an outcome, ISO 8601.
     *
     * @param completedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder completedAt(@Nullable String completedAt) {
      this.completedAt = completedAt;
      return this;
    }

    /**
     * Sets {@code supersededAt}: when a newer attempt replaced this one, ISO 8601.
     *
     * @param supersededAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder supersededAt(@Nullable String supersededAt) {
      this.supersededAt = supersededAt;
      return this;
    }

    /**
     * Sets {@code attempt}: outcome summary of this attempt.
     *
     * @param attempt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder attempt(@Nullable ChargeAttempt attempt) {
      this.attempt = attempt;
      return this;
    }

    /**
     * Sets {@code attemptDetails}: provider records of the attempt; present with {@code
     * include_attempt_details}.
     *
     * @param attemptDetails the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder attemptDetails(@Nullable ChargeAttemptDetails attemptDetails) {
      this.attemptDetails = attemptDetails;
      return this;
    }

    /**
     * Builds the {@link Charge}.
     *
     * @return a new {@link Charge}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Charge build() {
      return new Charge(
          Models.required(id, "id"),
          paymentId,
          paymentMethodId,
          customerId,
          accountId,
          productId,
          priceId,
          Models.required(status, "status"),
          Models.required(amount, "amount"),
          Models.required(authorizedAmount, "authorizedAmount"),
          Models.required(capturedAmount, "capturedAmount"),
          Models.required(refundedAmount, "refundedAmount"),
          Models.required(currency, "currency"),
          Models.required(installments, "installments"),
          security,
          transaction,
          exchanges,
          details,
          performance,
          metadata,
          routingPlanId,
          routingOrigin,
          attemptNo,
          previousChargeId,
          attemptReason,
          declineClass,
          Models.required(providerIdentifier, "providerIdentifier"),
          Models.required(paymentProviderConfigId, "paymentProviderConfigId"),
          Models.required(methodKey, "methodKey"),
          Models.required(operation, "operation"),
          Models.required(captureMode, "captureMode"),
          Models.required(customerAction, "customerAction"),
          Models.required(definitionHash, "definitionHash"),
          execution,
          quote,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          completedAt,
          supersededAt,
          attempt,
          attemptDetails);
    }
  }
}
