package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Payment statistics of a payment link.
 *
 * @param paymentLinkId The payment link.
 * @param totalPayments Number of payments.
 * @param successfulPayments Number of successful payments.
 * @param failedPayments Number of failed payments.
 * @param pendingPayments Number of pending payments.
 * @param successRate Share of successful payments.
 * @param revenueByCurrency Revenue per currency.
 * @param recentPayments The most recent payments.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentLinkStats(
    @JsonProperty(value = "payment_link_id", required = true) String paymentLinkId,
    @JsonProperty(value = "total_payments", required = true) long totalPayments,
    @JsonProperty(value = "successful_payments", required = true) long successfulPayments,
    @JsonProperty(value = "failed_payments", required = true) long failedPayments,
    @JsonProperty(value = "pending_payments", required = true) long pendingPayments,
    @JsonProperty(value = "success_rate", required = true) double successRate,
    @JsonProperty("revenue_by_currency") List<PaymentLinkRevenue> revenueByCurrency,
    @JsonProperty("recent_payments") List<PaymentLinkRecentPayment> recentPayments) {

  /** Copies collections so the record stays immutable. */
  public PaymentLinkStats {
    revenueByCurrency = Models.list(revenueByCurrency);
    recentPayments = Models.list(recentPayments);
  }

  /**
   * Starts a {@link PaymentLinkStats}.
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
    builder.paymentLinkId = paymentLinkId;
    builder.totalPayments = totalPayments;
    builder.successfulPayments = successfulPayments;
    builder.failedPayments = failedPayments;
    builder.pendingPayments = pendingPayments;
    builder.successRate = successRate;
    builder.revenueByCurrency = revenueByCurrency;
    builder.recentPayments = recentPayments;
    return builder;
  }

  /** Builder of {@link PaymentLinkStats}. */
  public static final class Builder {
    private @Nullable String paymentLinkId;
    private @Nullable Long totalPayments;
    private @Nullable Long successfulPayments;
    private @Nullable Long failedPayments;
    private @Nullable Long pendingPayments;
    private @Nullable Double successRate;
    private @Nullable List<PaymentLinkRevenue> revenueByCurrency;
    private @Nullable List<PaymentLinkRecentPayment> recentPayments;

    private Builder() {}

    /**
     * Sets {@code paymentLinkId}: the payment link.
     *
     * @param paymentLinkId the value
     * @return this builder
     */
    public Builder paymentLinkId(@Nullable String paymentLinkId) {
      this.paymentLinkId = paymentLinkId;
      return this;
    }

    /**
     * Sets {@code totalPayments}: number of payments.
     *
     * @param totalPayments the value
     * @return this builder
     */
    public Builder totalPayments(long totalPayments) {
      this.totalPayments = totalPayments;
      return this;
    }

    /**
     * Sets {@code successfulPayments}: number of successful payments.
     *
     * @param successfulPayments the value
     * @return this builder
     */
    public Builder successfulPayments(long successfulPayments) {
      this.successfulPayments = successfulPayments;
      return this;
    }

    /**
     * Sets {@code failedPayments}: number of failed payments.
     *
     * @param failedPayments the value
     * @return this builder
     */
    public Builder failedPayments(long failedPayments) {
      this.failedPayments = failedPayments;
      return this;
    }

    /**
     * Sets {@code pendingPayments}: number of pending payments.
     *
     * @param pendingPayments the value
     * @return this builder
     */
    public Builder pendingPayments(long pendingPayments) {
      this.pendingPayments = pendingPayments;
      return this;
    }

    /**
     * Sets {@code successRate}: share of successful payments.
     *
     * @param successRate the value
     * @return this builder
     */
    public Builder successRate(double successRate) {
      this.successRate = successRate;
      return this;
    }

    /**
     * Sets {@code revenueByCurrency}: revenue per currency.
     *
     * @param revenueByCurrency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder revenueByCurrency(@Nullable List<PaymentLinkRevenue> revenueByCurrency) {
      this.revenueByCurrency = revenueByCurrency;
      return this;
    }

    /**
     * Sets {@code recentPayments}: the most recent payments.
     *
     * @param recentPayments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder recentPayments(@Nullable List<PaymentLinkRecentPayment> recentPayments) {
      this.recentPayments = recentPayments;
      return this;
    }

    /**
     * Builds the {@link PaymentLinkStats}.
     *
     * @return a new {@link PaymentLinkStats}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentLinkStats build() {
      return new PaymentLinkStats(
          Models.required(paymentLinkId, "paymentLinkId"),
          Models.required(totalPayments, "totalPayments"),
          Models.required(successfulPayments, "successfulPayments"),
          Models.required(failedPayments, "failedPayments"),
          Models.required(pendingPayments, "pendingPayments"),
          Models.required(successRate, "successRate"),
          revenueByCurrency,
          recentPayments);
    }
  }
}
