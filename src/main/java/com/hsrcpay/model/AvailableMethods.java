package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The payment methods a payment can be paid with.
 *
 * @param methods Each method once, however many provider configs can take it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AvailableMethods(
    @JsonProperty(value = "methods", required = true) List<AvailableMethod> methods) {

  /** Copies collections so the record stays immutable. */
  public AvailableMethods {
    methods = Models.list(methods);
  }

  /**
   * Starts a {@link AvailableMethods}.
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
    builder.methods = methods;
    return builder;
  }

  /** Builder of {@link AvailableMethods}. */
  public static final class Builder {
    private @Nullable List<AvailableMethod> methods;

    private Builder() {}

    /**
     * Sets {@code methods}: each method once, however many provider configs can take it.
     *
     * @param methods the value
     * @return this builder
     */
    public Builder methods(@Nullable List<AvailableMethod> methods) {
      this.methods = methods;
      return this;
    }

    /**
     * Builds the {@link AvailableMethods}.
     *
     * @return a new {@link AvailableMethods}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public AvailableMethods build() {
      return new AvailableMethods(Models.required(methods, "methods"));
    }
  }
}
