package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A config left out of a plan.
 *
 * @param configId Provider config id.
 * @param reason Why it was left out.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RejectedConfig(
    @JsonProperty(value = "configId", required = true) String configId,
    @JsonProperty(value = "reason", required = true) RejectReason reason) {

  /**
   * Starts a {@link RejectedConfig}.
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
    builder.reason = reason;
    return builder;
  }

  /** Builder of {@link RejectedConfig}. */
  public static final class Builder {
    private @Nullable String configId;
    private @Nullable RejectReason reason;

    private Builder() {}

    /**
     * Sets {@code configId}: provider config id.
     *
     * @param configId the value
     * @return this builder
     */
    public Builder configId(@Nullable String configId) {
      this.configId = configId;
      return this;
    }

    /**
     * Sets {@code reason}: why it was left out.
     *
     * @param reason the value
     * @return this builder
     */
    public Builder reason(@Nullable RejectReason reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Builds the {@link RejectedConfig}.
     *
     * @return a new {@link RejectedConfig}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RejectedConfig build() {
      return new RejectedConfig(
          Models.required(configId, "configId"), Models.required(reason, "reason"));
    }
  }
}
