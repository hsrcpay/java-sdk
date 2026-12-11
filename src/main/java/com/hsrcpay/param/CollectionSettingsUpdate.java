package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CollectionBehavior;
import org.jspecify.annotations.Nullable;

/** Changes of the {@code collection} section. */
public final class CollectionSettingsUpdate extends Params {
  private CollectionSettingsUpdate(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CollectionSettingsUpdate} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link CollectionSettingsUpdate}
   */
  public static CollectionSettingsUpdate empty() {
    return builder().build();
  }

  /** Builder of {@link CollectionSettingsUpdate}. */
  public static final class Builder extends Params.Builder<Builder, CollectionSettingsUpdate> {
    private Builder() {}

    /**
     * Sets {@code default_behavior}: default collection behavior.
     *
     * @param defaultBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder defaultBehavior(@Nullable CollectionBehavior defaultBehavior) {
      return set("default_behavior", defaultBehavior);
    }

    /**
     * Sets {@code days_until_due}: due date of emailed invoices, 0 to 365 days after finalization.
     *
     * @param daysUntilDue the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder daysUntilDue(@Nullable Integer daysUntilDue) {
      return set("days_until_due", daysUntilDue);
    }

    @Override
    public CollectionSettingsUpdate build() {
      return new CollectionSettingsUpdate(this);
    }
  }
}
