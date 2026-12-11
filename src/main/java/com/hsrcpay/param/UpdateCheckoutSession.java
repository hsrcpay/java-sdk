package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CheckoutSessionStatus;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code checkoutSessions().update(...)}. */
public final class UpdateCheckoutSession extends Params {
  private UpdateCheckoutSession(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateCheckoutSession} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateCheckoutSession}
   */
  public static UpdateCheckoutSession empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateCheckoutSession}. */
  public static final class Builder extends Params.Builder<Builder, UpdateCheckoutSession> {
    private Builder() {}

    /**
     * Sets {@code status}: new status.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable CheckoutSessionStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code metadata}: free-form metadata.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public UpdateCheckoutSession build() {
      return new UpdateCheckoutSession(this);
    }
  }
}
