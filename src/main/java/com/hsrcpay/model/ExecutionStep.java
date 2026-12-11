package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * One execution step of a routing plan: a provider config and how it runs.
 *
 * @param configId Provider config of the step.
 * @param providerIdentifier Provider, for example {@code stripe}.
 * @param family Provider family.
 * @param methodKey Method key with the processing network, for example {@code card:visa}.
 * @param operation Provider operation.
 * @param captureMode How the charge is captured.
 * @param customerAction What the customer has to do.
 * @param cardFlow Cards: the flow of the step.
 * @param installments Installments of the step.
 * @param estimatedCostMinor Estimated cost in minor units, as a decimal string.
 * @param definitionHash Hash of the provider definition the step was planned with.
 * @param preconditions The step runs only when one of these holds for the previous attempt (3D
 *     Secure fallbacks).
 * @param crypto Crypto steps: finality and tolerances the charge is judged by.
 * @param timeout Provider call budget in milliseconds.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ExecutionStep(
    @JsonProperty(value = "configId", required = true) String configId,
    @JsonProperty(value = "providerIdentifier", required = true) String providerIdentifier,
    @JsonProperty("family") @Nullable String family,
    @JsonProperty(value = "methodKey", required = true) String methodKey,
    @JsonProperty("operation") @Nullable ChargeOperation operation,
    @JsonProperty("captureMode") @Nullable CaptureMode captureMode,
    @JsonProperty("customerAction") @Nullable CustomerAction customerAction,
    @JsonProperty("cardFlow") @Nullable String cardFlow,
    @JsonProperty("installments") @Nullable Integer installments,
    @JsonProperty("estimatedCostMinor") @Nullable String estimatedCostMinor,
    @JsonProperty("definitionHash") @Nullable String definitionHash,
    @JsonProperty("preconditions") List<StepPrecondition> preconditions,
    @JsonProperty("crypto") @Nullable JsonNode crypto,
    @JsonProperty("timeout") @Nullable Long timeout) {

  /** Copies collections so the record stays immutable. */
  public ExecutionStep {
    preconditions = Models.list(preconditions);
  }

  /**
   * Starts a {@link ExecutionStep}.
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
    builder.configId = configId;
    builder.providerIdentifier = providerIdentifier;
    builder.family = family;
    builder.methodKey = methodKey;
    builder.operation = operation;
    builder.captureMode = captureMode;
    builder.customerAction = customerAction;
    builder.cardFlow = cardFlow;
    builder.installments = installments;
    builder.estimatedCostMinor = estimatedCostMinor;
    builder.definitionHash = definitionHash;
    builder.preconditions = preconditions;
    builder.crypto = crypto;
    builder.timeout = timeout;
    return builder;
  }

  /** Builder of {@link ExecutionStep}. */
  public static final class Builder {
    private @Nullable String configId;
    private @Nullable String providerIdentifier;
    private @Nullable String family;
    private @Nullable String methodKey;
    private @Nullable ChargeOperation operation;
    private @Nullable CaptureMode captureMode;
    private @Nullable CustomerAction customerAction;
    private @Nullable String cardFlow;
    private @Nullable Integer installments;
    private @Nullable String estimatedCostMinor;
    private @Nullable String definitionHash;
    private @Nullable List<StepPrecondition> preconditions;
    private @Nullable JsonNode crypto;
    private @Nullable Long timeout;

    private Builder() {}

    /**
     * Sets {@code configId}: provider config of the step.
     *
     * @param configId the value
     * @return this builder
     */
    public Builder configId(@Nullable String configId) {
      this.configId = configId;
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
     * Sets {@code family}: provider family.
     *
     * @param family the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder family(@Nullable String family) {
      this.family = family;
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
     * Sets {@code operation}: provider operation.
     *
     * @param operation the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder operation(@Nullable ChargeOperation operation) {
      this.operation = operation;
      return this;
    }

    /**
     * Sets {@code captureMode}: how the charge is captured.
     *
     * @param captureMode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder captureMode(@Nullable CaptureMode captureMode) {
      this.captureMode = captureMode;
      return this;
    }

    /**
     * Sets {@code customerAction}: what the customer has to do.
     *
     * @param customerAction the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerAction(@Nullable CustomerAction customerAction) {
      this.customerAction = customerAction;
      return this;
    }

    /**
     * Sets {@code cardFlow}: cards: the flow of the step.
     *
     * @param cardFlow the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cardFlow(@Nullable String cardFlow) {
      this.cardFlow = cardFlow;
      return this;
    }

    /**
     * Sets {@code installments}: installments of the step.
     *
     * @param installments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installments(@Nullable Integer installments) {
      this.installments = installments;
      return this;
    }

    /**
     * Sets {@code estimatedCostMinor}: estimated cost in minor units, as a decimal string.
     *
     * @param estimatedCostMinor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder estimatedCostMinor(@Nullable String estimatedCostMinor) {
      this.estimatedCostMinor = estimatedCostMinor;
      return this;
    }

    /**
     * Sets {@code definitionHash}: hash of the provider definition the step was planned with.
     *
     * @param definitionHash the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder definitionHash(@Nullable String definitionHash) {
      this.definitionHash = definitionHash;
      return this;
    }

    /**
     * Sets {@code preconditions}: the step runs only when one of these holds for the previous
     * attempt (3D Secure fallbacks).
     *
     * @param preconditions the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder preconditions(@Nullable List<StepPrecondition> preconditions) {
      this.preconditions = preconditions;
      return this;
    }

    /**
     * Sets {@code crypto}: crypto steps: finality and tolerances the charge is judged by.
     *
     * @param crypto the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder crypto(@Nullable JsonNode crypto) {
      this.crypto = crypto;
      return this;
    }

    /**
     * Sets {@code timeout}: provider call budget in milliseconds.
     *
     * @param timeout the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder timeout(@Nullable Long timeout) {
      this.timeout = timeout;
      return this;
    }

    /**
     * Builds the {@link ExecutionStep}.
     *
     * @return a new {@link ExecutionStep}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ExecutionStep build() {
      return new ExecutionStep(
          Models.required(configId, "configId"),
          Models.required(providerIdentifier, "providerIdentifier"),
          family,
          Models.required(methodKey, "methodKey"),
          operation,
          captureMode,
          customerAction,
          cardFlow,
          installments,
          estimatedCostMinor,
          definitionHash,
          preconditions,
          crypto,
          timeout);
    }
  }
}
