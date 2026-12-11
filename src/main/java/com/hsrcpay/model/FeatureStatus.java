package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Lifecycle of a feature. */
public final class FeatureStatus extends ApiEnum {
  /** In use. */
  public static final FeatureStatus ACTIVE = new FeatureStatus("active");

  /** Retired: produces no entitlements. */
  public static final FeatureStatus ARCHIVED = new FeatureStatus("archived");

  private static final List<FeatureStatus> KNOWN = List.of(ACTIVE, ARCHIVED);

  private FeatureStatus(String value) {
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
  public static FeatureStatus of(String value) {
    for (FeatureStatus known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new FeatureStatus(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<FeatureStatus> values() {
    return KNOWN;
  }
}
