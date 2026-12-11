package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Money in one currency over the range. All amounts are minor units.
 *
 * @param currency Currency of the amounts.
 * @param grossVolume Collected volume.
 * @param paymentCount Number of collected payments.
 * @param refundedAmount Amount of completed refunds.
 * @param refundCount Number of completed refunds.
 * @param disputedAmount Amount under dispute.
 * @param disputeCount Number of disputes.
 * @param disputeLostAmount Amount of lost disputes.
 * @param netVolume {@code gross_volume} minus {@code refunded_amount} minus {@code
 *     dispute_lost_amount}.
 * @param series One point per UTC day of the range, zero-filled.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ReportCurrencySummary(
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "gross_volume", required = true) long grossVolume,
    @JsonProperty(value = "payment_count", required = true) long paymentCount,
    @JsonProperty(value = "refunded_amount", required = true) long refundedAmount,
    @JsonProperty(value = "refund_count", required = true) long refundCount,
    @JsonProperty(value = "disputed_amount", required = true) long disputedAmount,
    @JsonProperty(value = "dispute_count", required = true) long disputeCount,
    @JsonProperty(value = "dispute_lost_amount", required = true) long disputeLostAmount,
    @JsonProperty(value = "net_volume", required = true) long netVolume,
    @JsonProperty("series") List<ReportDailyPoint> series) {

  /** Copies collections so the record stays immutable. */
  public ReportCurrencySummary {
    series = Models.list(series);
  }

  /**
   * Starts a {@link ReportCurrencySummary}.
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
    builder.currency = currency;
    builder.grossVolume = grossVolume;
    builder.paymentCount = paymentCount;
    builder.refundedAmount = refundedAmount;
    builder.refundCount = refundCount;
    builder.disputedAmount = disputedAmount;
    builder.disputeCount = disputeCount;
    builder.disputeLostAmount = disputeLostAmount;
    builder.netVolume = netVolume;
    builder.series = series;
    return builder;
  }

  /** Builder of {@link ReportCurrencySummary}. */
  public static final class Builder {
    private @Nullable Currency currency;
    private @Nullable Long grossVolume;
    private @Nullable Long paymentCount;
    private @Nullable Long refundedAmount;
    private @Nullable Long refundCount;
    private @Nullable Long disputedAmount;
    private @Nullable Long disputeCount;
    private @Nullable Long disputeLostAmount;
    private @Nullable Long netVolume;
    private @Nullable List<ReportDailyPoint> series;

    private Builder() {}

    /**
     * Sets {@code currency}: currency of the amounts.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code grossVolume}: collected volume.
     *
     * @param grossVolume the value
     * @return this builder
     */
    public Builder grossVolume(long grossVolume) {
      this.grossVolume = grossVolume;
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
     * Sets {@code refundedAmount}: amount of completed refunds.
     *
     * @param refundedAmount the value
     * @return this builder
     */
    public Builder refundedAmount(long refundedAmount) {
      this.refundedAmount = refundedAmount;
      return this;
    }

    /**
     * Sets {@code refundCount}: number of completed refunds.
     *
     * @param refundCount the value
     * @return this builder
     */
    public Builder refundCount(long refundCount) {
      this.refundCount = refundCount;
      return this;
    }

    /**
     * Sets {@code disputedAmount}: amount under dispute.
     *
     * @param disputedAmount the value
     * @return this builder
     */
    public Builder disputedAmount(long disputedAmount) {
      this.disputedAmount = disputedAmount;
      return this;
    }

    /**
     * Sets {@code disputeCount}: number of disputes.
     *
     * @param disputeCount the value
     * @return this builder
     */
    public Builder disputeCount(long disputeCount) {
      this.disputeCount = disputeCount;
      return this;
    }

    /**
     * Sets {@code disputeLostAmount}: amount of lost disputes.
     *
     * @param disputeLostAmount the value
     * @return this builder
     */
    public Builder disputeLostAmount(long disputeLostAmount) {
      this.disputeLostAmount = disputeLostAmount;
      return this;
    }

    /**
     * Sets {@code netVolume}: {@code gross_volume} minus {@code refunded_amount} minus {@code
     * dispute_lost_amount}.
     *
     * @param netVolume the value
     * @return this builder
     */
    public Builder netVolume(long netVolume) {
      this.netVolume = netVolume;
      return this;
    }

    /**
     * Sets {@code series}: one point per UTC day of the range, zero-filled.
     *
     * @param series the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder series(@Nullable List<ReportDailyPoint> series) {
      this.series = series;
      return this;
    }

    /**
     * Builds the {@link ReportCurrencySummary}.
     *
     * @return a new {@link ReportCurrencySummary}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ReportCurrencySummary build() {
      return new ReportCurrencySummary(
          Models.required(currency, "currency"),
          Models.required(grossVolume, "grossVolume"),
          Models.required(paymentCount, "paymentCount"),
          Models.required(refundedAmount, "refundedAmount"),
          Models.required(refundCount, "refundCount"),
          Models.required(disputedAmount, "disputedAmount"),
          Models.required(disputeCount, "disputeCount"),
          Models.required(disputeLostAmount, "disputeLostAmount"),
          Models.required(netVolume, "netVolume"),
          series);
    }
  }
}
