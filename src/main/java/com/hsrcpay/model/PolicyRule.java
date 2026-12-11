package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One rule of a saved policy.
 *
 * @param id Rule id.
 * @param priority 1 based position in the list; lower runs first.
 * @param when Conditions; empty matches every payment.
 * @param then The configs and how to order them.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PolicyRule(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "priority", required = true) int priority,
    @JsonProperty("when") @Nullable RuleConditions when,
    @JsonProperty(value = "then", required = true) RuleTarget then) {

  /**
   * Starts a {@link PolicyRule}.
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
    builder.priority = priority;
    builder.when = when;
    builder.then = then;
    return builder;
  }

  /** Builder of {@link PolicyRule}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable Integer priority;
    private @Nullable RuleConditions when;
    private @Nullable RuleTarget then;

    private Builder() {}

    /**
     * Sets {@code id}: rule id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code priority}: 1 based position in the list; lower runs first.
     *
     * @param priority the value
     * @return this builder
     */
    public Builder priority(int priority) {
      this.priority = priority;
      return this;
    }

    /**
     * Sets {@code when}: conditions; empty matches every payment.
     *
     * @param when the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder when(@Nullable RuleConditions when) {
      this.when = when;
      return this;
    }

    /**
     * Sets {@code then}: the configs and how to order them.
     *
     * @param then the value
     * @return this builder
     */
    public Builder then(@Nullable RuleTarget then) {
      this.then = then;
      return this;
    }

    /**
     * Builds the {@link PolicyRule}.
     *
     * @return a new {@link PolicyRule}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PolicyRule build() {
      return new PolicyRule(
          Models.required(id, "id"),
          Models.required(priority, "priority"),
          when,
          Models.required(then, "then"));
    }
  }
}
