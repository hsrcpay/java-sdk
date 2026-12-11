package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A version of a routing policy.
 *
 * @param id Policy id.
 * @param version Policy version.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RoutingPolicyVersion(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "version", required = true) long version) {

  /**
   * Starts a {@link RoutingPolicyVersion}.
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
    builder.version = version;
    return builder;
  }

  /** Builder of {@link RoutingPolicyVersion}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable Long version;

    private Builder() {}

    /**
     * Sets {@code id}: policy id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code version}: policy version.
     *
     * @param version the value
     * @return this builder
     */
    public Builder version(long version) {
      this.version = version;
      return this;
    }

    /**
     * Builds the {@link RoutingPolicyVersion}.
     *
     * @return a new {@link RoutingPolicyVersion}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RoutingPolicyVersion build() {
      return new RoutingPolicyVersion(
          Models.required(id, "id"), Models.required(version, "version"));
    }
  }
}
