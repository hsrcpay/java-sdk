package com.hsrcpay.internal;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.hsrcpay.ApiEnum;
import com.hsrcpay.HsrcpayValidationException;
import com.hsrcpay.Params;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import org.jspecify.annotations.Nullable;

/**
 * One API request. Building never throws: the first problem is kept and reported when the call
 * runs. Internal: not part of the public API.
 */
public final class Request {
  /** HTTP methods of the API. */
  public enum Method {
    /** {@code GET}. */
    GET,
    /** {@code POST}. */
    POST,
    /** {@code PUT}. */
    PUT,
    /** {@code PATCH}. */
    PATCH,
    /** {@code DELETE}. */
    DELETE;

    /** Repeating these never changes the outcome beyond the first success (RFC 9110). */
    boolean isSafeToRepeat() {
      return this == GET || this == PUT || this == DELETE;
    }
  }

  private final Method method;
  private final String path;
  private final List<String[]> query = new ArrayList<>();
  private byte @Nullable [] body;
  private boolean honorsIdempotencyKey;
  private boolean sendOnce;
  private @Nullable HsrcpayValidationException error;

  private Request(Method method, String... segments) {
    this.method = method;
    StringBuilder path = new StringBuilder();
    for (String segment : segments) {
      String trimmed = segment == null ? "" : segment.strip();
      if (trimmed.isEmpty()) {
        fail("an id argument is empty");
      }
      path.append('/').append(encodePathSegment(trimmed));
    }
    this.path = path.toString();
  }

  /**
   * A {@code GET} of the path made of {@code segments}. Each segment is trimmed, must not be empty
   * and is percent-encoded, so an id can never change the route.
   *
   * @param segments the path segments, for example {@code "v1", "payments", id}
   * @return the request
   */
  public static Request get(String... segments) {
    return new Request(Method.GET, segments);
  }

  /**
   * A {@code POST}; see {@link #get}.
   *
   * @param segments the path segments
   * @return the request
   */
  public static Request post(String... segments) {
    return new Request(Method.POST, segments);
  }

  /**
   * A {@code PUT}; see {@link #get}.
   *
   * @param segments the path segments
   * @return the request
   */
  public static Request put(String... segments) {
    return new Request(Method.PUT, segments);
  }

  /**
   * A {@code PATCH}; see {@link #get}.
   *
   * @param segments the path segments
   * @return the request
   */
  public static Request patch(String... segments) {
    return new Request(Method.PATCH, segments);
  }

  /**
   * A {@code DELETE}; see {@link #get}.
   *
   * @param segments the path segments
   * @return the request
   */
  public static Request delete(String... segments) {
    return new Request(Method.DELETE, segments);
  }

  /**
   * Adds every body field of {@code params} as a query parameter.
   *
   * <p>Absent values and {@code false} are left out: the API reads query flags with JavaScript
   * truthiness, so the string {@code "false"} would count as true. Every flag defaults to off.
   *
   * @param params the parameters, which must hold plain values only
   * @return this request
   */
  public Request query(Params params) {
    for (Map.Entry<String, @Nullable Object> entry : params.values().entrySet()) {
      queryParam(entry.getKey(), entry.getValue());
    }
    return this;
  }

  /**
   * Adds one query parameter when it has a value; {@code null} and {@code false} are left out.
   *
   * @param key the name
   * @param value a string, number, boolean or API enum
   * @return this request
   */
  public Request queryParam(String key, @Nullable Object value) {
    if (value == null || Boolean.FALSE.equals(value)) {
      return this;
    }
    String text;
    if (value instanceof String string) {
      text = string;
    } else if (value instanceof Boolean || value instanceof Number) {
      text = value.toString();
    } else if (value instanceof ApiEnum apiEnum) {
      text = apiEnum.value();
    } else {
      return fail("query parameter `" + key + "` must be a plain value");
    }
    query.add(new String[] {key, text});
    return this;
  }

