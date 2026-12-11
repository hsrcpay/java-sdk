package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code payments().list(...)}. */
public final class ListPayments extends Params {
  private ListPayments(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListPayments} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListPayments}
   */
  public static ListPayments empty() {
    return builder().build();
  }

  /** Builder of {@link ListPayments}. */
  public static final class Builder extends Params.Builder<Builder, ListPayments> {
    private Builder() {}

    /**
     * Sets {@code page}: page number, starting at 1.
     *
     * @param page the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder page(@Nullable Integer page) {
      return set("page", page);
    }

    /**
     * Sets {@code limit}: page size.
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    /**
     * Sets {@code account_id}: account to read. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code customer_id}: only payments of this customer.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      return set("customer_id", customerId);
    }

    /**
     * Sets {@code product_id}: only payments that sold this catalog product.
     *
     * @param productId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      return set("product_id", productId);
    }

    /**
     * Sets {@code include_charges}: embed {@code charges} and {@code latest_attempt} on each
     * payment.
     *
     * @param includeCharges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeCharges(@Nullable Boolean includeCharges) {
      return set("include_charges", includeCharges);
    }

    /**
     * Sets {@code include_routing_plans}: embed {@code routing_plans} on each payment.
     *
     * @param includeRoutingPlans the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeRoutingPlans(@Nullable Boolean includeRoutingPlans) {
      return set("include_routing_plans", includeRoutingPlans);
    }

    /**
     * Sets {@code include_events}: embed timeline {@code events} on each payment.
     *
     * @param includeEvents the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeEvents(@Nullable Boolean includeEvents) {
      return set("include_events", includeEvents);
    }

    /**
     * Sets {@code include_customer}: embed the linked {@code customer} on each payment.
     *
     * @param includeCustomer the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeCustomer(@Nullable Boolean includeCustomer) {
      return set("include_customer", includeCustomer);
    }

    @Override
    public ListPayments build() {
      return new ListPayments(this);
    }
  }
}
