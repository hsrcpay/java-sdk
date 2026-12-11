package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/**
 * Evidence given with {@code disputes().update(...)}. Free text holds up to 5000 characters,
 * references up to 500.
 */
public final class DisputeEvidenceInput extends Params {
  private DisputeEvidenceInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link DisputeEvidenceInput} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link DisputeEvidenceInput}
   */
  public static DisputeEvidenceInput empty() {
    return builder().build();
  }

  /** Builder of {@link DisputeEvidenceInput}. */
  public static final class Builder extends Params.Builder<Builder, DisputeEvidenceInput> {
    private Builder() {}

    /**
     * Sets {@code product_description}: what was sold.
     *
     * @param productDescription the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder productDescription(@Nullable String productDescription) {
      return set("product_description", productDescription);
    }

    /**
     * Sets {@code customer_name}: name of the customer.
     *
     * @param customerName the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerName(@Nullable String customerName) {
      return set("customer_name", customerName);
    }

    /**
     * Sets {@code customer_email}: email address of the customer.
     *
     * @param customerEmail the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerEmail(@Nullable String customerEmail) {
      return set("customer_email", customerEmail);
    }

    /**
     * Sets {@code customer_communication}: communication with the customer.
     *
     * @param customerCommunication the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerCommunication(@Nullable String customerCommunication) {
      return set("customer_communication", customerCommunication);
    }

    /**
     * Sets {@code shipping_carrier}: shipping carrier.
     *
     * @param shippingCarrier the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippingCarrier(@Nullable String shippingCarrier) {
      return set("shipping_carrier", shippingCarrier);
    }

    /**
     * Sets {@code shipping_tracking_number}: shipping tracking number.
     *
     * @param shippingTrackingNumber the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippingTrackingNumber(@Nullable String shippingTrackingNumber) {
      return set("shipping_tracking_number", shippingTrackingNumber);
    }

    /**
     * Sets {@code shipping_date}: shipping date.
     *
     * @param shippingDate the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippingDate(@Nullable String shippingDate) {
      return set("shipping_date", shippingDate);
    }

    /**
     * Sets {@code refund_policy}: your refund policy.
     *
     * @param refundPolicy the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder refundPolicy(@Nullable String refundPolicy) {
      return set("refund_policy", refundPolicy);
    }

    /**
     * Sets {@code cancellation_policy}: your cancellation policy.
     *
     * @param cancellationPolicy the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cancellationPolicy(@Nullable String cancellationPolicy) {
      return set("cancellation_policy", cancellationPolicy);
    }

    /**
     * Sets {@code uncategorized_text}: any other evidence.
     *
     * @param uncategorizedText the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder uncategorizedText(@Nullable String uncategorizedText) {
      return set("uncategorized_text", uncategorizedText);
    }

    @Override
    public DisputeEvidenceInput build() {
      return new DisputeEvidenceInput(this);
    }
  }
}
