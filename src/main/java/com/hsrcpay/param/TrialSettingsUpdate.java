package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.TrialEndAction;
import org.jspecify.annotations.Nullable;

/** Changes of the {@code trial} section. */
public final class TrialSettingsUpdate extends Params {
  private TrialSettingsUpdate(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link TrialSettingsUpdate} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link TrialSettingsUpdate}
   */
  public static TrialSettingsUpdate empty() {
    return builder().build();
  }

  /** Builder of {@link TrialSettingsUpdate}. */
  public static final class Builder extends Params.Builder<Builder, TrialSettingsUpdate> {
    private Builder() {}

    /**
     * Sets {@code end_without_payment_method}: what happens when a trial ends without a saved
     * payment method.
     *
     * @param endWithoutPaymentMethod the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder endWithoutPaymentMethod(@Nullable TrialEndAction endWithoutPaymentMethod) {
      return set("end_without_payment_method", endWithoutPaymentMethod);
    }

    /**
     * Sets {@code reminder_days_before}: days before the trial end to notify the customer (0 to
     * 30); 0 disables the reminder.
     *
     * @param reminderDaysBefore the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reminderDaysBefore(@Nullable Integer reminderDaysBefore) {
      return set("reminder_days_before", reminderDaysBefore);
    }

    @Override
    public TrialSettingsUpdate build() {
      return new TrialSettingsUpdate(this);
    }
  }
}