  /**
   * The values of a list joined with commas, or {@code null} for an absent or empty list.
   *
   * @param value a list of strings or API enums
   * @return the joined values
   */
  public static @Nullable String joined(@Nullable Object value) {
    if (!(value instanceof Collection<?> values) || values.isEmpty()) {
      return null;
    }
    StringJoiner joiner = new StringJoiner(",");
    for (Object item : values) {
      joiner.add(item instanceof ApiEnum apiEnum ? apiEnum.value() : String.valueOf(item));
    }
    return joiner.toString();
  }

  /**
   * A flag the API reads as the strings {@code true} and {@code false}, where {@code false} has a
   * meaning of its own and must be sent.
   *
   * @param value the flag
   * @return {@code "true"}, {@code "false"} or {@code null}
   */
  public static @Nullable String flag(@Nullable Object value) {
    return value instanceof Boolean flag ? flag.toString() : null;
  }

  /**
   * Sets the JSON body.
   *
   * @param value the body: parameters, a map or a model
   * @return this request
   */
  public Request json(@Nullable Object value) {
    try {
      body = Json.MAPPER.writeValueAsBytes(value);
    } catch (JsonProcessingException e) {
      return fail("request body: " + e.getOriginalMessage());
    }
    return this;
  }

  /**
   * Marks an endpoint on which the API honors {@code Idempotency-Key}. Only there does a key make a
   * {@code POST} or {@code PATCH} safe to repeat.
   *
   * @return this request
   */
  public Request honorsIdempotencyKey() {
    honorsIdempotencyKey = true;
    return this;
  }

  /**
   * Marks a {@code PUT} or {@code DELETE} that is not safe to repeat, because every call has a new
   * effect. It is then sent once, like a {@code POST}.
   *
   * @return this request
   */
  public Request sendOnce() {
    sendOnce = true;
    return this;
  }

  private Request fail(String message) {
    if (error == null) {
      error = new HsrcpayValidationException(message);
    }
    return this;
  }

  Method method() {
    return method;
  }

  /**
   * The encoded path, such as {@code /v1/payments/pmt_1}.
   *
   * @return the path
   */
  public String path() {
    return path;
  }

  /**
   * The encoded query string without {@code ?}, empty when there is none.
   *
   * @return the query string
   */
  public String queryString() {
    StringJoiner joiner = new StringJoiner("&");
    for (String[] pair : query) {
      joiner.add(encodeQueryComponent(pair[0]) + "=" + encodeQueryComponent(pair[1]));
    }
    return joiner.toString();
  }

  byte @Nullable [] body() {
    return body;
  }

  @Nullable HsrcpayValidationException error() {
    return error;
  }

  /**
   * Whether the request may be sent again after a failure.
   *
   * @param hasIdempotencyKey whether the call carries an idempotency key
   * @return whether repeating cannot have a second effect
   */
  boolean canRetry(boolean hasIdempotencyKey) {
    return !sendOnce && (method.isSafeToRepeat() || (honorsIdempotencyKey && hasIdempotencyKey));
  }

  /** Everything except the characters {@code encodeURIComponent} leaves alone. */
  static String encodePathSegment(String segment) {
    StringBuilder out = new StringBuilder();
    for (byte b : segment.getBytes(StandardCharsets.UTF_8)) {
      int c = b & 0xff;
      if ((c >= 'a' && c <= 'z')
          || (c >= 'A' && c <= 'Z')
          || (c >= '0' && c <= '9')
          || c == '-'
          || c == '_'
          || c == '.'
          || c == '~') {
        out.append((char) c);
      } else {
        out.append('%').append(HEX[c >> 4]).append(HEX[c & 0xf]);
      }
    }
    return out.toString();
  }

  static String encodeQueryComponent(String value) {
    return encodePathSegment(value);
  }

  private static final char[] HEX = "0123456789ABCDEF".toCharArray();

  @Override
  public String toString() {
    // Bodies can hold card data, so only the route is shown.
    return "Request[" + method + " " + path + "]";
  }
}
