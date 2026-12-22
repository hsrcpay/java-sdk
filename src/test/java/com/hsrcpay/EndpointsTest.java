package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsrcpay.testing.MockServer;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

/**
 * Calls every method of {@link HsrcpayClient} and checks the request against endpoints.json, the
 * table that checks every generated server SDK. A method without a row fails.
 */
class EndpointsTest {
  private static final ObjectMapper JSON = HttpTransport.MAPPER;

  /** The class of each union value, by the row that sends it: the interface does not name it. */
  private static final Map<String, String> UNIONS =
      Map.of(
          "payment_methods.create", "CreatePaymentMethodParamsWallet",
          "products.features.set", "CreateEntitlementGrantParamsValueCapacity",
          "customers.entitlements.grants.create", "CreateEntitlementGrantParamsValueBoolean");

  private static JsonNode rows() throws Exception {
    try (InputStream in = EndpointsTest.class.getResourceAsStream("endpoints.json")) {
      return JSON.readTree(in);
    }
  }

  private static String plain(String name) {
    return name.replace("_", "").toLowerCase();
  }

  private static Method method(Class<?> type, String name) {
    return Arrays.stream(type.getDeclaredMethods())
        .filter(m -> Modifier.isPublic(m.getModifiers()) && plain(m.getName()).equals(plain(name)))
        .max(Comparator.comparingInt(Method::getParameterCount))
        .orElseThrow(() -> new AssertionError(type.getSimpleName() + " has no " + name));
  }

  /** A value of {@code type} from JSON: params are built with their builder, like a caller does. */
  private static Object value(JsonNode json, JavaType type, String union) throws Exception {
    Class<?> raw = type.getRawClass();
    if (raw.isInterface() && raw.getName().startsWith("com.hsrcpay.models.")) {
      raw = Class.forName("com.hsrcpay.models." + union);
    }
    if (Params.class.isAssignableFrom(raw)) {
      Object builder = raw.getMethod("builder").invoke(null);
      for (Map.Entry<String, JsonNode> field : json.properties()) {
        String key = field.getKey();
        Method setter =
            Arrays.stream(builder.getClass().getMethods())
                .filter(m -> m.getParameterCount() == 1 && plain(m.getName()).equals(plain(key)))
                .findFirst()
                .orElse(null);
        if (setter == null && (key.equals("type") || key.equals("kind"))) {
          continue; // the tag of a union value, added by its class
        }
        assertTrue(setter != null, raw.getSimpleName() + " has no " + key);
        JavaType item = JSON.constructType(setter.getGenericParameterTypes()[0]);
        setter.invoke(builder, value(field.getValue(), item, union));
      }
      return builder.getClass().getMethod("build").invoke(builder);
    }
    if (type.isCollectionLikeType() && json.isArray()) {
      List<Object> items = new ArrayList<>();
      for (JsonNode item : json) {
        items.add(value(item, type.getContentType(), union));
      }
      return items;
    }
    return JSON.convertValue(json, type);
  }

  private static JsonNode queryOnly(JsonNode row) {
    return arguments(JSON.createObjectNode().set("query", row.path("query")));
  }

  /** The query as the caller sees it: one value, or a list when the parameter repeats. */
  private static JsonNode arguments(JsonNode row) {
    var all = JSON.createObjectNode();
    row.path("query")
        .properties()
        .forEach(
            e ->
                all.set(e.getKey(), e.getValue().size() == 1 ? e.getValue().get(0) : e.getValue()));
    if (row.path("body").isObject()) {
      row.get("body").properties().forEach(e -> all.set(e.getKey(), e.getValue()));
    }
    return all;
  }

  private static Map<String, List<String>> query(String raw) {
    Map<String, List<String>> query = new TreeMap<>();
    if (raw != null) {
      for (String pair : raw.split("&")) {
        String[] parts = pair.split("=", 2);
        query
            .computeIfAbsent(parts[0], k -> new ArrayList<>())
            .add(URLDecoder.decode(parts[1], StandardCharsets.UTF_8));
      }
    }
    return query;
  }

