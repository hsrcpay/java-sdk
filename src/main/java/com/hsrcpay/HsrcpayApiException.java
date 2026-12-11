package com.hsrcpay;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Transport;
import java.time.Duration;
import org.jspecify.annotations.Nullable;

/**
 * The API answered with a non-2xx status.
 *
 * <p>The API error envelope is {@code { success: false, message, error: { code, message, details }
 * }}.
 */
public class HsrcpayApiException extends HsrcpayException {
  private static final long serialVersionUID = 1L;

  /** HTTP status. */
  private final int status;

  /** Message of the API. */
  private final String apiMessage;

  /** Numeric code of the envelope. */
  private final @Nullable Long code;

  /** Machine-readable reason. */
  private final @Nullable String errorCode;

  private final transient @Nullable JsonNode details;
  private final transient @Nullable JsonNode body;

  /** The {@code x-request-id} header. */
  private final @Nullable String requestId;

  /** The {@code Retry-After} header. */
  private final @Nullable Duration retryAfter;

  /**
   * Creates the exception.
   *
   * @param status HTTP status
   * @param message human-readable message
   * @param code numeric {@code error.code} of the envelope
   * @param errorCode machine-readable reason
   * @param details {@code error.details} of the envelope
   * @param body the whole response body, when it was JSON
   * @param requestId the {@code x-request-id} response header
   * @param retryAfter the {@code Retry-After} response header
   */
  public HsrcpayApiException(
      int status,
      String message,
      @Nullable Long code,
      @Nullable String errorCode,
      @Nullable JsonNode details,
      @Nullable JsonNode body,
      @Nullable String requestId,
      @Nullable Duration retryAfter) {
    super(describe(status, message, errorCode, requestId), null);
    this.status = status;
    this.apiMessage = message;
    this.code = code;
    this.errorCode = errorCode;
    this.details = details;
    this.body = body;
    this.requestId = requestId;
    this.retryAfter = retryAfter;
  }

  private static String describe(
      int status, String message, @Nullable String errorCode, @Nullable String requestId) {
    StringBuilder text =
        new StringBuilder("API error ").append(status).append(": ").append(message);
    if (errorCode != null) {
      text.append(" (").append(errorCode).append(')');
    }
    if (requestId != null) {
      text.append(" [request ").append(requestId).append(']');
    }
    return text.toString();
  }

  /**
   * HTTP status.
   *
   * @return the status
   */
  public int status() {
    return status;
  }

  /**
   * The human-readable message of the API, without the status and codes {@link #getMessage()} adds.
   *
   * @return the message
   */
  public String apiMessage() {
    return apiMessage;
  }

  /**
   * Numeric {@code error.code} of the envelope, usually the HTTP status echoed by the server.
   *
   * @return the code, or {@code null}
   */
  public @Nullable Long code() {
    return code;
  }

  /**
   * Machine-readable reason, when the API sent one: {@code error.details.code} of the envelope
   * ({@code idempotency_key_in_use}, {@code payment_outcome_pending}, ...) or the {@code code} of a
   * bare {@code { code }} body ({@code immutable_field}, ...).
   *
   * @return the reason, or {@code null}
   */
  public @Nullable String errorCode() {
    return errorCode;
  }

  /**
   * {@code error.details} of the envelope, when present.
   *
   * @return the details, or {@code null}
   */
  public @Nullable JsonNode details() {
    return details;
  }

  /**
   * The whole response body, when it was JSON.
   *
   * @return the body, or {@code null}
   */
  public @Nullable JsonNode body() {
    return body;
  }

  /**
   * The {@code x-request-id} response header. Include it when you contact support.
   *
   * @return the request id, or {@code null}
   */
  public @Nullable String requestId() {
    return requestId;
  }

  /**
   * The {@code Retry-After} response header, sent with {@code 429} and with {@code 503} during
   * planned maintenance.
   *
   * @return the wait the API asked for, or {@code null}
   */
  public @Nullable Duration retryAfter() {
    return retryAfter;
  }

  @Override
  public ErrorKind kind() {
    if (status == 401) {
      return ErrorKind.AUTHENTICATION;
    } else if (status == 403) {
      return ErrorKind.PERMISSION;
    } else if (status == 404) {
      return ErrorKind.NOT_FOUND;
    } else if (status == 409) {
      return ErrorKind.CONFLICT;
    } else if (status == 429) {
      return ErrorKind.RATE_LIMITED;
    } else if (status >= 500) {
      return ErrorKind.SERVER;
    } else if (status >= 400) {
      return ErrorKind.INVALID_REQUEST;
    }
    return ErrorKind.UNKNOWN;
  }

  @Override
  public boolean isRetryable() {
    return Transport.RETRYABLE_STATUS.contains(status);
  }
}
