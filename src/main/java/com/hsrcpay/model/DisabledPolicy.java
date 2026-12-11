package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The result of {@code routingPolicy().disable(...)}.
 *
 * @param disabled Whether a policy was archived.
 * @param policyId The archived version.
 * @param version Number of the archived version.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DisabledPolicy(
    @JsonProperty(value = "disabled", required = true) boolean disabled,
    @JsonProperty("policy_id") @Nullable String policyId,
    @JsonProperty("version") @Nullable Integer version) {

  /**
   * Starts a {@link DisabledPolicy}.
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
    builder.disabled = disabled;
    builder.policyId = policyId;
    builder.version = version;
    return builder;
  }

  /** Builder of {@link DisabledPolicy}. */
  public static final class Builder {
    private @Nullable Boolean disabled;
    private @Nullable String policyId;
    private @Nullable Integer version;

    private Builder() {}

    /**
     * Sets {@code disabled}: whether a policy was archived.
     *
     * @param disabled the value
     * @return this builder
     */
    public Builder disabled(boolean disabled) {
      this.disabled = disabled;
      return this;
    }

    /**
     * Sets {@code policyId}: the archived version.
     *
     * @param policyId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder policyId(@Nullable String policyId) {
      this.policyId = policyId;
      return this;
    }

    /**
     * Sets {@code version}: number of the archived version.
     *
     * @param version the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder version(@Nullable Integer version) {
      this.version = version;
      return this;
    }

    /**
     * Builds the {@link DisabledPolicy}.
     *
     * @return a new {@link DisabledPolicy}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public DisabledPolicy build() {
      return new DisabledPolicy(Models.required(disabled, "disabled"), policyId, version);
    }
  }
}
