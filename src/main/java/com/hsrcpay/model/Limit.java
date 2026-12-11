package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.hsrcpay.HsrcpayValidationException;
import java.util.OptionalLong;

/**
 * A whole-number limit, or no limit ({@code "unlimited"} on the wire).
 *
 * @param count the limit, or {@code -1} for unlimited
 */
public record Limit(long count) {
  /** No limit. */
  public static final Limit UNLIMITED = new Limit(-1);

  /**
   * Checks the value.
   *
   * @param count the limit, or {@code -1} for unlimited
   */
  public Limit {
    if (count < -1) {
      throw new HsrcpayValidationException("limit must not be negative");
    }
  }

  /**
   * At most {@code count} units.
   *
   * @param count the limit, not negative
   * @return the limit
   */
  public static Limit of(long count) {
    if (count < 0) {
      throw new HsrcpayValidationException("limit must not be negative");
    }
    return new Limit(count);
  }

  /**
   * Whether there is no limit.
   *
   * @return {@code true} for unlimited
   */
  public boolean isUnlimited() {
    return count == -1;
  }

  /**
   * The limit, when there is one.
   *
   * @return the count, or empty for unlimited
   */
  public OptionalLong value() {
    return isUnlimited() ? OptionalLong.empty() : OptionalLong.of(count);
  }

  /**
   * The wire form: a number or {@code "unlimited"}.
   *
   * @return the JSON value
   */
  @JsonValue
  public JsonNode toJson() {
    return isUnlimited()
        ? JsonNodeFactory.instance.textNode("unlimited")
        : JsonNodeFactory.instance.numberNode(count);
  }

  /**
   * Reads a number or {@code "unlimited"}.
   *
   * @param node the JSON value
   * @return the limit
   */
  @JsonCreator
  public static Limit fromJson(JsonNode node) {
    if (node.isTextual() && node.asText().equals("unlimited")) {
      return UNLIMITED;
    }
    if (node.isIntegralNumber() && node.canConvertToLong() && node.asLong() >= 0) {
      return new Limit(node.asLong());
    }
    throw new IllegalArgumentException("limit must be a number or \"unlimited\", got " + node);
  }
}
