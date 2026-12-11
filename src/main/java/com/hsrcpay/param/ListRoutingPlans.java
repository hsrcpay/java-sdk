package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code routingPlans().list(...)}. */
public final class ListRoutingPlans extends Params {
  private ListRoutingPlans(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListRoutingPlans} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListRoutingPlans}
   */
  public static ListRoutingPlans empty() {
    return builder().build();
  }

  /** Builder of {@link ListRoutingPlans}. */
  public static final class Builder extends Params.Builder<Builder, ListRoutingPlans> {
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
     * Sets {@code include_attempts}: load the attempts of each plan. Accepted by the API; the
     * response does not show them today.
     *
     * @param includeAttempts the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeAttempts(@Nullable Boolean includeAttempts) {
      return set("include_attempts", includeAttempts);
    }

    /**
     * Sets {@code include_charges}: embed {@code charges} on each plan.
     *
     * @param includeCharges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeCharges(@Nullable Boolean includeCharges) {
      return set("include_charges", includeCharges);
    }

    /**
     * Sets {@code include_payment}: embed {@code payment} on each plan.
     *
     * @param includePayment the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includePayment(@Nullable Boolean includePayment) {
      return set("include_payment", includePayment);
    }

    @Override
    public ListRoutingPlans build() {
      return new ListRoutingPlans(this);
    }
  }
}
