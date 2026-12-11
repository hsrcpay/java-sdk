package com.hsrcpay.testing;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.hsrcpay.ApiEnum;
import com.hsrcpay.Params;
import com.hsrcpay.internal.Json;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.RecordComponent;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Builds sample JSON for any model type and sample arguments for any service method, by reflection.
 * Every field of a record is filled, so decoding the sample exercises every mapping.
 */
public final class Samples {
  private static final JsonNodeFactory NODES = JsonNodeFactory.instance;
  private static final TypeFactory TYPES = Json.MAPPER.getTypeFactory();
  private static final int MAX_DEPTH = 6;

  private Samples() {}

  /**
   * Sample JSON that decodes into {@code type}.
   *
   * @param type the target type
   * @return the JSON
   */
  public static JsonNode json(JavaType type) {
    return json(type, 0);
  }

  /**
   * Sample JSON that decodes into {@code type}.
   *
   * @param type the target type
   * @return the JSON
   */
  public static JsonNode json(Type type) {
    return json(TYPES.constructType(type), 0);
  }

  private static JsonNode json(JavaType type, int depth) {
    Class<?> raw = type.getRawClass();
    if (raw == String.class) {
      return NODES.textNode("s");
    }
    if (raw == long.class || raw == Long.class || raw == int.class || raw == Integer.class) {
      return NODES.numberNode(1);
    }
    if (raw == double.class || raw == Double.class || raw == BigDecimal.class) {
      return NODES.numberNode(1.5);
    }
    if (raw == boolean.class || raw == Boolean.class) {
      return NODES.booleanNode(true);
    }
    if (ApiEnum.class.isAssignableFrom(raw)) {
      return NODES.textNode(firstConstant(raw).map(ApiEnum::value).orElse("X"));
    }
    if (type.isCollectionLikeType()) {
      ArrayNode array = NODES.arrayNode();
      if (depth < MAX_DEPTH) {
        array.add(json(type.getContentType(), depth + 1));
      }
      return array;
    }
    if (type.isMapLikeType()) {
      ObjectNode map = NODES.objectNode();
      if (depth < MAX_DEPTH) {
        map.set("k", json(type.getContentType(), depth + 1));
      }
      return map;
    }
    if (raw == JsonNode.class || raw == Object.class || raw == ObjectNode.class) {
      return NODES.objectNode().put("k", "v");
    }
    if (raw.isRecord()) {
      ObjectNode object = NODES.objectNode();
      for (RecordComponent component : raw.getRecordComponents()) {
        JsonProperty property = component.getAccessor().getAnnotation(JsonProperty.class);
        String name = property != null ? property.value() : component.getName();
        boolean required = property != null && property.required();
        if (!required && depth >= MAX_DEPTH) {
          continue;
        }
        JavaType fieldType =
            TYPES.resolveMemberType(component.getGenericType(), type.getBindings());
        object.set(name, json(fieldType, depth + 1));
      }
      if (decodes(object, type)) {
        return object;
      }
    }
    // Hand-written union types: the first candidate shape that decodes.
    for (JsonNode candidate : candidates()) {
      if (decodes(candidate, type)) {
        return candidate;
      }
    }
    throw new AssertionError("no sample JSON decodes into " + type);
  }

  private static boolean decodes(JsonNode node, JavaType type) {
    try {
      Json.MAPPER.convertValue(node, type);
      return true;
    } catch (IllegalArgumentException e) {
      return false;
    }
  }

  private static List<JsonNode> candidates() {
    return List.of(
        NODES.objectNode().put("type", "card"),
        NODES.objectNode(),
        NODES.numberNode(1),
        NODES.textNode("s"),
        NODES.booleanNode(true),
        NODES.arrayNode());
  }

  /**
   * A sample value of {@code type}, for a method argument.
   *
   * @param type the parameter type
   * @param name a string to use for a {@code String}
   * @return the value
   */
  public static Object argument(Type type, String name) {
    JavaType javaType = TYPES.constructType(type);
    Class<?> raw = javaType.getRawClass();
    if (raw == String.class) {
      return name;
    }
    if (Params.class.isAssignableFrom(raw)) {
      return params(raw);
    }
    if (javaType.isCollectionLikeType()
        && Params.class.isAssignableFrom(javaType.getContentType().getRawClass())) {
      return List.of(params(javaType.getContentType().getRawClass()));
    }
    if (raw.isPrimitive()
        || raw == Long.class
        || raw == Integer.class
        || raw == Boolean.class
        || javaType.isContainerType()
        || !raw.getName().startsWith("com.hsrcpay.")) {
      return Json.MAPPER.convertValue(json(javaType), javaType);
    }
    Optional<Method> factory = factory(raw);
    if (factory.isPresent()) {
      return invoke(factory.get(), null);
    }
    return Json.MAPPER.convertValue(json(javaType), javaType);
  }

  /**
   * Builds params of {@code type} with every required argument filled in.
   *
   * @param type the params class
   * @return the params
   */
  public static Object params(Class<?> type) {
    Optional<Method> builder =
        Arrays.stream(type.getMethods())
            .filter(m -> Modifier.isStatic(m.getModifiers()) && m.getName().equals("builder"))
            .findFirst();
    if (builder.isPresent()) {
      Object b = invoke(builder.get(), null);
      try {
        return b.getClass().getMethod("build").invoke(b);
      } catch (ReflectiveOperationException e) {
        throw new AssertionError(e);
      }
    }
    return factory(type).map(m -> invoke(m, null)).orElseThrow();
  }

  private static Optional<Method> factory(Class<?> type) {
    return Arrays.stream(type.getMethods())
        .filter(m -> Modifier.isStatic(m.getModifiers()) && m.getReturnType() == type)
        .filter(m -> !m.getName().equals("of") && !m.getName().equals("fromJson"))
        .min(Comparator.comparingInt(Method::getParameterCount).thenComparing(Method::getName));
  }

  private static Object invoke(Method method, Object target) {
    Type[] types = method.getGenericParameterTypes();
    List<Object> args = new ArrayList<>();
    for (int i = 0; i < types.length; i++) {
      args.add(argument(types[i], "x" + i));
    }
    try {
      return method.invoke(target, args.toArray());
    } catch (ReflectiveOperationException e) {
      throw new AssertionError("cannot call " + method, e);
    }
  }

  private static Optional<ApiEnum> firstConstant(Class<?> type) {
    for (Field field : type.getFields()) {
      if (Modifier.isStatic(field.getModifiers()) && field.getType() == type) {
        try {
          return Optional.of((ApiEnum) field.get(null));
        } catch (IllegalAccessException e) {
          throw new AssertionError(e);
        }
      }
    }
    return Optional.empty();
  }

  /**
   * Sample JSON of a map, for readability in tests.
   *
   * @param entries key and value pairs
   * @return the JSON text
   */
  public static String object(Map<String, Object> entries) {
    return Json.MAPPER.valueToTree(entries).toString();
  }
}
