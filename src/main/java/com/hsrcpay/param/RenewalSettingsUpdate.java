package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Changes of the {@code renewal} section. */
public final class RenewalSettingsUpdate extends Params {
  private RenewalSettingsUpdate(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RenewalSettingsUpdate} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RenewalSettingsUpdate}
   */
  public static RenewalSettingsUpdate empty() {
    return builder().build();
  }

  /** Builder of {@link RenewalSettingsUpdate}. */
  public static final class Builder extends Params.Builder<Builder, RenewalSettingsUpdate> {
    private Builder() {}

    /**
     * Sets {@code reminder_days_before}: days before a renewal to notify the customer (0 to 60); 0
     * disables.
     *
     * @param reminderDaysBefore the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reminderDaysBefore(@Nullable Integer reminderDaysBefore) {
      return set("reminder_days_before", reminderDaysBefore);
    }

    @Override
    public RenewalSettingsUpdate build() {
      return new RenewalSettingsUpdate(this);
    }
  }
}
