package com.hsrcpay;

import com.hsrcpay.internal.ApiKeys;
import com.hsrcpay.internal.BaseUrls;
import com.hsrcpay.internal.Transport;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/**
 * Settings of an {@link HsrcpayClient} or {@link HsrcpayPublicClient}. Nothing is sent while
 * building.
 *
 * <pre>{@code
 * HsrcpayClient client = HsrcpayClient.builder(System.getenv("HSRCPAY_API_KEY"))
 *     .timeout(Duration.ofSeconds(10))
 *     .maxRetries(4)
 *     .build();
 * }</pre>
 *
 * @param <C> the client type
 */
public final class ClientBuilder<C> {
  /** API origin used unless {@link #baseUrl} says otherwise. */
  public static final String DEFAULT_BASE_URL = "https://api.hsrcpay.com";

  static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);
  static final int DEFAULT_MAX_RETRIES = 2;
  static final Duration DEFAULT_RETRY_DELAY = Duration.ofMillis(500);

  /** How the credential is checked: a secret key, a publishable key or an access token. */
  enum Credential {
    SECRET,
    PUBLISHABLE,
    ACCESS_TOKEN
  }

  private final @Nullable String apiKey;
  private final Credential credential;
  private final String clientName;
  private final Function<Transport, C> factory;
  private String baseUrl = DEFAULT_BASE_URL;
  private Duration timeout = DEFAULT_TIMEOUT;
  private int maxRetries = DEFAULT_MAX_RETRIES;
  private Duration retryDelay = DEFAULT_RETRY_DELAY;
  private @Nullable HttpClient httpClient;
  private Transport.Sleeper sleeper = duration -> Thread.sleep(duration.toMillis());

  ClientBuilder(
      @Nullable String apiKey,
      Credential credential,
      String clientName,
      Function<Transport, C> factory) {
    this.apiKey = apiKey;
    this.credential = credential;
    this.clientName = clientName;
    this.factory = factory;
  }

  /**
   * API origin. Paths such as {@code /v1/payments} are appended. Default: {@code
   * https://api.hsrcpay.com}.
   *
   * @param baseUrl an absolute http(s) URL without query or fragment
   * @return this builder
   */
  public ClientBuilder<C> baseUrl(String baseUrl) {
    this.baseUrl = Objects.requireNonNull(baseUrl, "baseUrl");
    return this;
  }

  /**
   * Timeout of each attempt. Default: 30 seconds.
   *
   * @param timeout a positive duration
   * @return this builder
   */
  public ClientBuilder<C> timeout(Duration timeout) {
    this.timeout = Objects.requireNonNull(timeout, "timeout");
    return this;
  }

  /**
   * How many times a failed call is repeated when that is safe. Default: 2. {@code 0} turns retries
   * off.
   *
   * <p>An attempt is repeated after a network failure, a timeout or one of the statuses 429, 502,
   * 503 and 504. {@code GET}, {@code PUT} and {@code DELETE} are always safe to repeat. A {@code
   * POST} or {@code PATCH} is only repeated on an endpoint that honors an idempotency key, and only
   * when the call carries one.
   *
   * @param maxRetries the retry budget, not negative
   * @return this builder
   */
  public ClientBuilder<C> maxRetries(int maxRetries) {
    this.maxRetries = maxRetries;
    return this;
  }

  /**
   * Base delay of the exponential backoff between attempts. Default: 500 milliseconds.
   *
   * <p>The wait is {@code retryDelay * 2^attempt} plus jitter, capped at 8 seconds. A {@code
   * Retry-After} header on the reply is honored instead; when it asks for more than 8 seconds the
   * error is returned at once.
   *
   * @param retryDelay the base delay, not negative
   * @return this builder
   */
  public ClientBuilder<C> retryDelay(Duration retryDelay) {
    this.retryDelay = Objects.requireNonNull(retryDelay, "retryDelay");
    return this;
  }

  /**
   * The {@link HttpClient} to send with, for a proxy, a custom executor or TLS settings. Default: a
   * new client per SDK client. Its timeouts are replaced by {@link #timeout} per attempt.
   *
   * @param httpClient the HTTP client
   * @return this builder
   */
  public ClientBuilder<C> httpClient(HttpClient httpClient) {
    this.httpClient = Objects.requireNonNull(httpClient, "httpClient");
    return this;
  }

  /** Replaces the wait between attempts; tests use it to retry instantly. */
  ClientBuilder<C> sleeper(Transport.Sleeper sleeper) {
    this.sleeper = sleeper;
    return this;
  }

  /**
   * Checks the credential and the settings, then builds the client.
   *
   * @return the client
   * @throws HsrcpayValidationException when the key or a setting is invalid
   */
  public C build() {
    String key =
        switch (credential) {
          case SECRET -> ApiKeys.validate(apiKey, KeyKind.SECRET, clientName);
          case PUBLISHABLE -> ApiKeys.validate(apiKey, KeyKind.PUBLISHABLE, clientName);
          case ACCESS_TOKEN -> ApiKeys.checkToken(apiKey, "accessToken");
        };
    if (timeout.isZero() || timeout.isNegative()) {
      throw new HsrcpayValidationException("timeout must be greater than zero");
    }
    if (maxRetries < 0) {
      throw new HsrcpayValidationException("maxRetries must not be negative");
    }
    if (retryDelay.isNegative()) {
      throw new HsrcpayValidationException("retryDelay must not be negative");
    }
    String origin = normalizeBaseUrl(baseUrl);
    HttpClient http =
        httpClient != null
            ? httpClient
            : HttpClient.newBuilder()
                .connectTimeout(timeout)
                .followRedirects(HttpClient.Redirect.NEVER)
                .build();
    Transport transport =
        new Transport(
            http,
            key,
            origin,
            timeout,
            maxRetries,
            retryDelay,
            sleeper,
            () -> ThreadLocalRandom.current().nextDouble());
    return factory.apply(transport);
  }

  /** An absolute http(s) URL without query or fragment; a trailing slash is dropped. */
  static String normalizeBaseUrl(String baseUrl) {
    return BaseUrls.normalize(baseUrl, "baseUrl");
  }

  @Override
  public String toString() {
    return "ClientBuilder[apiKey="
        + (apiKey == null ? "null" : ApiKeys.masked(apiKey.strip()))
        + ", baseUrl="
        + baseUrl
        + ", timeout="
        + timeout
        + ", maxRetries="
        + maxRetries
        + ", retryDelay="
        + retryDelay
        + "]";
  }
}
