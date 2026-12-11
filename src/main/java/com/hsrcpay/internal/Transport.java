package com.hsrcpay.internal;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.HsrcpayApiException;
import com.hsrcpay.HsrcpayConnectionException;
import com.hsrcpay.HsrcpayException;
import com.hsrcpay.HsrcpayResponseException;
import com.hsrcpay.HsrcpayTimeoutException;
import com.hsrcpay.HsrcpayValidationException;
import com.hsrcpay.Version;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.DoubleSupplier;
import org.jspecify.annotations.Nullable;

/**
 * Sends requests: authentication, the retry loop and the mapping of replies to results. Shared by
 * every service of a client. Internal: not part of the public API and may change in any release.
 */
public final class Transport {
  /** Statuses that can succeed when the same call is repeated unchanged. */
  public static final Set<Integer> RETRYABLE_STATUS = Set.of(429, 502, 503, 504);

  /**
   * Longest wait between two attempts. A longer {@code Retry-After} is not waited for; the error is
   * returned instead.
   */
  static final Duration MAX_BACKOFF = Duration.ofSeconds(8);

  private static final int MAX_IDEMPOTENCY_KEY_LENGTH = 255;
  private static final int MAX_ERROR_SNIPPET = 200;
  private static final String USER_AGENT = "hsrcpay-java/" + Version.SDK_VERSION;

  /** Waits between attempts. Replaced in tests so retries run instantly. */
  public interface Sleeper {
    /**
     * Blocks for {@code duration}.
     *
     * @param duration how long to wait
     * @throws InterruptedException when the thread is interrupted
     */
    void sleep(Duration duration) throws InterruptedException;
  }

  /** What a reply is decoded into. */
  public enum Shape {
    /** The {@code data} of the success envelope. */
    DATA,
    /** The whole body of a list endpoint. */
    PAGE,
    /** Nothing. */
    EMPTY
  }

  /**
   * Settings of one call that override the client settings.
   *
   * @param timeout timeout of each attempt, or {@code null} for the client setting
   * @param maxRetries retry budget, or {@code null} for the client setting
   * @param idempotencyKey the {@code Idempotency-Key} header, or {@code null}
   */
  public record CallOptions(
      @Nullable Duration timeout, @Nullable Integer maxRetries, @Nullable String idempotencyKey) {
    /** No override. */
    public static final CallOptions NONE = new CallOptions(null, null, null);
  }

  private final HttpClient http;
  private final String apiKey;
  private final @Nullable String authorization;
  private final String baseUrl;
  private final Duration timeout;
  private final int maxRetries;
  private final Duration retryDelay;
  private final Sleeper sleeper;
  private final DoubleSupplier random;
  private final @Nullable Executor delayExecutor;

  /**
   * Creates a transport. Used by the client builders, which check the arguments first.
   *
   * @param http the HTTP client
   * @param apiKey the API key or access token; empty for endpoints that take no bearer credential
   * @param baseUrl the API origin, without a trailing slash
   * @param timeout timeout of each attempt
   * @param maxRetries retry budget
   * @param retryDelay base delay of the backoff
   * @param sleeper waits between attempts of a blocking call
   * @param random jitter source, a value in {@code [0, 1)}
   */
  public Transport(
      HttpClient http,
      String apiKey,
      String baseUrl,
      Duration timeout,
      int maxRetries,
      Duration retryDelay,
      Sleeper sleeper,
      DoubleSupplier random) {
    this.http = http;
    this.apiKey = apiKey;
    this.authorization = apiKey.isEmpty() ? null : "Bearer " + apiKey;
    this.baseUrl = baseUrl;
    this.timeout = timeout;
    this.maxRetries = maxRetries;
    this.retryDelay = retryDelay;
    this.sleeper = sleeper;
    this.random = random;
    this.delayExecutor = http.executor().orElse(null);
  }

  /**
   * The API key or access token.
   *
   * @return the key
   */
  public String apiKey() {
    return apiKey;
  }

  /**
   * The API origin.
   *
   * @return the base URL
   */
  public String baseUrl() {
    return baseUrl;
  }

  // -------------------------------------------------------------------------------------------
  // blocking
  // -------------------------------------------------------------------------------------------

