package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.ProrationBehavior;
import org.jspecify.annotations.Nullable;

/** Changes of the {@code proration} section. */
public final class ProrationSettingsUpdate extends Params {
  private ProrationSettingsUpdate(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ProrationSettingsUpdate} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ProrationSettingsUpdate}
   */
  public static ProrationSettingsUpdate empty() {
    return builder().build();
  }

  /** Builder of {@link ProrationSettingsUpdate}. */
  public static final class Builder extends Params.Builder<Builder, ProrationSettingsUpdate> {
    private Builder() {}

    /**
     * Sets {@code default_behavior}: used by a plan change that does not give {@code
     * proration_behavior}.
     *
     * @param defaultBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder defaultBehavior(@Nullable ProrationBehavior defaultBehavior) {
      return set("default_behavior", defaultBehavior);
    }

    @Override
    public ProrationSettingsUpdate build() {
      return new ProrationSettingsUpdate(this);
    }
  }
}
