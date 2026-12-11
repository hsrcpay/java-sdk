package com.hsrcpay;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JavaType;
import com.hsrcpay.internal.Json;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.internal.Transport.CallOptions;
import com.hsrcpay.internal.Transport.Shape;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import org.jspecify.annotations.Nullable;

/**
 * An API call that has not been sent yet. Run it with {@link #execute()} or {@link
 * #executeAsync()}; each run sends the request again.
 *
 * <p>The other methods return a copy with one setting of this call changed:
 *
 * <pre>{@code
 * Refund refund = client.refunds()
 *     .retrieve("re_test_123")
 *     .timeout(Duration.ofSeconds(5))
 *     .maxRetries(0)
 *     .execute();
 * }</pre>
 *
 * @param <T> the result type
 */
public final class Call<T> {
  private final Transport transport;
  private final Request request;
  private final Shape shape;
  private final @Nullable JavaType type;
  private final CallOptions options;

  private Call(
      Transport transport,
      Request request,
      Shape shape,
      @Nullable JavaType type,
      CallOptions options) {
    this.transport = transport;
    this.request = request;
    this.shape = shape;
    this.type = type;
    this.options = options;
  }

  /**
   * A call that returns the {@code data} of the response envelope. Used by the services.
   *
   * @param <T> the result type
   * @param transport the transport of the client
   * @param request the request
   * @param type the result type
   * @return the call
   */
  public static <T> Call<T> data(Transport transport, Request request, TypeReference<T> type) {
    return new Call<>(
        transport,
        request,
        Shape.DATA,
        Json.MAPPER.getTypeFactory().constructType(type),
        CallOptions.NONE);
  }

  /**
   * A call that returns one page of a list endpoint. Used by the services.
   *
   * @param <T> the page type
   * @param transport the transport of the client
   * @param request the request
   * @param type the page type
   * @return the call
   */
  public static <T> Call<T> page(Transport transport, Request request, TypeReference<T> type) {
    return new Call<>(
        transport,
        request,
        Shape.PAGE,
        Json.MAPPER.getTypeFactory().constructType(type),
        CallOptions.NONE);
  }

  /**
   * A call whose response carries nothing worth returning. Used by the services.
   *
   * @param transport the transport of the client
   * @param request the request
   * @return the call; its result is always {@code null}
   */
  public static Call<Void> empty(Transport transport, Request request) {
    return new Call<>(transport, request, Shape.EMPTY, null, CallOptions.NONE);
  }

  /**
   * Timeout of each attempt of this call, instead of the client setting.
   *
   * @param timeout a positive duration
   * @return a copy with the timeout
   */
  public Call<T> timeout(Duration timeout) {
    Objects.requireNonNull(timeout, "timeout");
    return with(new CallOptions(timeout, options.maxRetries(), options.idempotencyKey()));
  }

  /**
   * Retry budget of this call, instead of the client setting. {@code 0} sends the request once.
   *
   * @param maxRetries how many times a failed attempt may be repeated
   * @return a copy with the budget
   */
  public Call<T> maxRetries(int maxRetries) {
    return with(new CallOptions(options.timeout(), maxRetries, options.idempotencyKey()));
  }

  /**
   * Sends {@code Idempotency-Key} with this call (1 to 255 printable ASCII characters).
   *
   * <p>The API honors the key on {@code payments().confirm(...)}: repeating the call with the same
   * key on the same payment returns the first result instead of confirming again, and the SDK then
   * retries that call on its own. Every other endpoint ignores the header, so the SDK never repeats
   * their {@code POST} or {@code PATCH}.
   *
   * @param idempotencyKey the key
   * @return a copy with the key
   */
  public Call<T> idempotencyKey(String idempotencyKey) {
    Objects.requireNonNull(idempotencyKey, "idempotencyKey");
    return with(new CallOptions(options.timeout(), options.maxRetries(), idempotencyKey));
  }

  /**
   * Sends the request and waits for the result.
   *
   * @return the result; {@code null} only for calls that return nothing
   * @throws HsrcpayException when the call fails; see {@link HsrcpayException#kind()}
   */
  public T execute() {
    return transport.send(request, options, shape, type);
  }

  /**
   * Sends the request without blocking the calling thread.
   *
   * @return a future that completes with the result, or fails with an {@link HsrcpayException}
   */
  public CompletableFuture<T> executeAsync() {
    return transport.sendAsync(request, options, shape, type);
  }

  private Call<T> with(CallOptions options) {
    return new Call<>(transport, request, shape, type, options);
  }

  @Override
  public String toString() {
    // Bodies can hold card data, so only the route is shown.
    return "Call[" + request + "]";
  }
}
