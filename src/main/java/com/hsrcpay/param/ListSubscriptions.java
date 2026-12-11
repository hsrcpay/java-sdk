package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.SubscriptionStatus;
import org.jspecify.annotations.Nullable;

/** Filters of {@code subscriptions().list(...)}. */
public final class ListSubscriptions extends Params {
  private ListSubscriptions(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListSubscriptions} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListSubscriptions}
   */
  public static ListSubscriptions empty() {
    return builder().build();
  }

  /** Builder of {@link ListSubscriptions}. */
  public static final class Builder extends Params.Builder<Builder, ListSubscriptions> {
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
     * Sets {@code customer_id}: only subscriptions of this customer.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      return set("customer_id", customerId);
    }

    /**
     * Sets {@code status}: only subscriptions with this status.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable SubscriptionStatus status) {
      return set("status", status);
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

    @Override
    public ListSubscriptions build() {
      return new ListSubscriptions(this);
    }
  }
}
