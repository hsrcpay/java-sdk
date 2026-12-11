package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.MeterAggregation;
import com.hsrcpay.model.MeterStatus;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code meters().update(...)}. */
public final class UpdateMeter extends Params {
  private UpdateMeter(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateMeter} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateMeter}
   */
  public static UpdateMeter empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateMeter}. */
  public static final class Builder extends Params.Builder<Builder, UpdateMeter> {
    private Builder() {}

    /**
     * Sets {@code account_id} (sent in the query string): account of the meter. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code display_name}: name shown in the dashboard.
     *
     * @param displayName the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder displayName(@Nullable String displayName) {
      return set("display_name", displayName);
    }

    /**
     * Sets {@code status}: status of the meter.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable MeterStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code event_name}: fixed: accepted only with the stored value.
     *
     * @param eventName the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder eventName(@Nullable String eventName) {
      return set("event_name", eventName);
    }

    /**
     * Sets {@code aggregation}: fixed: accepted only with the stored value.
     *
     * @param aggregation the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder aggregation(@Nullable MeterAggregation aggregation) {
      return set("aggregation", aggregation);
    }

    /**
     * Sets {@code value_key}: fixed: accepted only with the stored value.
     *
     * @param valueKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder valueKey(@Nullable String valueKey) {
      return set("value_key", valueKey);
    }

    /**
     * Sets {@code customer_key}: fixed: accepted only with the stored value.
     *
     * @param customerKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerKey(@Nullable String customerKey) {
      return set("customer_key", customerKey);
    }

    @Override
    public UpdateMeter build() {
      return new UpdateMeter(this);
    }
  }
}
