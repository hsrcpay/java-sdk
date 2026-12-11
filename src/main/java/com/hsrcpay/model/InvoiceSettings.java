package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Invoice numbering.
 *
 * @param numberPrefix Prefix of sequential invoice numbers, for example {@code INV} gives {@code
 *     INV-000042}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record InvoiceSettings(
    @JsonProperty(value = "number_prefix", required = true) String numberPrefix) {

  /**
   * Starts a {@link InvoiceSettings}.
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
    builder.numberPrefix = numberPrefix;
    return builder;
  }

  /** Builder of {@link InvoiceSettings}. */
  public static final class Builder {
    private @Nullable String numberPrefix;

    private Builder() {}

    /**
     * Sets {@code numberPrefix}: prefix of sequential invoice numbers, for example {@code INV}
     * gives {@code INV-000042}.
     *
     * @param numberPrefix the value
     * @return this builder
     */
    public Builder numberPrefix(@Nullable String numberPrefix) {
      this.numberPrefix = numberPrefix;
      return this;
    }

    /**
     * Builds the {@link InvoiceSettings}.
     *
     * @return a new {@link InvoiceSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public InvoiceSettings build() {
      return new InvoiceSettings(Models.required(numberPrefix, "numberPrefix"));
    }
  }
}
