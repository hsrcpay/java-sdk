package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import com.fasterxml.jackson.databind.JavaType;
import com.hsrcpay.internal.Json;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.testing.MockServer;
import com.hsrcpay.testing.Samples;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

/**
 * Calls every method of every service against a mock server and checks the HTTP method and path
 * against {@code endpoints.tsv}, the route table of the API reference. The reply is sample JSON
 * with every field set, so each result type is decoded in full.
 */
class EndpointsTest {
  private static final Pattern PLACEHOLDER = Pattern.compile("\\{(\\w+)}");
  private static final String SERVICE_PACKAGE = "com.hsrcpay.service.";

  private record Route(String http, String path) {}

  private static MockServer server;
  private static Transport transport;
  private static Map<String, Route> routes;

  @BeforeAll
  static void start() throws IOException {
    server = new MockServer();
    transport =
        new Transport(
            java.net.http.HttpClient.newHttpClient(),
            TestClients.SECRET_KEY,
            server.url(),
            Duration.ofSeconds(10),
            0,
            Duration.ZERO,
            duration -> {},
            () -> 0);
    routes = readRoutes();
  }

  @AfterAll
  static void stop() {
    server.close();
  }

  private static Map<String, Route> readRoutes() throws IOException {
    Map<String, Route> table = new LinkedHashMap<>();
    try (InputStream in = EndpointsTest.class.getResourceAsStream("endpoints.tsv");
        BufferedReader reader =
            new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
      String line;
      while ((line = reader.readLine()) != null) {
        if (line.isBlank() || line.startsWith("#")) {
          continue;
        }
        String[] cols = line.split("\t");
        table.put(cols[0] + "." + cols[1], new Route(cols[2], cols[3]));
      }
    }
    return table;
  }

  private static List<Class<?>> services() {
    Set<String> names = new TreeSet<>();
    routes.keySet().forEach(key -> names.add(key.substring(0, key.indexOf('.'))));
    List<Class<?>> classes = new ArrayList<>();
    for (String name : names) {
      try {
        classes.add(Class.forName(SERVICE_PACKAGE + name));
      } catch (ClassNotFoundException e) {
        throw new AssertionError("no service class " + name, e);
      }
    }
    return classes;
  }

  private static List<Method> callMethods(Class<?> service) {
    return Arrays.stream(service.getDeclaredMethods())
        .filter(m -> Modifier.isPublic(m.getModifiers()) && m.getReturnType() == Call.class)
        .sorted(Comparator.comparing(Method::getName).thenComparing(Method::toString))
        .toList();
  }

  private static Route routeOf(Class<?> service, Method method) {
    Route route = routes.get(service.getSimpleName() + "." + method.getName());
    if (route == null) {
      route = routes.get(service.getSimpleName() + "." + method.getName() + "With");
    }
    return route;
  }

  @Test
  void everyServiceMethodHasARoute() {
    List<String> missing = new ArrayList<>();
    for (Class<?> service : services()) {
      for (Method method : callMethods(service)) {
        if (routeOf(service, method) == null) {
          missing.add(service.getSimpleName() + "." + method.getName());
        }
      }
    }
    assertEquals(List.of(), missing, "service methods without a route in endpoints.tsv");
  }

  @Test
  void everyRouteHasAServiceMethod() throws ClassNotFoundException {
    List<String> missing = new ArrayList<>();
    for (String key : routes.keySet()) {
      String[] parts = key.split("\\.");
      Class<?> service = Class.forName(SERVICE_PACKAGE + parts[0]);
      boolean found =
          Arrays.stream(service.getMethods()).anyMatch(m -> m.getName().equals(parts[1]));
      if (!found) {
        missing.add(key);
      }
    }
    assertEquals(List.of(), missing, "routes without a service method");
  }

  @Test
  void everyServiceIsReachableFromAClient() {
    Set<Class<?>> reachable = new TreeSet<>(Comparator.comparing(Class::getName));
    collect(HsrcpayClient.class, reachable);
    collect(HsrcpayPublicClient.class, reachable);
    Set<String> unreachable = new TreeSet<>();
    for (Class<?> service : services()) {
      if (!reachable.contains(service)) {
        unreachable.add(service.getSimpleName());
      }
    }
    assertEquals(Set.of(), unreachable);
  }

  private static void collect(Class<?> type, Set<Class<?>> out) {
    for (Method method : type.getMethods()) {
      Class<?> result = method.getReturnType();
      if (result.getName().startsWith(SERVICE_PACKAGE) && out.add(result)) {
        collect(result, out);
      }
    }
  }

  @TestFactory
  Stream<DynamicTest> everyMethodSendsItsRouteAndDecodesTheReply() {
    List<DynamicTest> tests = new ArrayList<>();
    for (Class<?> service : services()) {
      for (Method method : callMethods(service)) {
        String name =
            service.getSimpleName()
                + "."
                + method.getName()
                + Arrays.stream(method.getParameterTypes())
                    .map(Class::getSimpleName)
                    .toList()
                    .toString()
                    .replace('[', '(')
                    .replace(']', ')');
        tests.add(DynamicTest.dynamicTest(name, () -> check(service, method)));
      }
    }
    return tests.stream();
  }

  private static void check(Class<?> serviceClass, Method method) throws Exception {
    Route route = routeOf(serviceClass, method);
    assertNotNull(route, "no route");
    Object service = serviceClass.getConstructor(Transport.class).newInstance(transport);

    Type[] parameters = method.getGenericParameterTypes();
    Object[] args = new Object[parameters.length];
    List<String> pathArgs = new ArrayList<>();
    for (int i = 0; i < parameters.length; i++) {
      if (parameters[i] == String.class) {
        String value = "arg_" + i;
        pathArgs.add(value);
        args[i] = value;
      } else {
        args[i] = Samples.argument(parameters[i], "x" + i);
      }
    }

    Type result = ((ParameterizedType) method.getGenericReturnType()).getActualTypeArguments()[0];
    JavaType resultType = Json.MAPPER.getTypeFactory().constructType(result);
    server.reset();
    if (resultType.getRawClass() == Void.class) {
      server.reply(200, "{\"success\":true,\"message\":\"OK\"}");
    } else if (resultType.getRawClass() == Page.class) {
      server.reply(200, Samples.json(resultType).toString());
    } else {
      server.data(Samples.json(resultType).toString());
    }

    Call<?> call = (Call<?>) method.invoke(service, args);
    Object value = call.execute();
    if (resultType.getRawClass() != Void.class) {
      assertNotNull(value);
      assertTrue(resultType.getRawClass().isInstance(value), "decoded " + value.getClass());
    }

    MockServer.Recorded request = server.only();
    assertEquals(route.http(), request.method());
    assertEquals(expectedPath(route.path(), pathArgs), request.path());
    if (!request.body().isEmpty()) {
      assertEquals("application/json", request.header("Content-Type"));
      Json.MAPPER.readTree(request.body());
    }
  }

  /** Fills the placeholders with the string arguments, in order. */
  private static String expectedPath(String template, List<String> args) {
    Matcher matcher = PLACEHOLDER.matcher(template);
    StringBuilder out = new StringBuilder();
    int index = 0;
    while (matcher.find()) {
      if (index >= args.size()) {
        fail("route " + template + " has more placeholders than string arguments " + args);
      }
      matcher.appendReplacement(out, args.get(index++));
    }
    matcher.appendTail(out);
    return out.toString();
  }
}
