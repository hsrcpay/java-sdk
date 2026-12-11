package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;
import org.jspecify.annotations.Nullable;

/**
 * The usage an entitlement check was decided on: a count for capacity features, a decimal string
 * for metered features (the usage of the period) and credit features (the spendable balance).
 *
 * @param json the value as the API sent it
 */
public record EntitlementUsage(JsonNode json) {
  /**
   * Reads the value.
   *
   * @param json the JSON value
   * @return the usage
   */
  @JsonCreator
  public static EntitlementUsage fromJson(JsonNode json) {
    return new EntitlementUsage(json);
  }

  /**
   * The wire form.
   *
   * @return the JSON value
   */
  @JsonValue
  public JsonNode toJson() {
    return json;
  }

  /**
   * Capacity features: the {@code current_usage} the caller gave.
   *
   * @return the count, or {@code null} when the usage is not a whole number
   */
  public @Nullable Long count() {
    return json.isIntegralNumber() && json.canConvertToLong() ? json.asLong() : null;
  }

  /**
   * Metered and credit features: the usage as a decimal string.
   *
   * @return the decimal string, or {@code null} when the usage is not a string
   */
  public @Nullable String decimal() {
    return json.isTextual() ? json.asText() : null;
  }
}
