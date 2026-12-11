package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.hsrcpay.internal.Json;
import com.hsrcpay.internal.Models;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * One search result.
 *
 * @param resource the category the hit belongs to
 * @param id id of the resource; payment providers have an {@code identifier} in {@code fields}
 *     instead
 * @param fields the other fields of the resource; their shape depends on {@code resource}
 */
public record SearchHit(
    SearchCategory resource, @Nullable String id, Map<String, JsonNode> fields) {

  /**
   * Copies the fields so the record stays immutable.
   *
   * @param resource the category
   * @param id the id, or {@code null}
   * @param fields the other fields
   */
  public SearchHit {
    Objects.requireNonNull(resource, "resource");
    fields = Models.map(fields);
  }

  /**
   * Reads a hit: {@code resource}, {@code id} and every other field at the top level.
   *
   * @param node the JSON object
   * @return the hit
   */
  @JsonCreator
  public static SearchHit fromJson(ObjectNode node) {
    JsonNode resource = node.get("resource");
    if (resource == null || !resource.isTextual()) {
      throw new IllegalArgumentException("a search hit needs a `resource`");
    }
    JsonNode id = node.get("id");
    Map<String, JsonNode> fields = new LinkedHashMap<>();
    for (Map.Entry<String, JsonNode> entry : node.properties()) {
      if (!entry.getKey().equals("resource") && !entry.getKey().equals("id")) {
        fields.put(entry.getKey(), entry.getValue());
      }
    }
    return new SearchHit(
        SearchCategory.of(resource.asText()),
        id == null || id.isNull() ? null : id.asText(),
        fields);
  }

  /**
   * The wire form.
   *
   * @return the JSON object
   */
  @JsonValue
  public ObjectNode toJson() {
    ObjectNode node = Json.MAPPER.createObjectNode().put("resource", resource.value());
    if (id != null) {
      node.put("id", id);
    }
    node.setAll(fields);
    return node;
  }
}
