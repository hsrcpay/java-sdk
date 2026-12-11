package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CollectionBehavior;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code subscriptions().update(...)}. */
public final class UpdateSubscription extends Params {
  private UpdateSubscription(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateSubscription} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateSubscription}
   */
  public static UpdateSubscription empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateSubscription}. */
  public static final class Builder extends Params.Builder<Builder, UpdateSubscription> {
    private Builder() {}

    /**
     * Sets {@code payment_method_id}: payment method charged for renewals; {@code null} removes it.
     * Changing it while in dunning schedules an immediate retry with the new method.
     *
     * @param paymentMethodId the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder paymentMethodId(@Nullable String paymentMethodId) {
      return setNullable("payment_method_id", paymentMethodId);
    }

    /**
     * Sets {@code metadata}: metadata of the subscription.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code collection_behavior}: collection behavior of the invoices; {@code null} falls
     * back to the account's billing settings.
     *
     * @param collectionBehavior the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder collectionBehavior(@Nullable CollectionBehavior collectionBehavior) {
      return setNullable("collection_behavior", collectionBehavior);
    }

    /**
     * Sets {@code days_until_due}: days until an emailed invoice is due (0 to 365); {@code null}
     * falls back to the account's billing settings.
     *
     * @param daysUntilDue the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder daysUntilDue(@Nullable Integer daysUntilDue) {
      return setNullable("days_until_due", daysUntilDue);
    }

    @Override
    public UpdateSubscription build() {
      return new UpdateSubscription(this);
    }
  }
}
