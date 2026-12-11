package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * Your answer to a dispute. Every field is optional until submission.
 *
 * @param productDescription What was sold.
 * @param customerName Name of the customer.
 * @param customerEmail Email address of the customer.
 * @param customerCommunication Communication with the customer.
 * @param shippingCarrier Shipping carrier.
 * @param shippingTrackingNumber Shipping tracking number.
 * @param shippingDate Shipping date.
 * @param refundPolicy Your refund policy.
 * @param cancellationPolicy Your cancellation policy.
 * @param uncategorizedText Any other evidence.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DisputeEvidence(
    @JsonProperty("product_description") @Nullable String productDescription,
    @JsonProperty("customer_name") @Nullable String customerName,
    @JsonProperty("customer_email") @Nullable String customerEmail,
    @JsonProperty("customer_communication") @Nullable String customerCommunication,
    @JsonProperty("shipping_carrier") @Nullable String shippingCarrier,
    @JsonProperty("shipping_tracking_number") @Nullable String shippingTrackingNumber,
    @JsonProperty("shipping_date") @Nullable String shippingDate,
    @JsonProperty("refund_policy") @Nullable String refundPolicy,
    @JsonProperty("cancellation_policy") @Nullable String cancellationPolicy,
    @JsonProperty("uncategorized_text") @Nullable String uncategorizedText) {

  /**
   * Starts a {@link DisputeEvidence}.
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
    builder.productDescription = productDescription;
    builder.customerName = customerName;
    builder.customerEmail = customerEmail;
    builder.customerCommunication = customerCommunication;
    builder.shippingCarrier = shippingCarrier;
    builder.shippingTrackingNumber = shippingTrackingNumber;
    builder.shippingDate = shippingDate;
    builder.refundPolicy = refundPolicy;
    builder.cancellationPolicy = cancellationPolicy;
    builder.uncategorizedText = uncategorizedText;
    return builder;
  }

  /** Builder of {@link DisputeEvidence}. */
  public static final class Builder {
    private @Nullable String productDescription;
    private @Nullable String customerName;
    private @Nullable String customerEmail;
    private @Nullable String customerCommunication;
    private @Nullable String shippingCarrier;
    private @Nullable String shippingTrackingNumber;
    private @Nullable String shippingDate;
    private @Nullable String refundPolicy;
    private @Nullable String cancellationPolicy;
    private @Nullable String uncategorizedText;

    private Builder() {}

    /**
     * Sets {@code productDescription}: what was sold.
     *
     * @param productDescription the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder productDescription(@Nullable String productDescription) {
      this.productDescription = productDescription;
      return this;
    }

    /**
     * Sets {@code customerName}: name of the customer.
     *
     * @param customerName the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerName(@Nullable String customerName) {
      this.customerName = customerName;
      return this;
    }

    /**
     * Sets {@code customerEmail}: email address of the customer.
     *
     * @param customerEmail the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerEmail(@Nullable String customerEmail) {
      this.customerEmail = customerEmail;
      return this;
    }

    /**
     * Sets {@code customerCommunication}: communication with the customer.
     *
     * @param customerCommunication the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerCommunication(@Nullable String customerCommunication) {
      this.customerCommunication = customerCommunication;
      return this;
    }

    /**
     * Sets {@code shippingCarrier}: shipping carrier.
     *
     * @param shippingCarrier the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippingCarrier(@Nullable String shippingCarrier) {
      this.shippingCarrier = shippingCarrier;
      return this;
    }

    /**
     * Sets {@code shippingTrackingNumber}: shipping tracking number.
     *
     * @param shippingTrackingNumber the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippingTrackingNumber(@Nullable String shippingTrackingNumber) {
      this.shippingTrackingNumber = shippingTrackingNumber;
      return this;
    }

    /**
     * Sets {@code shippingDate}: shipping date.
     *
     * @param shippingDate the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippingDate(@Nullable String shippingDate) {
      this.shippingDate = shippingDate;
      return this;
    }

    /**
     * Sets {@code refundPolicy}: your refund policy.
     *
     * @param refundPolicy the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder refundPolicy(@Nullable String refundPolicy) {
      this.refundPolicy = refundPolicy;
      return this;
    }

    /**
     * Sets {@code cancellationPolicy}: your cancellation policy.
     *
     * @param cancellationPolicy the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cancellationPolicy(@Nullable String cancellationPolicy) {
      this.cancellationPolicy = cancellationPolicy;
      return this;
    }

    /**
     * Sets {@code uncategorizedText}: any other evidence.
     *
     * @param uncategorizedText the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder uncategorizedText(@Nullable String uncategorizedText) {
      this.uncategorizedText = uncategorizedText;
      return this;
    }

    /**
     * Builds the {@link DisputeEvidence}.
     *
     * @return a new {@link DisputeEvidence}
     */
    public DisputeEvidence build() {
      return new DisputeEvidence(
          productDescription,
          customerName,
          customerEmail,
          customerCommunication,
          shippingCarrier,
          shippingTrackingNumber,
          shippingDate,
          refundPolicy,
          cancellationPolicy,
          uncategorizedText);
    }
  }
}
