package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The effective value of one feature for a customer.
 *
 * @param feature The feature, as the features API returns it.
 * @param effective The effective entitlement value.
 * @param sources The sources the value was resolved from.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ActiveEntitlement(
    @JsonProperty(value = "feature", required = true) Feature feature,
    @JsonProperty(value = "effective", required = true) EntitlementValue effective,
    @JsonProperty("sources") List<EntitlementSource> sources) {

  /** Copies collections so the record stays immutable. */
  public ActiveEntitlement {
    sources = Models.list(sources);
  }

  /**
   * Starts a {@link ActiveEntitlement}.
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
    builder.feature = feature;
    builder.effective = effective;
    builder.sources = sources;
    return builder;
  }

  /** Builder of {@link ActiveEntitlement}. */
  public static final class Builder {
    private @Nullable Feature feature;
    private @Nullable EntitlementValue effective;
    private @Nullable List<EntitlementSource> sources;

    private Builder() {}

    /**
     * Sets {@code feature}: the feature, as the features API returns it.
     *
     * @param feature the value
     * @return this builder
     */
    public Builder feature(@Nullable Feature feature) {
      this.feature = feature;
      return this;
    }

    /**
     * Sets {@code effective}: the effective entitlement value.
     *
     * @param effective the value
     * @return this builder
     */
    public Builder effective(@Nullable EntitlementValue effective) {
      this.effective = effective;
      return this;
    }

    /**
     * Sets {@code sources}: the sources the value was resolved from.
     *
     * @param sources the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder sources(@Nullable List<EntitlementSource> sources) {
      this.sources = sources;
      return this;
    }

    /**
     * Builds the {@link ActiveEntitlement}.
     *
     * @return a new {@link ActiveEntitlement}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ActiveEntitlement build() {
      return new ActiveEntitlement(
          Models.required(feature, "feature"), Models.required(effective, "effective"), sources);
    }
  }
}
