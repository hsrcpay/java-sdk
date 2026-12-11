package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.MeterAggregation;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code meters().create(...)}. */
public final class CreateMeter extends Params {
  private CreateMeter(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateMeter} from its required fields.
   *
   * @param eventName Name of the events to count: lowercase letters, digits, {@code _}, {@code .}
   *     or {@code -}, starting with a letter or digit, up to 128 characters. Unique per account;
   *     fixed after creation.
   * @param displayName Name shown in the dashboard.
   * @param aggregation How values are aggregated; fixed after creation.
   * @return a builder
   */
  public static Builder builder(
      String eventName, String displayName, MeterAggregation aggregation) {
    return new Builder(eventName, displayName, aggregation);
  }

  /** Builder of {@link CreateMeter}. */
  public static final class Builder extends Params.Builder<Builder, CreateMeter> {
    private Builder(String eventName, String displayName, MeterAggregation aggregation) {
      set("event_name", required(eventName, "eventName"));
      set("display_name", required(displayName, "displayName"));
      set("aggregation", required(aggregation, "aggregation"));
    }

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
     * Sets {@code value_key}: payload key that holds the value. Defaults to {@code value}; fixed
     * after creation.
     *
     * @param valueKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder valueKey(@Nullable String valueKey) {
      return set("value_key", valueKey);
    }

    /**
     * Sets {@code customer_key}: payload key that holds the customer id. Defaults to {@code
     * customer_id}; fixed after creation.
     *
     * @param customerKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerKey(@Nullable String customerKey) {
      return set("customer_key", customerKey);
    }

    @Override
    public CreateMeter build() {
      return new CreateMeter(this);
    }
  }
}
