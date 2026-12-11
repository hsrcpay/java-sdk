package com.hsrcpay;

import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * The parameters of one API call. Immutable; build one with the {@code builder()} of its class.
 *
 * <p>A field that was never set is left out of the request. Setters of fields the API also accepts
 * as {@code null} send an explicit {@code null} when given {@code null}; every other setter leaves
 * the field unset. Unlike models, parameters print only their field names, never values, because
 * they can carry card data.
 */
public abstract class Params {
  private final Map<String, @Nullable Object> values;
  private final Map<String, @Nullable Object> query;

  /**
   * Copies the fields of a builder.
   *
   * @param builder the builder
   */
  protected Params(Builder<?, ?> builder) {
    this.values = Collections.unmodifiableMap(new LinkedHashMap<>(builder.values));
    this.query = Collections.unmodifiableMap(new LinkedHashMap<>(builder.query));
  }

  /**
   * The fields sent as the JSON body, or as the query string of a {@code GET}, in the order they
   * were set.
   *
   * @return an unmodifiable map
   */
  @JsonValue
  public final Map<String, @Nullable Object> values() {
    return values;
  }

  /**
   * One field of {@link #values()}.
   *
   * @param key the wire name of the field
   * @return its value, or {@code null} when unset
   */
  public final @Nullable Object value(String key) {
    return values.get(key);
  }

  /**
   * The fields that always travel in the query string, such as {@code account_id} of a create call.
   *
   * @return an unmodifiable map
   */
  public final Map<String, @Nullable Object> queryValues() {
    return query;
  }

  /**
   * One field of {@link #queryValues()}.
   *
   * @param key the wire name of the field
   * @return its value, or {@code null} when unset
   */
  public final @Nullable Object query(String key) {
    return query.get(key);
  }

  /**
   * Checks that a required argument is set.
   *
   * @param <T> the argument type
   * @param value the value
   * @param name the argument name, for the message
   * @return the value
   * @throws HsrcpayValidationException when the value is {@code null}
   */
  protected static <T> T required(@Nullable T value, String name) {
    if (value == null) {
      throw new HsrcpayValidationException(name + " is required");
    }
    return value;
  }

  @Override
  public final boolean equals(Object other) {
    return other != null
        && other.getClass() == getClass()
        && ((Params) other).values.equals(values)
        && ((Params) other).query.equals(query);
  }

  @Override
  public final int hashCode() {
    return Objects.hash(getClass(), values, query);
  }

  @Override
  public final String toString() {
    return getClass().getSimpleName() + values.keySet() + (query.isEmpty() ? "" : query.keySet());
  }

  /**
   * Base of every parameter builder.
   *
   * @param <B> the builder type
   * @param <P> the parameters type
   */
  public abstract static class Builder<B extends Builder<B, P>, P extends Params> {
    private final Map<String, @Nullable Object> values = new LinkedHashMap<>();
    private final Map<String, @Nullable Object> query = new LinkedHashMap<>();

    /** Starts with every field unset. */
    protected Builder() {}

    /**
     * Sets a body field, or removes it when {@code value} is {@code null}.
     *
     * @param key the wire name
     * @param value the value
     * @return this builder
     */
    protected final B set(String key, @Nullable Object value) {
      if (value == null) {
        values.remove(key);
      } else {
        values.put(key, value);
      }
      return self();
    }

    /**
     * Sets a body field that may be sent as an explicit {@code null}.
     *
     * @param key the wire name
     * @param value the value, or {@code null} to send {@code null}
     * @return this builder
     */
    protected final B setNullable(String key, @Nullable Object value) {
      values.put(key, value);
      return self();
    }

    /**
     * Sets a query-string field, or removes it when {@code value} is {@code null}.
     *
     * @param key the wire name
     * @param value the value
     * @return this builder
     */
    protected final B setQuery(String key, @Nullable Object value) {
      if (value == null) {
        query.remove(key);
      } else {
        query.put(key, value);
      }
      return self();
    }

    /**
     * Sets a field this version of the SDK has no setter for yet. It is sent like the other fields;
     * {@code null} sends an explicit {@code null}.
     *
     * @param key the wire name, as in the API reference
     * @param value any value Jackson can write
     * @return this builder
     */
    public final B putExtra(String key, @Nullable Object value) {
      values.put(Objects.requireNonNull(key, "key"), value);
      return self();
    }

    /**
     * Builds the immutable parameters.
     *
     * @return the parameters
     */
    public abstract P build();

    @SuppressWarnings("unchecked")
    private B self() {
      return (B) this;
    }
  }
}
