package com.hsrcpay;

import org.jspecify.annotations.Nullable;

/**
 * Everything an SDK call can fail with. Unchecked.
 *
 * <p>Catch the subclass for details, or use {@link #kind()} and {@link #isRetryable()} to decide
 * what to do. A declined card is <b>not</b> an error: {@code payments().confirm(...)} succeeds and
 * its result says {@code ok == false}.
 *
 * <pre>{@code
 * try {
 *   Refund refund = client.refunds().retrieve("re_test_123").execute();
 * } catch (HsrcpayException e) {
 *   if (e.kind() == ErrorKind.NOT_FOUND) {
 *     // no such refund
 *   } else if (e.isRetryable()) {
 *     // try again later
 *   } else {
 *     throw e;
 *   }
 * }
 * }</pre>
 */
public abstract class HsrcpayException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  /**
   * Creates an exception.
   *
   * @param message the message
   * @param cause the cause, or {@code null}
   */
  protected HsrcpayException(String message, @Nullable Throwable cause) {
    super(message, cause);
  }

  /**
   * The stable category of this error.
   *
   * @return the kind
   */
  public abstract ErrorKind kind();

  /**
   * Whether repeating the same call unchanged can succeed.
   *
   * <p>The SDK already retries on its own where that is safe. A {@code POST} or {@code PATCH} that
   * failed with a network error or a timeout may have been processed: read the resource before you
   * send it again.
   *
   * @return whether a retry can succeed
   */
  public abstract boolean isRetryable();
}
