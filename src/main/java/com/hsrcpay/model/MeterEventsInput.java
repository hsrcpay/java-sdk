package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonValue;
import com.hsrcpay.HsrcpayValidationException;
import com.hsrcpay.param.MeterEvent;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The events of {@code meterEvents().ingest(...)}: one event, or a batch of 1 to 500.
 *
 * <p>One event is sent as the body itself, and an invalid event fails the call. A batch is sent
 * under {@code events}, and invalid events come back as {@code invalid} results.
 */
public final class MeterEventsInput {
  private final Object body;

  private MeterEventsInput(Object body) {
    this.body = body;
  }

  /**
   * One event.
   *
   * @param event the event
   * @return the input
   */
  public static MeterEventsInput single(MeterEvent event) {
    return new MeterEventsInput(Objects.requireNonNull(event, "event"));
  }

  /**
   * A batch of 1 to 500 events.
   *
   * @param events the events
   * @return the input
   */
  public static MeterEventsInput batch(List<MeterEvent> events) {
    if (events == null || events.isEmpty()) {
      throw new HsrcpayValidationException("a batch needs at least one event");
    }
    return new MeterEventsInput(Map.of("events", List.copyOf(events)));
  }

  /**
   * The wire form.
   *
   * @return the event, or {@code { events }} for a batch
   */
  @JsonValue
  public Object toJson() {
    return body;
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof MeterEventsInput that && that.body.equals(body);
  }

  @Override
  public int hashCode() {
    return body.hashCode();
  }

  @Override
  public String toString() {
    return "MeterEventsInput[" + body + "]";
  }
}
