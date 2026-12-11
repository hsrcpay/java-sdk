package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One UTC day of a currency.
 *
 * @param date The day, {@code YYYY-MM-DD} UTC.
 * @param grossVolume Collected volume, minor units.
 * @param refundedAmount Amount of completed refunds, minor units.
 * @param netVolume Gross minus refunds, minor units.
 * @param paymentCount Number of collected payments.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ReportDailyPoint(
    @JsonProperty(value = "date", required = true) String date,
    @JsonProperty(value = "gross_volume", required = true) long grossVolume,
    @JsonProperty(value = "refunded_amount", required = true) long refundedAmount,
    @JsonProperty(value = "net_volume", required = true) long netVolume,
    @JsonProperty(value = "payment_count", required = true) long paymentCount) {

  /**
   * Starts a {@link ReportDailyPoint}.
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
    builder.date = date;
    builder.grossVolume = grossVolume;
    builder.refundedAmount = refundedAmount;
    builder.netVolume = netVolume;
    builder.paymentCount = paymentCount;
    return builder;
  }

  /** Builder of {@link ReportDailyPoint}. */
  public static final class Builder {
    private @Nullable String date;
    private @Nullable Long grossVolume;
    private @Nullable Long refundedAmount;
    private @Nullable Long netVolume;
    private @Nullable Long paymentCount;

    private Builder() {}

    /**
     * Sets {@code date}: the day, {@code YYYY-MM-DD} UTC.
     *
     * @param date the value
     * @return this builder
     */
    public Builder date(@Nullable String date) {
      this.date = date;
      return this;
    }

    /**
     * Sets {@code grossVolume}: collected volume, minor units.
     *
     * @param grossVolume the value
     * @return this builder
     */
    public Builder grossVolume(long grossVolume) {
      this.grossVolume = grossVolume;
      return this;
    }

    /**
     * Sets {@code refundedAmount}: amount of completed refunds, minor units.
     *
     * @param refundedAmount the value
     * @return this builder
     */
    public Builder refundedAmount(long refundedAmount) {
      this.refundedAmount = refundedAmount;
      return this;
    }

    /**
     * Sets {@code netVolume}: gross minus refunds, minor units.
     *
     * @param netVolume the value
     * @return this builder
     */
    public Builder netVolume(long netVolume) {
      this.netVolume = netVolume;
      return this;
    }

    /**
     * Sets {@code paymentCount}: number of collected payments.
     *
     * @param paymentCount the value
     * @return this builder
     */
    public Builder paymentCount(long paymentCount) {
      this.paymentCount = paymentCount;
      return this;
    }

    /**
     * Builds the {@link ReportDailyPoint}.
     *
     * @return a new {@link ReportDailyPoint}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ReportDailyPoint build() {
      return new ReportDailyPoint(
          Models.required(date, "date"),
          Models.required(grossVolume, "grossVolume"),
          Models.required(refundedAmount, "refundedAmount"),
          Models.required(netVolume, "netVolume"),
          Models.required(paymentCount, "paymentCount"));
    }
  }
}
