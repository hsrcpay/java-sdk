package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Options of {@code routingPlans().retrieveWith(...)}. */
public final class RetrieveRoutingPlan extends Params {
  private RetrieveRoutingPlan(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RetrieveRoutingPlan} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RetrieveRoutingPlan}
   */
  public static RetrieveRoutingPlan empty() {
    return builder().build();
  }

  /** Builder of {@link RetrieveRoutingPlan}. */
  public static final class Builder extends Params.Builder<Builder, RetrieveRoutingPlan> {
    private Builder() {}

    /**
     * Sets {@code include_attempts}: load the attempts of the plan. Accepted by the API; the
     * response does not show them today.
     *
     * @param includeAttempts the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeAttempts(@Nullable Boolean includeAttempts) {
      return set("include_attempts", includeAttempts);
    }

    /**
     * Sets {@code include_charges}: embed {@code charges}.
     *
     * @param includeCharges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeCharges(@Nullable Boolean includeCharges) {
      return set("include_charges", includeCharges);
    }

    /**
     * Sets {@code include_payment}: embed {@code payment}.
     *
     * @param includePayment the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includePayment(@Nullable Boolean includePayment) {
      return set("include_payment", includePayment);
    }

    @Override
    public RetrieveRoutingPlan build() {
      return new RetrieveRoutingPlan(this);
    }
  }
}
