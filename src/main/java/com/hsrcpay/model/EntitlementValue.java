package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.hsrcpay.internal.Json;
import java.util.Objects;
import java.util.Set;

/**
 * The value a feature grants, tagged by {@code type}: the kind must match the feature's {@code
 * kind}; the API checks that. Credit amounts, metered limits and thresholds are decimal strings
 * (such as {@code "1000.5"}), never floats.
 */
public sealed interface EntitlementValue
    permits EntitlementValue.BooleanValue,
        EntitlementValue.Config,
        EntitlementValue.Capacity,
        EntitlementValue.Metered,
        EntitlementValue.Rate,
        EntitlementValue.Credit,
        EntitlementValue.Unknown {

  /** The kinds this version of the SDK knows. */
  Set<String> KNOWN_KINDS = Set.of("boolean", "config", "capacity", "metered", "rate", "credit");

  /**
   * The {@code type} of the value, for example {@code metered}.
   *
   * @return the type
   */
  String type();

  /**
   * The wire form.
   *
   * @return the JSON object
   */
  @JsonValue
  JsonNode toJson();

  /**
   * A {@code boolean} feature: granted.
   *
   * @return the value
   */
  static EntitlementValue granted() {
    return BooleanValue.INSTANCE;
  }

  /**
   * A {@code config} feature.
   *
   * @param value the config value
   * @return the value
   */
  static EntitlementValue config(ConfigEntitlement value) {
    return new Config(value);
  }

  /**
   * A {@code capacity} feature.
   *
   * @param value the capacity value
   * @return the value
   */
  static EntitlementValue capacity(CapacityEntitlement value) {
    return new Capacity(value);
  }

  /**
   * A {@code metered} feature.
   *
   * @param value the metered value
   * @return the value
   */
  static EntitlementValue metered(MeteredEntitlement value) {
    return new Metered(value);
  }

  /**
   * A {@code rate} feature.
   *
   * @param value the rate value
   * @return the value
   */
  static EntitlementValue rate(RateEntitlement value) {
    return new Rate(value);
  }

  /**
   * A {@code credit} feature.
   *
   * @param value the credit value
   * @return the value
   */
  static EntitlementValue credit(CreditEntitlement value) {
    return new Credit(value);
  }

  /**
   * Reads a value. A kind this SDK does not know is kept as {@link Unknown}; a known kind with a
   * shape it cannot read fails, as the API never sends one.
   *
   * @param node the JSON object
   * @return the value
   */
  @JsonCreator
  static EntitlementValue fromJson(JsonNode node) {
    String type = node.path("type").asText("");
    if (!KNOWN_KINDS.contains(type)) {
      return new Unknown(node);
    }
    return switch (type) {
      case "boolean" -> BooleanValue.INSTANCE;
      case "config" -> new Config(read(node, ConfigEntitlement.class));
      case "capacity" -> new Capacity(read(node, CapacityEntitlement.class));
      case "metered" -> new Metered(read(node, MeteredEntitlement.class));
      case "rate" -> new Rate(read(node, RateEntitlement.class));
      default -> new Credit(read(node, CreditEntitlement.class));
    };
  }

  private static <T> T read(JsonNode node, Class<T> type) {
    return Json.MAPPER.convertValue(node, type);
  }

  private static JsonNode tagged(String type, Object value) {
    ObjectNode node = Json.MAPPER.createObjectNode().put("type", type);
    node.setAll((ObjectNode) Json.MAPPER.valueToTree(value));
    return node;
  }

  /** A {@code boolean} feature: granted. */
  final class BooleanValue implements EntitlementValue {
    static final BooleanValue INSTANCE = new BooleanValue();

    private BooleanValue() {}

    @Override
    public String type() {
      return "boolean";
    }

    @Override
    public JsonNode toJson() {
      return Json.MAPPER.createObjectNode().put("type", type());
    }

    @Override
    public String toString() {
      return "EntitlementValue.BooleanValue";
    }
  }

  /**
   * A {@code config} feature.
   *
   * @param value the config value
   */
  record Config(ConfigEntitlement value) implements EntitlementValue {
    /**
     * Checks the value.
     *
     * @param value the config value
     */
    public Config {
      Objects.requireNonNull(value, "value");
    }

    @Override
    public String type() {
      return "config";
    }

    @Override
    public JsonNode toJson() {
      return tagged(type(), value);
    }
  }

  /**
   * A {@code capacity} feature.
   *
   * @param value the capacity value
   */
  record Capacity(CapacityEntitlement value) implements EntitlementValue {
    /**
     * Checks the value.
     *
     * @param value the capacity value
     */
    public Capacity {
      Objects.requireNonNull(value, "value");
    }

    @Override
    public String type() {
      return "capacity";
    }

    @Override
    public JsonNode toJson() {
      return tagged(type(), value);
    }
  }

  /**
   * A {@code metered} feature.
   *
   * @param value the metered value
   */
  record Metered(MeteredEntitlement value) implements EntitlementValue {
    /**
     * Checks the value.
     *
     * @param value the metered value
     */
    public Metered {
      Objects.requireNonNull(value, "value");
    }

    @Override
    public String type() {
      return "metered";
    }

    @Override
    public JsonNode toJson() {
      return tagged(type(), value);
    }
  }

  /**
   * A {@code rate} feature.
   *
   * @param value the rate value
   */
  record Rate(RateEntitlement value) implements EntitlementValue {
    /**
     * Checks the value.
     *
     * @param value the rate value
     */
    public Rate {
      Objects.requireNonNull(value, "value");
    }

    @Override
    public String type() {
      return "rate";
    }

    @Override
    public JsonNode toJson() {
      return tagged(type(), value);
    }
  }

  /**
   * A {@code credit} feature.
   *
   * @param value the credit value
   */
  record Credit(CreditEntitlement value) implements EntitlementValue {
    /**
     * Checks the value.
     *
     * @param value the credit value
     */
    public Credit {
      Objects.requireNonNull(value, "value");
    }

    @Override
    public String type() {
      return "credit";
    }

    @Override
    public JsonNode toJson() {
      return tagged(type(), value);
    }
  }

  /**
   * A kind this version of the SDK does not know yet, kept as the API sent it.
   *
   * @param json the value as sent
   */
  record Unknown(JsonNode json) implements EntitlementValue {
    @Override
    public String type() {
      return json.path("type").asText("");
    }

    @Override
    public JsonNode toJson() {
      return json;
    }
  }
}