  /**
   * Sends {@code request} and decodes the reply, retrying where that is safe.
   *
   * @param <T> the result type
   * @param request the request
   * @param options the call settings
   * @param shape what to decode
   * @param type the result type, ignored for {@link Shape#EMPTY}
   * @return the decoded result
   * @throws HsrcpayException on any failure
   */
  public <T> T send(Request request, CallOptions options, Shape shape, @Nullable JavaType type) {
    Plan plan = plan(request, options);
    int attempt = 0;
    while (true) {
      Duration wait;
      try {
        Reply reply = attempt(plan);
        wait = nextWait(reply, attempt, plan.maxRetries);
        if (wait == null) {
          return finish(reply, shape, type);
        }
      } catch (HsrcpayConnectionException failure) {
        if (attempt >= plan.maxRetries) {
          throw failure;
        }
        wait = backoff(attempt);
      }
      try {
        sleeper.sleep(wait);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new HsrcpayConnectionException("interrupted while waiting to retry", e);
      }
      attempt++;
    }
  }

  private Reply attempt(Plan plan) {
    try {
      HttpResponse<byte[]> response =
          http.send(plan.httpRequest, HttpResponse.BodyHandlers.ofByteArray());
      return Reply.of(response);
    } catch (HttpTimeoutException e) {
      throw new HsrcpayTimeoutException(plan.timeout, e);
    } catch (IOException e) {
      throw new HsrcpayConnectionException(describe(e), e);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new HsrcpayConnectionException("interrupted while waiting for the response", e);
    }
  }

  // -------------------------------------------------------------------------------------------
  // asynchronous
  // -------------------------------------------------------------------------------------------

  /**
   * The asynchronous form of {@link #send}. The future fails with an {@link HsrcpayException}.
   *
   * @param <T> the result type
   * @param request the request
   * @param options the call settings
   * @param shape what to decode
   * @param type the result type, ignored for {@link Shape#EMPTY}
   * @return the future result
   */
  public <T> CompletableFuture<T> sendAsync(
      Request request, CallOptions options, Shape shape, @Nullable JavaType type) {
    Plan plan;
    try {
      plan = plan(request, options);
    } catch (HsrcpayException e) {
      return CompletableFuture.failedFuture(e);
    }
    return attemptAsync(plan, 0, shape, type);
  }

  private <T> CompletableFuture<T> attemptAsync(
      Plan plan, int attempt, Shape shape, @Nullable JavaType type) {
    return http.sendAsync(plan.httpRequest, HttpResponse.BodyHandlers.ofByteArray())
        .handle(
            (response, error) -> {
              Duration wait;
              if (error != null) {
                HsrcpayException failure = asFailure(unwrap(error), plan.timeout);
                if (attempt >= plan.maxRetries) {
                  return CompletableFuture.<T>failedFuture(failure);
                }
                wait = backoff(attempt);
              } else {
                Reply reply = Reply.of(response);
                wait = nextWait(reply, attempt, plan.maxRetries);
                if (wait == null) {
                  try {
                    return CompletableFuture.completedFuture(this.<T>finish(reply, shape, type));
                  } catch (HsrcpayException e) {
                    return CompletableFuture.<T>failedFuture(e);
                  }
                }
              }
              Executor delayed =
                  delayExecutor == null
                      ? CompletableFuture.delayedExecutor(wait.toNanos(), TimeUnit.NANOSECONDS)
                      : CompletableFuture.delayedExecutor(
                          wait.toNanos(), TimeUnit.NANOSECONDS, delayExecutor);
              return CompletableFuture.supplyAsync(() -> null, delayed)
                  .thenCompose(ignored -> this.<T>attemptAsync(plan, attempt + 1, shape, type));
            })
        .thenCompose(future -> future);
  }

  private static Throwable unwrap(Throwable error) {
    Throwable current = error;
    while (current instanceof CompletionException && current.getCause() != null) {
      current = current.getCause();
    }
    return current;
  }

  private static HsrcpayException asFailure(Throwable error, Duration timeout) {
    if (error instanceof HsrcpayException hsrcpay) {
      return hsrcpay;
    }
    if (error instanceof HttpTimeoutException) {
      return new HsrcpayTimeoutException(timeout, error);
    }
    return new HsrcpayConnectionException(describe(error), error);
  }

  // -------------------------------------------------------------------------------------------
  // shared
  // -------------------------------------------------------------------------------------------

  private record Plan(HttpRequest httpRequest, Duration timeout, int maxRetries) {}

