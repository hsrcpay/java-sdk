package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Credentials of a provider connection: a JSON object whose keys the provider defines (see {@code
 * credentials_fields} of the catalog entry). Immutable. Its {@link #toString()} shows the keys,
 * never the values.
 */
public final class ProviderCredentials {
  private final Map<String, @Nullable Object> fields;

  private ProviderCredentials(Map<String, @Nullable Object> fields) {
    this.fields = Collections.unmodifiableMap(new LinkedHashMap<>(fields));
  }

  /**
   * No field.
   *
   * @return empty credentials
   */
  public static ProviderCredentials empty() {
    return new ProviderCredentials(Map.of());
  }

  /**
   * Credentials from a map.
   *
   * @param fields the fields
   * @return the credentials
   */
  public static ProviderCredentials of(Map<String, ?> fields) {
    return new ProviderCredentials(new LinkedHashMap<>(Objects.requireNonNull(fields, "fields")));
  }

  /**
   * A copy with one more field.
   *
   * @param key the field name
   * @param value the value
   * @return the new credentials
   */
  public ProviderCredentials with(String key, @Nullable Object value) {
    Map<String, @Nullable Object> copy = new LinkedHashMap<>(fields);
    copy.put(Objects.requireNonNull(key, "key"), value);
    return new ProviderCredentials(copy);
  }

  /**
   * The fields.
   *
   * @return an unmodifiable map
   */
  @JsonValue
  public Map<String, @Nullable Object> asMap() {
    return fields;
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof ProviderCredentials that && that.fields.equals(fields);
  }

  @Override
  public int hashCode() {
    return fields.hashCode();
  }

  @Override
  public String toString() {
    StringBuilder text = new StringBuilder("ProviderCredentials{");
    String separator = "";
    for (String key : fields.keySet()) {
      text.append(separator).append(key).append("=***");
      separator = ", ";
    }
    return text.append('}').toString();
  }
}
