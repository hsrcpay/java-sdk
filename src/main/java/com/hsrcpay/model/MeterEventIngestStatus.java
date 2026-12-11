package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Result of one ingested event. */
public final class MeterEventIngestStatus extends ApiEnum {
  /** Stored and queued for processing. */
  public static final MeterEventIngestStatus ACCEPTED = new MeterEventIngestStatus("accepted");

  /** An event with the same {@code identifier} is already stored; not counted again. */
  public static final MeterEventIngestStatus DUPLICATE = new MeterEventIngestStatus("duplicate");

  /** Not stored; see {@code error}. */
  public static final MeterEventIngestStatus INVALID = new MeterEventIngestStatus("invalid");

  private static final List<MeterEventIngestStatus> KNOWN = List.of(ACCEPTED, DUPLICATE, INVALID);

  private MeterEventIngestStatus(String value) {
    super(value);
  }

  /**
   * The constant for {@code value}, or a new instance that keeps a value this version of the SDK
   * does not know yet.
   *
   * @param value the value as the API spells it
   * @return the matching constant, or an unknown value
   */
  @JsonCreator
  public static MeterEventIngestStatus of(String value) {
    for (MeterEventIngestStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new MeterEventIngestStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<MeterEventIngestStatus> values() {
    return KNOWN;
  }
}