  private Plan plan(Request request, CallOptions options) {
    HsrcpayValidationException error = request.error();
    if (error != null) {
      throw error;
    }
    String idempotencyKey = options.idempotencyKey();
    if (idempotencyKey != null) {
      validateIdempotencyKey(idempotencyKey);
    }
    Duration attemptTimeout = options.timeout() != null ? options.timeout() : timeout;
    if (attemptTimeout.isZero() || attemptTimeout.isNegative()) {
      throw new HsrcpayValidationException("timeout must be greater than zero");
    }
    int retries = 0;
    if (request.canRetry(idempotencyKey != null)) {
      retries = options.maxRetries() != null ? options.maxRetries() : maxRetries;
      if (retries < 0) {
        throw new HsrcpayValidationException("maxRetries must not be negative");
      }
    }

    String query = request.queryString();
    URI uri = URI.create(baseUrl + request.path() + (query.isEmpty() ? "" : "?" + query));
    byte[] body = request.body();
    HttpRequest.BodyPublisher publisher =
        body == null
            ? HttpRequest.BodyPublishers.noBody()
            : HttpRequest.BodyPublishers.ofByteArray(body);
    HttpRequest.Builder builder =
        HttpRequest.newBuilder(uri)
            .method(request.method().name(), publisher)
            .timeout(attemptTimeout)
            .header("Accept", "application/json")
            .header("User-Agent", USER_AGENT);
    if (authorization != null) {
      builder.header("Authorization", authorization);
    }
    if (body != null) {
      builder.header("Content-Type", "application/json");
    }
    if (idempotencyKey != null) {
      builder.header("Idempotency-Key", idempotencyKey);
    }
    return new Plan(builder.build(), attemptTimeout, retries);
  }

  /** The wait before the next attempt, or {@code null} when {@code reply} is the result. */
  private @Nullable Duration nextWait(Reply reply, int attempt, int budget) {
    boolean retry = RETRYABLE_STATUS.contains(reply.status) && attempt < budget;
    Duration retryAfter = reply.retryAfter;
    if (retryAfter != null && retryAfter.compareTo(MAX_BACKOFF) > 0) {
      // The server asked for more patience than a retry loop should have: report it instead.
      return null;
    }
    if (!retry) {
      return null;
    }
    return retryAfter != null ? retryAfter : backoff(attempt);
  }

  /** {@code retryDelay * 2^attempt} plus up to one {@code retryDelay} of jitter, capped. */
  Duration backoff(int attempt) {
    long base = retryDelay.toNanos();
    double factor = Math.pow(2, Math.min(attempt, 30));
    double nanos = base * factor + base * random.getAsDouble();
    if (Double.isNaN(nanos) || nanos >= MAX_BACKOFF.toNanos()) {
      return MAX_BACKOFF;
    }
    return Duration.ofNanos((long) nanos);
  }

  /** The key is sent as a header: 1 to 255 printable ASCII characters without outer spaces. */
  static void validateIdempotencyKey(String key) {
    if (key.isEmpty() || key.codePointCount(0, key.length()) > MAX_IDEMPOTENCY_KEY_LENGTH) {
      throw new HsrcpayValidationException("idempotencyKey must be 1 to 255 characters");
    }
    for (int i = 0; i < key.length(); i++) {
      char c = key.charAt(i);
      if (c < 0x20 || c > 0x7e) {
        throw new HsrcpayValidationException(
            "idempotencyKey must be printable ASCII without leading or trailing spaces");
      }
    }
    if (!key.strip().equals(key)) {
      throw new HsrcpayValidationException(
          "idempotencyKey must be printable ASCII without leading or trailing spaces");
    }
  }

  private <T> T finish(Reply reply, Shape shape, @Nullable JavaType type) {
    if (reply.status < 200 || reply.status >= 300) {
      throw apiError(reply);
    }
    if (shape == Shape.EMPTY || type == null) {
      return null;
    }
    try {
      if (shape == Shape.PAGE) {
        return Json.MAPPER.readValue(reply.body, type);
      }
      JsonNode root = Json.MAPPER.readTree(reply.body);
      if (root == null || !root.isObject() || !root.has("data")) {
        throw new HsrcpayResponseException("the response has no `data` field", null);
      }
      return Json.MAPPER.convertValue(root.get("data"), type);
    } catch (IOException | IllegalArgumentException e) {
      throw new HsrcpayResponseException(describe(e), e);
    }
  }

