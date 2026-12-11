package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One bullet point shown on checkout.
 *
 * @param name Text of the bullet point.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record MarketingFeature(@JsonProperty(value = "name", required = true) String name) {

  /**
   * Starts a {@link MarketingFeature}.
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
    builder.name = name;
    return builder;
  }

  /** Builder of {@link MarketingFeature}. */
  public static final class Builder {
    private @Nullable String name;

    private Builder() {}

    /**
     * Sets {@code name}: text of the bullet point.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Builds the {@link MarketingFeature}.
     *
     * @return a new {@link MarketingFeature}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public MarketingFeature build() {
      return new MarketingFeature(Models.required(name, "name"));
    }
  }
}