  private static void check(JsonNode row) throws Exception {
    String id = row.get("id").asText();
    try (MockServer server = new MockServer()) {
      server.reply(200, "{\"data\":null}");
      Object target = HsrcpayClient.builder().apiKey("sk_test_1").baseUrl(server.url()).build();
      String[] path = row.get("call").asText().split("\\.");
      for (int i = 0; i < path.length - 1; i++) {
        target = method(target.getClass(), path[i]).invoke(target);
      }
      Method call = method(target.getClass(), path[path.length - 1]);
      Iterator<JsonNode> ids = row.get("ids").elements();
      List<Object> args = new ArrayList<>();
      JsonNode given = arguments(row);
      for (int i = 0; i < call.getParameterCount(); i++) {
        Class<?> type = call.getParameterTypes()[i];
        if (type == String.class) {
          args.add(ids.next().asText());
        } else if (type == RequestOptions.class) {
          args.add(null);
        } else if (type == Object.class) {
          args.add(row.get("body"));
          given = queryOnly(row);
        } else {
          boolean empty = given.isEmpty() && !row.has("body");
          args.add(empty ? null : value(given, JSON.constructType(type), UNIONS.get(id)));
        }
      }
      try {
        call.invoke(target, args.toArray());
      } catch (InvocationTargetException e) {
        throw new AssertionError(id + ": " + e.getCause(), e.getCause());
      }
      MockServer.Recorded request = server.only();
      assertEquals(row.get("method").asText(), request.method());
      assertEquals(row.get("path").asText(), request.path());
      Map<String, List<String>> want = new TreeMap<>();
      row.path("query")
          .properties()
          .forEach(
              e ->
                  want.put(
                      e.getKey(),
                      StreamSupport.stream(e.getValue().spliterator(), false)
                          .map(JsonNode::asText)
                          .toList()));
      assertEquals(want, query(request.query()));
      JsonNode sent = request.body().isEmpty() ? null : JSON.readTree(request.body());
      assertEquals(String.valueOf(normal(row.get("body"))), String.valueOf(normal(sent)));
    }
  }

  /** The value with sorted keys and every number as a double, so 250 equals 250.0. */
  private static Object normal(Object value) {
    if (value instanceof JsonNode node) {
      return normal(JSON.convertValue(node, Object.class));
    }
    if (value instanceof Map<?, ?> map) {
      Map<String, Object> out = new TreeMap<>();
      map.forEach((k, v) -> out.put((String) k, normal(v)));
      return out;
    }
    if (value instanceof List<?> list) {
      return list.stream().map(EndpointsTest::normal).toList();
    }
    return value instanceof Number number ? number.doubleValue() : value;
  }

  @TestFactory
  Stream<DynamicTest> everyEndpoint() throws Exception {
    return StreamSupport.stream(rows().spliterator(), false)
        .map(row -> DynamicTest.dynamicTest(row.get("id").asText(), () -> check(row)));
  }

  @Test
  void everyMethodHasARow() throws Exception {
    Set<String> covered = new HashSet<>();
    rows().forEach(row -> covered.add(plain(row.get("call").asText())));
    Set<String> missing = new TreeSet<>();
    walk(HsrcpayClient.class, "", covered, missing);
    assertEquals(Set.of(), missing);
  }

  private static void walk(Class<?> type, String prefix, Set<String> covered, Set<String> missing) {
    for (Method method : type.getDeclaredMethods()) {
      if (!Modifier.isPublic(method.getModifiers()) || Modifier.isStatic(method.getModifiers())) {
        continue;
      }
      String name = prefix + plain(method.getName());
      if (method.getReturnType().getSimpleName().endsWith("Service")) {
        walk(method.getReturnType(), name + ".", covered, missing);
      } else if (!prefix.isEmpty() && !covered.contains(name)) {
        missing.add(name);
      }
    }
  }
}
