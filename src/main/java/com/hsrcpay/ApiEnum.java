package com.hsrcpay;

import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Objects;

/**
 * A string enum of the API that keeps working when the API adds a value.
 *
 * <p>Each subclass has one constant per known value and an {@code of(String)} factory. A value this
 * version of the SDK does not know yet is kept as is, so it can be read, logged and sent back.
 * Compare with {@link #equals}, never with {@code ==}.
 */
public abstract class ApiEnum {
  private final String value;

  /**
   * Creates a value.
   *
   * @param value the value as the API spells it
   */
  protected ApiEnum(String value) {
    this.value = Objects.requireNonNull(value, "value");
  }

  /**
   * The value as the API spells it.
   *
   * @return the value
   */
  @JsonValue
  public final String value() {
    return value;
  }

  @Override
  public final boolean equals(Object other) {
    return other != null && other.getClass() == getClass() && ((ApiEnum) other).value.equals(value);
  }

  @Override
  public final int hashCode() {
    return Objects.hash(getClass(), value);
  }

  @Override
  public final String toString() {
    return value;
  }
}
