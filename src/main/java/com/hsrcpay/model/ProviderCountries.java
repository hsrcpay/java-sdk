package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Json;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Where a provider operates: a list of ISO 3166-1 alpha-2 country codes, or a scope name. The API
 * sends the scope {@code "global"} for providers that serve every country.
 *
 * @param countries the countries served, or {@code null} for a scope
 * @param scope the scope name, or {@code null} for a list of countries
 */
public record ProviderCountries(@Nullable List<String> countries, @Nullable String scope) {
  /**
   * Copies the list so the value stays immutable.
   *
   * @param countries the countries served, or {@code null}
   * @param scope the scope name, or {@code null}
   */
  public ProviderCountries {
    countries = countries == null ? null : Collections.unmodifiableList(new ArrayList<>(countries));
  }

  /**
   * Whether the provider serves every country.
   *
   * @return {@code true} for the scope {@code global}
   */
  public boolean isGlobal() {
    return "global".equals(scope);
  }

  /**
   * Reads a list or a scope.
   *
   * @param node the JSON value
   * @return the countries
   */
  @JsonCreator
  public static ProviderCountries fromJson(JsonNode node) {
    if (node.isTextual()) {
      return new ProviderCountries(null, node.asText());
    }
    if (node.isArray()) {
      List<String> countries = new ArrayList<>();
      for (JsonNode item : node) {
        if (!item.isTextual()) {
          throw new IllegalArgumentException("countries must be strings, got " + item);
        }
        countries.add(item.asText());
      }
      return new ProviderCountries(countries, null);
    }
    throw new IllegalArgumentException("countries must be a list or a scope, got " + node);
  }

  /**
   * The wire form.
   *
   * @return the JSON value
   */
  @JsonValue
  public JsonNode toJson() {
    return countries != null
        ? Json.MAPPER.valueToTree(countries)
        : Json.MAPPER.getNodeFactory().textNode(scope);
  }
}
