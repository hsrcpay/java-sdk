package com.hsrcpay.testing;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.jspecify.annotations.Nullable;

/**
 * A local HTTP server for wire tests, on the JDK's built-in server. Replies are served in the order
 * they were queued; every request is recorded.
 */
public final class MockServer implements AutoCloseable {
  /** One queued reply. */
  public record Reply(int status, String body, Map<String, String> headers, Duration delay) {}

  /** One received request. */
  public record Recorded(
      String method,
      String path,
      @Nullable String query,
      Map<String, String> headers,
      String body) {
    /**
     * A header by name, ignoring case.
     *
     * @param name the header name
     * @return the value, or {@code null}
     */
    public @Nullable String header(String name) {
      return headers.get(name.toLowerCase(Locale.ROOT));
    }
  }

  private final HttpServer server;
  private final ExecutorService executor = Executors.newCachedThreadPool();
  private final ConcurrentLinkedQueue<Reply> replies = new ConcurrentLinkedQueue<>();
  private final List<Recorded> requests = new ArrayList<>();

  /** Starts a server on a free loopback port. */
  public MockServer() {
    try {
      server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
    server.createContext("/", this::handle);
    server.setExecutor(executor);
    server.start();
  }

  /**
   * The origin to use as the base URL.
   *
   * @return for example {@code http://127.0.0.1:51234}
   */
  public String url() {
    return "http://127.0.0.1:" + server.getAddress().getPort();
  }

  /**
   * Queues a JSON reply.
   *
   * @param status the status
   * @param body the body
   * @return this server
   */
  public MockServer reply(int status, String body) {
    return reply(status, body, Map.of());
  }

  /**
   * Queues a JSON reply with headers.
   *
   * @param status the status
   * @param body the body
   * @param headers extra headers
   * @return this server
   */
  public MockServer reply(int status, String body, Map<String, String> headers) {
    replies.add(new Reply(status, body, headers, Duration.ZERO));
    return this;
  }

  /**
   * Queues a reply that is sent after {@code delay}.
   *
   * @param delay the wait before answering
   * @param status the status
   * @param body the body
   * @return this server
   */
  public MockServer replyAfter(Duration delay, int status, String body) {
    replies.add(new Reply(status, body, Map.of(), delay));
    return this;
  }

  /**
   * Queues {@code {"success":true,"data":<data>}} with status 200.
   *
   * @param data the JSON of the data
   * @return this server
   */
  public MockServer data(String data) {
    return reply(200, "{\"success\":true,\"message\":\"OK\",\"data\":" + data + "}");
  }

  /**
   * The requests received so far, in order.
   *
   * @return a copy of the list
   */
  public synchronized List<Recorded> requests() {
    return List.copyOf(requests);
  }

  /**
   * The only request received.
   *
   * @return the request
   * @throws AssertionError when there was not exactly one
   */
  public synchronized Recorded only() {
    if (requests.size() != 1) {
      throw new AssertionError("expected one request, got " + requests.size() + ": " + requests);
    }
    return requests.get(0);
  }

  /**
   * The last request received.
   *
   * @return the request
   */
  public synchronized Recorded last() {
    if (requests.isEmpty()) {
      throw new AssertionError("no request was received");
    }
    return requests.get(requests.size() - 1);
  }

  /** Forgets the recorded requests and the queued replies. */
  public synchronized void reset() {
    requests.clear();
    replies.clear();
  }

  private void handle(HttpExchange exchange) throws IOException {
    Map<String, String> headers = new TreeMap<>();
    exchange
        .getRequestHeaders()
        .forEach((name, values) -> headers.put(name.toLowerCase(Locale.ROOT), values.get(0)));
    String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
    synchronized (this) {
      requests.add(
          new Recorded(
              exchange.getRequestMethod(),
              exchange.getRequestURI().getRawPath(),
              exchange.getRequestURI().getRawQuery(),
              headers,
              body));
    }
    Reply reply = replies.poll();
    if (reply == null) {
      reply =
          new Reply(
              500, "{\"success\":false,\"error\":\"no reply queued\"}", Map.of(), Duration.ZERO);
    }
    if (!reply.delay().isZero()) {
      try {
        Thread.sleep(reply.delay().toMillis());
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    }
    byte[] bytes = reply.body().getBytes(StandardCharsets.UTF_8);
    exchange.getResponseHeaders().set("Content-Type", "application/json");
    reply.headers().forEach((name, value) -> exchange.getResponseHeaders().set(name, value));
    try {
      exchange.sendResponseHeaders(reply.status(), bytes.length == 0 ? -1 : bytes.length);
      if (bytes.length > 0) {
        try (OutputStream out = exchange.getResponseBody()) {
          out.write(bytes);
        }
      }
    } catch (IOException e) {
      // The client gave up (timeout tests); nothing to do.
    } finally {
      exchange.close();
    }
  }

  @Override
  public void close() {
    server.stop(0);
    executor.shutdownNow();
  }
}
