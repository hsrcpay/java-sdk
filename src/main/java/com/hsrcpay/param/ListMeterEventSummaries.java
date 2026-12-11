package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.MeterValueGroupingWindow;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code meters().eventSummaries(...)}. */
public final class ListMeterEventSummaries extends Params {
  private ListMeterEventSummaries(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListMeterEventSummaries} from its required fields.
   *
   * @param customerId The customer whose usage is read.
   * @param startTime Start of the range, ISO 8601 with an offset; floored to the window.
   * @param endTime End of the range, ISO 8601 with an offset; exclusive.
   * @return a builder
   */
  public static Builder builder(String customerId, String startTime, String endTime) {
    return new Builder(customerId, startTime, endTime);
  }

  /** Builder of {@link ListMeterEventSummaries}. */
  public static final class Builder extends Params.Builder<Builder, ListMeterEventSummaries> {
    private Builder(String customerId, String startTime, String endTime) {
      set("customer_id", required(customerId, "customerId"));
      set("start_time", required(startTime, "startTime"));
      set("end_time", required(endTime, "endTime"));
    }

    /**
     * Sets {@code value_grouping_window}: size of the windows. Defaults to {@code day}.
     *
     * @param valueGroupingWindow the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder valueGroupingWindow(@Nullable MeterValueGroupingWindow valueGroupingWindow) {
      return set("value_grouping_window", valueGroupingWindow);
    }

    /**
     * Sets {@code account_id}: account of the meter. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public ListMeterEventSummaries build() {
      return new ListMeterEventSummaries(this);
    }
  }
}
