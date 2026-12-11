package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The provider routing decision of one confirm.
 *
 * @param id Routing plan id.
 * @param accountId Owning account.
 * @param paymentId The payment the plan was built for.
 * @param requestId Request id of the confirm.
 * @param traceId Trace id of the confirm.
 * @param currentIndex Index of the current step in {@code candidates}.
 * @param routingOrigin What decided the order.
 * @param candidates Execution steps in run order, as stored. Read them typed with {@code
 *     RoutingPlan.steps()}.
 * @param metadata Plan metadata; {@code rejected} lists the configs left out of the plan, with the
 *     reason.
 * @param createdAt When the plan was created, ISO 8601.
 * @param updatedAt When the plan last changed, ISO 8601.
 * @param charges Charges of the plan; present with {@code include_charges}.
 * @param payment The payment of the plan; present with {@code include_payment}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RoutingPlan(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "payment_id", required = true) String paymentId,
    @JsonProperty("request_id") @Nullable String requestId,
    @JsonProperty("trace_id") @Nullable String traceId,
    @JsonProperty(value = "current_index", required = true) int currentIndex,
    @JsonProperty(value = "routing_origin", required = true) RoutingOrigin routingOrigin,
    @JsonProperty("candidates") @Nullable JsonNode candidates,
    @JsonProperty("metadata") @Nullable JsonNode metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("charges") List<Charge> charges,
    @JsonProperty("payment") @Nullable RoutingPlanPayment payment) {

  /** Copies collections so the record stays immutable. */
  public RoutingPlan {
    charges = Models.list(charges);
  }

  /**
   * The {@code candidates} as typed execution steps.
   *
   * @return the steps
   * @throws com.hsrcpay.HsrcpayResponseException when the candidates have another shape
   */
  public List<ExecutionStep> steps() {
    try {
      return Models.readList(candidates, ExecutionStep.class);
    } catch (IllegalArgumentException e) {
      throw new com.hsrcpay.HsrcpayResponseException("candidates: " + e.getMessage(), e);
    }
  }

  /**
   * Starts a {@link RoutingPlan}.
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
    builder.paymentId = paymentId;
    builder.requestId = requestId;
    builder.traceId = traceId;
    builder.currentIndex = currentIndex;
    builder.routingOrigin = routingOrigin;
    builder.candidates = candidates;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.charges = charges;
    builder.payment = payment;
    return builder;
  }

  /** Builder of {@link RoutingPlan}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String paymentId;
    private @Nullable String requestId;
    private @Nullable String traceId;
    private @Nullable Integer currentIndex;
    private @Nullable RoutingOrigin routingOrigin;
    private @Nullable JsonNode candidates;
    private @Nullable JsonNode metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable List<Charge> charges;
    private @Nullable RoutingPlanPayment payment;

    private Builder() {}

    /**
     * Sets {@code id}: routing plan id.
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
     * Sets {@code paymentId}: the payment the plan was built for.
     *
     * @param paymentId the value
     * @return this builder
     */
    public Builder paymentId(@Nullable String paymentId) {
      this.paymentId = paymentId;
      return this;
    }

    /**
     * Sets {@code requestId}: request id of the confirm.
     *
     * @param requestId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder requestId(@Nullable String requestId) {
      this.requestId = requestId;
      return this;
    }

    /**
     * Sets {@code traceId}: trace id of the confirm.
     *
     * @param traceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder traceId(@Nullable String traceId) {
      this.traceId = traceId;
      return this;
    }

    /**
     * Sets {@code currentIndex}: index of the current step in {@code candidates}.
     *
     * @param currentIndex the value
     * @return this builder
     */
    public Builder currentIndex(int currentIndex) {
      this.currentIndex = currentIndex;
      return this;
    }

    /**
     * Sets {@code routingOrigin}: what decided the order.
     *
     * @param routingOrigin the value
     * @return this builder
     */
    public Builder routingOrigin(@Nullable RoutingOrigin routingOrigin) {
      this.routingOrigin = routingOrigin;
      return this;
    }

    /**
     * Sets {@code candidates}: execution steps in run order, as stored. Read them typed with {@code
     * RoutingPlan.steps()}.
     *
     * @param candidates the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder candidates(@Nullable JsonNode candidates) {
      this.candidates = candidates;
      return this;
    }

    /**
     * Sets {@code metadata}: plan metadata; {@code rejected} lists the configs left out of the
     * plan, with the reason.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable JsonNode metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the plan was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the plan last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code charges}: charges of the plan; present with {@code include_charges}.
     *
     * @param charges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder charges(@Nullable List<Charge> charges) {
      this.charges = charges;
      return this;
    }

    /**
     * Sets {@code payment}: the payment of the plan; present with {@code include_payment}.
     *
     * @param payment the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payment(@Nullable RoutingPlanPayment payment) {
      this.payment = payment;
      return this;
    }

    /**
     * Builds the {@link RoutingPlan}.
     *
     * @return a new {@link RoutingPlan}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RoutingPlan build() {
      return new RoutingPlan(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(paymentId, "paymentId"),
          requestId,
          traceId,
          Models.required(currentIndex, "currentIndex"),
          Models.required(routingOrigin, "routingOrigin"),
          candidates,
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          charges,
          payment);
    }
  }
}
