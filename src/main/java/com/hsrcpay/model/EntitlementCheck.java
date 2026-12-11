package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The answer of an entitlement check.
 *
 * @param allowed Whether the customer may use the feature now.
 * @param code Why the check was denied. Absent when allowed.
 * @param effective The effective entitlement value.
 * @param usage The usage the check was decided on.
 * @param warning A warning on a passing check.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record EntitlementCheck(
    @JsonProperty(value = "allowed", required = true) boolean allowed,
    @JsonProperty("code") @Nullable EntitlementCheckCode code,
    @JsonProperty("effective") @Nullable EntitlementValue effective,
    @JsonProperty("usage") @Nullable EntitlementUsage usage,
    @JsonProperty("warning") @Nullable EntitlementWarning warning) {

  /**
   * Starts a {@link EntitlementCheck}.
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
    builder.allowed = allowed;
    builder.code = code;
    builder.effective = effective;
    builder.usage = usage;
    builder.warning = warning;
    return builder;
  }

  /** Builder of {@link EntitlementCheck}. */
  public static final class Builder {
    private @Nullable Boolean allowed;
    private @Nullable EntitlementCheckCode code;
    private @Nullable EntitlementValue effective;
    private @Nullable EntitlementUsage usage;
    private @Nullable EntitlementWarning warning;

    private Builder() {}

    /**
     * Sets {@code allowed}: whether the customer may use the feature now.
     *
     * @param allowed the value
     * @return this builder
     */
    public Builder allowed(boolean allowed) {
      this.allowed = allowed;
      return this;
    }

    /**
     * Sets {@code code}: why the check was denied. Absent when allowed.
     *
     * @param code the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder code(@Nullable EntitlementCheckCode code) {
      this.code = code;
      return this;
    }

    /**
     * Sets {@code effective}: the effective entitlement value.
     *
     * @param effective the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder effective(@Nullable EntitlementValue effective) {
      this.effective = effective;
      return this;
    }

    /**
     * Sets {@code usage}: the usage the check was decided on.
     *
     * @param usage the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder usage(@Nullable EntitlementUsage usage) {
      this.usage = usage;
      return this;
    }

    /**
     * Sets {@code warning}: a warning on a passing check.
     *
     * @param warning the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder warning(@Nullable EntitlementWarning warning) {
      this.warning = warning;
      return this;
    }

    /**
     * Builds the {@link EntitlementCheck}.
     *
     * @return a new {@link EntitlementCheck}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public EntitlementCheck build() {
      return new EntitlementCheck(
          Models.required(allowed, "allowed"), code, effective, usage, warning);
    }
  }
}
