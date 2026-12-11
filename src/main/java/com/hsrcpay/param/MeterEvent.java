package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** One usage event. */
public final class MeterEvent extends Params {
  private MeterEvent(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link MeterEvent} from its required fields.
   *
   * @param eventName Name of the event; the meter with this {@code event_name} counts it.
   * @param timestamp When the usage happened, ISO 8601 with an offset. Must be within the last 35
   *     days and at most 5 minutes in the future.
   * @param payload The value under the meter's {@code value_key} and the customer id under its
   *     {@code customer_key}. At most 4096 bytes of JSON.
   * @return a builder
   */
  public static Builder builder(String eventName, String timestamp, Map<String, Object> payload) {
    return new Builder(eventName, timestamp, payload);
  }

  /** Builder of {@link MeterEvent}. */
  public static final class Builder extends Params.Builder<Builder, MeterEvent> {
    private Builder(String eventName, String timestamp, Map<String, Object> payload) {
      set("event_name", required(eventName, "eventName"));
      set("timestamp", required(timestamp, "timestamp"));
      set("payload", required(payload, "payload"));
    }

    /**
     * Sets {@code identifier}: deduplication key, unique per account (up to 255 characters). A
     * repeat is answered {@code duplicate}.
     *
     * @param identifier the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder identifier(@Nullable String identifier) {
      return set("identifier", identifier);
    }

    @Override
    public MeterEvent build() {
      return new MeterEvent(this);
    }
  }
}