  /** Maps a non-2xx reply to the API error, reading every error body shape the API sends. */
  static HsrcpayApiException apiError(Reply reply) {
    String fallback = reasonPhrase(reply.status);
    JsonNode body = null;
    try {
      body = reply.body.length == 0 ? null : Json.MAPPER.readTree(reply.body);
    } catch (IOException e) {
      body = null;
    }
    if (body == null || body.isMissingNode()) {
      String text = new String(reply.body, StandardCharsets.UTF_8).strip();
      String snippet =
          text.codePointCount(0, text.length()) > MAX_ERROR_SNIPPET
              ? text.substring(0, text.offsetByCodePoints(0, MAX_ERROR_SNIPPET))
              : text;
      return new HsrcpayApiException(
          reply.status,
          snippet.isEmpty() ? fallback : snippet,
          null,
          null,
          null,
          null,
          reply.requestId,
          reply.retryAfter);
    }
    // `error` is an object in the standard envelope, and a plain string on an unexpected 500.
    JsonNode envelope = body.path("error").isObject() ? body.get("error") : null;
    JsonNode details = envelope == null ? null : envelope.get("details");
    if (details != null && details.isNull()) {
      details = null;
    }
    // A few endpoints refuse with a bare `{ code, field? }` body instead of the envelope.
    String bareCode = text(body.get("code"));
    String field = text(body.get("field"));
    String errorCode =
        bareCode != null ? bareCode : text(details == null ? null : details.get("code"));
    String message =
        first(
            text(envelope == null ? null : envelope.get("message")),
            text(body.get("message")),
            text(body.get("error")),
            errorCode,
            fallback);
    if (details == null && field != null) {
      details = Json.MAPPER.createObjectNode().put("field", field);
    }
    Long code = null;
    if (envelope != null && envelope.path("code").isIntegralNumber()) {
      code = envelope.get("code").asLong();
    }
    return new HsrcpayApiException(
        reply.status, message, code, errorCode, details, body, reply.requestId, reply.retryAfter);
  }

  private static @Nullable String text(@Nullable JsonNode node) {
    return node != null && node.isTextual() && !node.asText().isEmpty() ? node.asText() : null;
  }

  @SafeVarargs
  private static <T> T first(@Nullable T... values) {
    for (T value : values) {
      if (value != null) {
        return value;
      }
    }
    throw new IllegalStateException("no value");
  }

  /** {@code Retry-After} in seconds. The API never sends the HTTP-date form. */
  static @Nullable Duration parseRetryAfter(@Nullable String value) {
    if (value == null) {
      return null;
    }
    try {
      double seconds = Double.parseDouble(value.strip());
      if (Double.isFinite(seconds) && seconds >= 0) {
        return Duration.ofNanos((long) (seconds * 1_000_000_000L));
      }
    } catch (NumberFormatException e) {
      return null;
    }
    return null;
  }

  private static String describe(Throwable error) {
    StringBuilder text = new StringBuilder(String.valueOf(error));
    Throwable cause = error.getCause();
    while (cause != null && cause != cause.getCause()) {
      text.append(": ").append(cause);
      cause = cause.getCause();
    }
    return text.toString();
  }

  static String reasonPhrase(int status) {
    return switch (status) {
      case 400 -> "Bad Request";
      case 401 -> "Unauthorized";
      case 403 -> "Forbidden";
      case 404 -> "Not Found";
      case 409 -> "Conflict";
      case 422 -> "Unprocessable Entity";
      case 429 -> "Too Many Requests";
      case 500 -> "Internal Server Error";
      case 502 -> "Bad Gateway";
      case 503 -> "Service Unavailable";
      case 504 -> "Gateway Timeout";
      default -> "Request failed";
    };
  }

  /** A received reply. */
  static final class Reply {
    final int status;
    final @Nullable String requestId;
    final @Nullable Duration retryAfter;
    final byte[] body;

    Reply(int status, @Nullable String requestId, @Nullable Duration retryAfter, byte[] body) {
      this.status = status;
      this.requestId = requestId;
      this.retryAfter = retryAfter;
      this.body = body;
    }

    static Reply of(HttpResponse<byte[]> response) {
      Optional<String> requestId = response.headers().firstValue("x-request-id");
      Optional<String> retryAfter = response.headers().firstValue("retry-after");
      byte[] body = response.body() == null ? new byte[0] : response.body();
      return new Reply(
          response.statusCode(),
          requestId.orElse(null),
          parseRetryAfter(retryAfter.orElse(null)),
          body);
    }
  }

  @Override
  public String toString() {
    return "Transport[apiKey=" + ApiKeys.masked(apiKey) + ", baseUrl=" + baseUrl + "]";
  }
}
