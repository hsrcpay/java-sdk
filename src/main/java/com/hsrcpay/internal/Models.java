package com.hsrcpay.internal;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.HsrcpayValidationException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Helpers of the generated models. Internal: not part of the public API. */
public final class Models {
  private Models() {}

  /**
   * An unmodifiable copy that keeps the order; {@code null} becomes an empty list.
   *
   * @param <T> the element type
   * @param list the list to copy
   * @return an unmodifiable list
   */
  public static <T> List<T> list(@Nullable List<T> list) {
    return list == null ? List.of() : Collections.unmodifiableList(new ArrayList<>(list));
  }

  /**
   * An unmodifiable copy that keeps the order; {@code null} becomes an empty map.
   *
   * @param <K> the key type
   * @param <V> the value type
   * @param map the map to copy
   * @return an unmodifiable map
   */
  public static <K, V> Map<K, V> map(@Nullable Map<K, V> map) {
    return map == null ? Map.of() : Collections.unmodifiableMap(new LinkedHashMap<>(map));
  }

  /**
   * Reads a JSON value as {@code type}.
   *
   * @param <T> the type
   * @param json the value
   * @param type the class to read
   * @return the value
   * @throws IllegalArgumentException when the value has another shape
   */
  public static <T> T read(JsonNode json, Class<T> type) {
    return Json.MAPPER.convertValue(json, type);
  }

  /**
   * Reads a JSON array as a list of {@code type}.
   *
   * @param <T> the element type
   * @param json the array
   * @param type the element class
   * @return an unmodifiable list
   * @throws IllegalArgumentException when the value has another shape
   */
  public static <T> List<T> readList(@Nullable JsonNode json, Class<T> type) {
    if (json == null || json.isNull() || json.isMissingNode()) {
      return List.of();
    }
    return list(
        Json.MAPPER.convertValue(
            json, Json.MAPPER.getTypeFactory().constructCollectionType(List.class, type)));
  }

  /**
   * Checks that a required field is set.
   *
   * @param <T> the field type
   * @param value the value
   * @param name the field name, for the message
   * @return the value
   * @throws HsrcpayValidationException when the value is {@code null}
   */
  public static <T> T required(@Nullable T value, String name) {
    if (value == null) {
      throw new HsrcpayValidationException(name + " is required");
    }
    return value;
  }

  /**
   * {@code ***} for a set secret, {@code null} otherwise.
   *
   * @param value the secret
   * @return the masked value
   */
  public static @Nullable String mask(@Nullable Object value) {
    return value == null ? null : "***";
  }

  /**
   * A card number reduced to its last four digits, and only when it is long enough to stay
   * unidentifiable.
   *
   * @param pan the card number
   * @return the masked number
   */
  public static String maskPan(@Nullable String pan) {
    if (pan == null) {
      return "null";
    }
    StringBuilder digits = new StringBuilder();
    for (int i = 0; i < pan.length(); i++) {
      char c = pan.charAt(i);
      if (c >= '0' && c <= '9') {
        digits.append(c);
      }
    }
    return digits.length() >= 12 ? "****" + digits.substring(digits.length() - 4) : "****";
  }
}
