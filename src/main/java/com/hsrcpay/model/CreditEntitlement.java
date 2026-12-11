package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Value of a {@code credit} feature.
 *
 * @param amount Credits granted, as a decimal string.
 * @param grant Once or every period.
 * @param period Period of a {@code per_period} grant.
 * @param rollover Whether unused credits carry over.
 * @param expiresAfterDays Days after which granted credits expire.
 * @param perUnit Whether the amount is multiplied by the quantity bought.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreditEntitlement(
    @JsonProperty(value = "amount", required = true) String amount,
    @JsonProperty(value = "grant", required = true) CreditGrant grant,
    @JsonProperty("period") @Nullable EntitlementPeriod period,
    @JsonProperty("rollover") @Nullable CreditRollover rollover,
    @JsonProperty("expires_after_days") @Nullable Integer expiresAfterDays,
    @JsonProperty("per_unit") @Nullable Boolean perUnit) {

  /**
   * Starts a {@link CreditEntitlement}.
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
    builder.amount = amount;
    builder.grant = grant;
    builder.period = period;
    builder.rollover = rollover;
    builder.expiresAfterDays = expiresAfterDays;
    builder.perUnit = perUnit;
    return builder;
  }

  /** Builder of {@link CreditEntitlement}. */
  public static final class Builder {
    private @Nullable String amount;
    private @Nullable CreditGrant grant;
    private @Nullable EntitlementPeriod period;
    private @Nullable CreditRollover rollover;
    private @Nullable Integer expiresAfterDays;
    private @Nullable Boolean perUnit;

    private Builder() {}

    /**
     * Sets {@code amount}: credits granted, as a decimal string.
     *
     * @param amount the value
     * @return this builder
     */
    public Builder amount(@Nullable String amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Sets {@code grant}: once or every period.
     *
     * @param grant the value
     * @return this builder
     */
    public Builder grant(@Nullable CreditGrant grant) {
      this.grant = grant;
      return this;
    }

    /**
     * Sets {@code period}: period of a {@code per_period} grant.
     *
     * @param period the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder period(@Nullable EntitlementPeriod period) {
      this.period = period;
      return this;
    }

    /**
     * Sets {@code rollover}: whether unused credits carry over.
     *
     * @param rollover the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder rollover(@Nullable CreditRollover rollover) {
      this.rollover = rollover;
      return this;
    }

    /**
     * Sets {@code expiresAfterDays}: days after which granted credits expire.
     *
     * @param expiresAfterDays the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAfterDays(@Nullable Integer expiresAfterDays) {
      this.expiresAfterDays = expiresAfterDays;
      return this;
    }

    /**
     * Sets {@code perUnit}: whether the amount is multiplied by the quantity bought.
     *
     * @param perUnit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder perUnit(@Nullable Boolean perUnit) {
      this.perUnit = perUnit;
      return this;
    }

    /**
     * Builds the {@link CreditEntitlement}.
     *
     * @return a new {@link CreditEntitlement}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CreditEntitlement build() {
      return new CreditEntitlement(
          Models.required(amount, "amount"),
          Models.required(grant, "grant"),
          period,
          rollover,
          expiresAfterDays,
          perUnit);
    }
  }
}
