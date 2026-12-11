package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.MeterEventsInput;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code meterEvents().ingest(...)}. {@code new} takes one {@code MeterEvent} or a
 * {@code List} of them.
 */
public final class IngestMeterEvents extends Params {
  private IngestMeterEvents(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link IngestMeterEvents} from its required fields.
   *
   * @param events The event or the batch.
   * @return a builder
   */
  public static Builder builder(MeterEventsInput events) {
    return new Builder(events);
  }

  /** Builder of {@link IngestMeterEvents}. */
  public static final class Builder extends Params.Builder<Builder, IngestMeterEvents> {
    private Builder(MeterEventsInput events) {
      set("events", required(events, "events"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account of the events. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    @Override
    public IngestMeterEvents build() {
      return new IngestMeterEvents(this);
    }
  }
}
