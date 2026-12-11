package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Card data of a confirm. Its {@code toString} output hides the card number and the CVV.
 *
 * @param name Cardholder name.
 * @param pan Card number, digits only.
 * @param month Expiry month, {@code 1} to {@code 12}.
 * @param year Expiry year, two or four digits.
 * @param cvv Security code.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Card(
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty(value = "pan", required = true) String pan,
    @JsonProperty(value = "month", required = true) String month,
    @JsonProperty(value = "year", required = true) String year,
    @JsonProperty(value = "cvv", required = true) String cvv) {

  /** Masks the secret fields, so the value is safe to log. */
  @Override
  public String toString() {
    return "Card["
        + "name="
        + name
        + ", "
        + "pan="
        + Models.maskPan(pan)
        + ", "
        + "month="
        + month
        + ", "
        + "year="
        + year
        + ", "
        + "cvv="
        + "***"
        + "]";
  }

  /**
   * Starts a {@link Card}.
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
    builder.pan = pan;
    builder.month = month;
    builder.year = year;
    builder.cvv = cvv;
    return builder;
  }

  /** Builder of {@link Card}. */
  public static final class Builder {
    private @Nullable String name;
    private @Nullable String pan;
    private @Nullable String month;
    private @Nullable String year;
    private @Nullable String cvv;

    private Builder() {}

    /**
     * Sets {@code name}: cardholder name.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets {@code pan}: card number, digits only.
     *
     * @param pan the value
     * @return this builder
     */
    public Builder pan(@Nullable String pan) {
      this.pan = pan;
      return this;
    }

    /**
     * Sets {@code month}: expiry month, {@code 1} to {@code 12}.
     *
     * @param month the value
     * @return this builder
     */
    public Builder month(@Nullable String month) {
      this.month = month;
      return this;
    }

    /**
     * Sets {@code year}: expiry year, two or four digits.
     *
     * @param year the value
     * @return this builder
     */
    public Builder year(@Nullable String year) {
      this.year = year;
      return this;
    }

    /**
     * Sets {@code cvv}: security code.
     *
     * @param cvv the value
     * @return this builder
     */
    public Builder cvv(@Nullable String cvv) {
      this.cvv = cvv;
      return this;
    }

    /**
     * Builds the {@link Card}.
     *
     * @return a new {@link Card}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Card build() {
      return new Card(
          Models.required(name, "name"),
          Models.required(pan, "pan"),
          Models.required(month, "month"),
          Models.required(year, "year"),
          Models.required(cvv, "cvv"));
    }
  }
}
