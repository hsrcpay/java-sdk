package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The result of {@code routingPolicy().simulate(...)}.
 *
 * @param policySource Which policy ran.
 * @param routingOrigin What decided the order.
 * @param steps The execution steps in run order.
 * @param rejected Configs left out, with the reason.
 * @param warnings Warnings of the candidate rules.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Simulation(
    @JsonProperty(value = "policy_source", required = true) PolicySource policySource,
    @JsonProperty(value = "routing_origin", required = true) SimulatedOrigin routingOrigin,
    @JsonProperty("steps") List<ExecutionStep> steps,
    @JsonProperty("rejected") List<RejectedConfig> rejected,
    @JsonProperty("warnings") List<PolicyIssue> warnings) {

  /** Copies collections so the record stays immutable. */
  public Simulation {
    steps = Models.list(steps);
    rejected = Models.list(rejected);
    warnings = Models.list(warnings);
  }

  /**
   * Starts a {@link Simulation}.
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
    builder.policySource = policySource;
    builder.routingOrigin = routingOrigin;
    builder.steps = steps;
    builder.rejected = rejected;
    builder.warnings = warnings;
    return builder;
  }

  /** Builder of {@link Simulation}. */
  public static final class Builder {
    private @Nullable PolicySource policySource;
    private @Nullable SimulatedOrigin routingOrigin;
    private @Nullable List<ExecutionStep> steps;
    private @Nullable List<RejectedConfig> rejected;
    private @Nullable List<PolicyIssue> warnings;

    private Builder() {}

    /**
     * Sets {@code policySource}: which policy ran.
     *
     * @param policySource the value
     * @return this builder
     */
    public Builder policySource(@Nullable PolicySource policySource) {
      this.policySource = policySource;
      return this;
    }

    /**
     * Sets {@code routingOrigin}: what decided the order.
     *
     * @param routingOrigin the value
     * @return this builder
     */
    public Builder routingOrigin(@Nullable SimulatedOrigin routingOrigin) {
      this.routingOrigin = routingOrigin;
      return this;
    }

    /**
     * Sets {@code steps}: the execution steps in run order.
     *
     * @param steps the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder steps(@Nullable List<ExecutionStep> steps) {
      this.steps = steps;
      return this;
    }

    /**
     * Sets {@code rejected}: configs left out, with the reason.
     *
     * @param rejected the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder rejected(@Nullable List<RejectedConfig> rejected) {
      this.rejected = rejected;
      return this;
    }

    /**
     * Sets {@code warnings}: warnings of the candidate rules.
     *
     * @param warnings the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder warnings(@Nullable List<PolicyIssue> warnings) {
      this.warnings = warnings;
      return this;
    }

    /**
     * Builds the {@link Simulation}.
     *
     * @return a new {@link Simulation}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Simulation build() {
      return new Simulation(
          Models.required(policySource, "policySource"),
          Models.required(routingOrigin, "routingOrigin"),
          steps,
          rejected,
          warnings);
    }
  }
}
