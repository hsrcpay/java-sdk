package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The rules of the active routing policy that use a config.
 *
 * @param configId The config.
 * @param policy The active routing policy. {@code null} when the account has none.
 * @param referenced Whether any rule of the active policy lists the config.
 * @param references The rules that list the config.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ConfigRouting(
    @JsonProperty(value = "config_id", required = true) String configId,
    @JsonProperty("policy") @Nullable RoutingPolicyVersion policy,
    @JsonProperty("referenced") boolean referenced,
    @JsonProperty("references") List<RoutingReference> references) {

  /** Copies collections so the record stays immutable. */
  public ConfigRouting {
    references = Models.list(references);
  }

  /**
   * Starts a {@link ConfigRouting}.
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
    builder.policy = policy;
    builder.referenced = referenced;
    builder.references = references;
    return builder;
  }

  /** Builder of {@link ConfigRouting}. */
  public static final class Builder {
    private @Nullable String configId;
    private @Nullable RoutingPolicyVersion policy;
    private @Nullable Boolean referenced;
    private @Nullable List<RoutingReference> references;

    private Builder() {}

    /**
     * Sets {@code configId}: the config.
     *
     * @param configId the value
     * @return this builder
     */
    public Builder configId(@Nullable String configId) {
      this.configId = configId;
      return this;
    }

    /**
     * Sets {@code policy}: the active routing policy. {@code null} when the account has none.
     *
     * @param policy the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder policy(@Nullable RoutingPolicyVersion policy) {
      this.policy = policy;
      return this;
    }

    /**
     * Sets {@code referenced}: whether any rule of the active policy lists the config.
     *
     * @param referenced the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder referenced(@Nullable Boolean referenced) {
      this.referenced = referenced;
      return this;
    }

    /**
     * Sets {@code references}: the rules that list the config.
     *
     * @param references the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder references(@Nullable List<RoutingReference> references) {
      this.references = references;
      return this;
    }

    /**
     * Builds the {@link ConfigRouting}.
     *
     * @return a new {@link ConfigRouting}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ConfigRouting build() {
      return new ConfigRouting(
          Models.required(configId, "configId"),
          policy,
          referenced == null ? false : referenced,
          references);
    }
  }
}
