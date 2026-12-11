package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A routing rule that lists a config.
 *
 * @param policyId Policy id.
 * @param policyVersion Policy version.
 * @param ruleId Rule id.
 * @param priority Priority of the rule in the policy.
 * @param position 1-based position of the config in the rule's config list.
 * @param strategy How the rule picks among its configs: {@code ordered}, {@code cheapest} or {@code
 *     weighted}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RoutingReference(
    @JsonProperty(value = "policy_id", required = true) String policyId,
    @JsonProperty(value = "policy_version", required = true) long policyVersion,
    @JsonProperty(value = "rule_id", required = true) String ruleId,
    @JsonProperty(value = "priority", required = true) long priority,
    @JsonProperty(value = "position", required = true) long position,
    @JsonProperty(value = "strategy", required = true) String strategy) {

  /**
   * Starts a {@link RoutingReference}.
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
    builder.policyId = policyId;
    builder.policyVersion = policyVersion;
    builder.ruleId = ruleId;
    builder.priority = priority;
    builder.position = position;
    builder.strategy = strategy;
    return builder;
  }

  /** Builder of {@link RoutingReference}. */
  public static final class Builder {
    private @Nullable String policyId;
    private @Nullable Long policyVersion;
    private @Nullable String ruleId;
    private @Nullable Long priority;
    private @Nullable Long position;
    private @Nullable String strategy;

    private Builder() {}

    /**
     * Sets {@code policyId}: policy id.
     *
     * @param policyId the value
     * @return this builder
     */
    public Builder policyId(@Nullable String policyId) {
      this.policyId = policyId;
      return this;
    }

    /**
     * Sets {@code policyVersion}: policy version.
     *
     * @param policyVersion the value
     * @return this builder
     */
    public Builder policyVersion(long policyVersion) {
      this.policyVersion = policyVersion;
      return this;
    }

    /**
     * Sets {@code ruleId}: rule id.
     *
     * @param ruleId the value
     * @return this builder
     */
    public Builder ruleId(@Nullable String ruleId) {
      this.ruleId = ruleId;
      return this;
    }

    /**
     * Sets {@code priority}: priority of the rule in the policy.
     *
     * @param priority the value
     * @return this builder
     */
    public Builder priority(long priority) {
      this.priority = priority;
      return this;
    }

    /**
     * Sets {@code position}: 1-based position of the config in the rule's config list.
     *
     * @param position the value
     * @return this builder
     */
    public Builder position(long position) {
      this.position = position;
      return this;
    }

    /**
     * Sets {@code strategy}: how the rule picks among its configs: {@code ordered}, {@code
     * cheapest} or {@code weighted}.
     *
     * @param strategy the value
     * @return this builder
     */
    public Builder strategy(@Nullable String strategy) {
      this.strategy = strategy;
      return this;
    }

    /**
     * Builds the {@link RoutingReference}.
     *
     * @return a new {@link RoutingReference}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RoutingReference build() {
      return new RoutingReference(
          Models.required(policyId, "policyId"),
          Models.required(policyVersion, "policyVersion"),
          Models.required(ruleId, "ruleId"),
          Models.required(priority, "priority"),
          Models.required(position, "position"),
          Models.required(strategy, "strategy"));
    }
  }
}
