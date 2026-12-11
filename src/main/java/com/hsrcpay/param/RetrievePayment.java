package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Options of {@code payments().retrieveWith(...)}. */
public final class RetrievePayment extends Params {
  private RetrievePayment(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RetrievePayment} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RetrievePayment}
   */
  public static RetrievePayment empty() {
    return builder().build();
  }

  /** Builder of {@link RetrievePayment}. */
  public static final class Builder extends Params.Builder<Builder, RetrievePayment> {
    private Builder() {}

    /**
     * Sets {@code account_id}: must match the payment's account. Defaults to the account of the API
     * key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code include_charges}: embed {@code charges} and {@code latest_attempt}.
     *
     * @param includeCharges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeCharges(@Nullable Boolean includeCharges) {
      return set("include_charges", includeCharges);
    }

    /**
     * Sets {@code include_routing_plans}: embed {@code routing_plans}.
     *
     * @param includeRoutingPlans the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeRoutingPlans(@Nullable Boolean includeRoutingPlans) {
      return set("include_routing_plans", includeRoutingPlans);
    }

    /**
     * Sets {@code include_events}: embed timeline {@code events}.
     *
     * @param includeEvents the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeEvents(@Nullable Boolean includeEvents) {
      return set("include_events", includeEvents);
    }

    /**
     * Sets {@code include_customer}: embed the linked {@code customer}.
     *
     * @param includeCustomer the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeCustomer(@Nullable Boolean includeCustomer) {
      return set("include_customer", includeCustomer);
    }

    @Override
    public RetrievePayment build() {
      return new RetrievePayment(this);
    }
  }
}
