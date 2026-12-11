package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * What a rule does: the configs and how to order them.
 *
 * @param configIds Provider config ids.
 * @param strategy How to order them.
 * @param weights {@code weighted} only: weight per config id. A missing weight is 1; weight 0
 *     places the config after the weighted ones.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RuleTarget(
    @JsonProperty(value = "configIds", required = true) List<String> configIds,
    @JsonProperty(value = "strategy", required = true) RoutingStrategy strategy,
    @JsonProperty("weights") @Nullable Map<String, Double> weights) {

  /** Copies collections so the record stays immutable. */
  public RuleTarget {
    configIds = Models.list(configIds);
    weights = weights == null ? null : Models.map(weights);
  }

  /**
   * Starts a {@link RuleTarget}.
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
    builder.configIds = configIds;
    builder.strategy = strategy;
    builder.weights = weights;
    return builder;
  }

  /** Builder of {@link RuleTarget}. */
  public static final class Builder {
    private @Nullable List<String> configIds;
    private @Nullable RoutingStrategy strategy;
    private @Nullable Map<String, Double> weights;

    private Builder() {}

    /**
     * Sets {@code configIds}: provider config ids.
     *
     * @param configIds the value
     * @return this builder
     */
    public Builder configIds(@Nullable List<String> configIds) {
      this.configIds = configIds;
      return this;
    }

    /**
     * Sets {@code strategy}: how to order them.
     *
     * @param strategy the value
     * @return this builder
     */
    public Builder strategy(@Nullable RoutingStrategy strategy) {
      this.strategy = strategy;
      return this;
    }

    /**
     * Sets {@code weights}: {@code weighted} only: weight per config id. A missing weight is 1;
     * weight 0 places the config after the weighted ones.
     *
     * @param weights the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder weights(@Nullable Map<String, Double> weights) {
      this.weights = weights;
      return this;
    }

    /**
     * Builds the {@link RuleTarget}.
     *
     * @return a new {@link RuleTarget}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RuleTarget build() {
      return new RuleTarget(
          Models.required(configIds, "configIds"), Models.required(strategy, "strategy"), weights);
    }
  }
}
