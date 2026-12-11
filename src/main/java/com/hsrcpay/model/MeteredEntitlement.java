package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Value of a {@code metered} feature.
 *
 * @param limit Allowance per period as a decimal string, or {@code "unlimited"}.
 * @param period Period the allowance resets on.
 * @param onExceed What happens past the limit.
 * @param overagePriceId Price that bills the overage.
 * @param warnAt Usage thresholds that trigger a warning, as decimal strings.
 * @param perUnit Whether the limit is multiplied by the quantity bought.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record MeteredEntitlement(
    @JsonProperty(value = "limit", required = true) String limit,
    @JsonProperty(value = "period", required = true) EntitlementPeriod period,
    @JsonProperty(value = "on_exceed", required = true) MeteredOnExceed onExceed,
    @JsonProperty("overage_price_id") @Nullable String overagePriceId,
    @JsonProperty("warn_at") List<String> warnAt,
    @JsonProperty("per_unit") @Nullable Boolean perUnit) {

  /** Copies collections so the record stays immutable. */
  public MeteredEntitlement {
    warnAt = Models.list(warnAt);
  }

  /**
   * Starts a {@link MeteredEntitlement}.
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
    builder.limit = limit;
    builder.period = period;
    builder.onExceed = onExceed;
    builder.overagePriceId = overagePriceId;
    builder.warnAt = warnAt;
    builder.perUnit = perUnit;
    return builder;
  }

  /** Builder of {@link MeteredEntitlement}. */
  public static final class Builder {
    private @Nullable String limit;
    private @Nullable EntitlementPeriod period;
    private @Nullable MeteredOnExceed onExceed;
    private @Nullable String overagePriceId;
    private @Nullable List<String> warnAt;
    private @Nullable Boolean perUnit;

    private Builder() {}

    /**
     * Sets {@code limit}: allowance per period as a decimal string, or {@code "unlimited"}.
     *
     * @param limit the value
     * @return this builder
     */
    public Builder limit(@Nullable String limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Sets {@code period}: period the allowance resets on.
     *
     * @param period the value
     * @return this builder
     */
    public Builder period(@Nullable EntitlementPeriod period) {
      this.period = period;
      return this;
    }

    /**
     * Sets {@code onExceed}: what happens past the limit.
     *
     * @param onExceed the value
     * @return this builder
     */
    public Builder onExceed(@Nullable MeteredOnExceed onExceed) {
      this.onExceed = onExceed;
      return this;
    }

    /**
     * Sets {@code overagePriceId}: price that bills the overage.
     *
     * @param overagePriceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder overagePriceId(@Nullable String overagePriceId) {
      this.overagePriceId = overagePriceId;
      return this;
    }

    /**
     * Sets {@code warnAt}: usage thresholds that trigger a warning, as decimal strings.
     *
     * @param warnAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder warnAt(@Nullable List<String> warnAt) {
      this.warnAt = warnAt;
      return this;
    }

    /**
     * Sets {@code perUnit}: whether the limit is multiplied by the quantity bought.
     *
     * @param perUnit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder perUnit(@Nullable Boolean perUnit) {
      this.perUnit = perUnit;
      return this;
    }

    /**
     * Builds the {@link MeteredEntitlement}.
     *
     * @return a new {@link MeteredEntitlement}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public MeteredEntitlement build() {
      return new MeteredEntitlement(
          Models.required(limit, "limit"),
          Models.required(period, "period"),
          Models.required(onExceed, "onExceed"),
          overagePriceId,
          warnAt,
          perUnit);
    }
  }
}
