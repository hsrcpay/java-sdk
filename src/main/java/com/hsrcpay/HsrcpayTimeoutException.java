package com.hsrcpay;

import java.time.Duration;
import org.jspecify.annotations.Nullable;

/** An attempt took longer than the timeout. */
public class HsrcpayTimeoutException extends HsrcpayConnectionException {
  private static final long serialVersionUID = 1L;

  /** The timeout of the attempt. */
  /** Timeout of the attempt. */
  private final Duration timeout;

  /**
   * Creates the exception.
   *
   * @param timeout the timeout that was exceeded
   * @param cause the cause, or {@code null}
   */
  public HsrcpayTimeoutException(Duration timeout, @Nullable Throwable cause) {
    super(cause, "request timed out after " + timeout.toMillis() + "ms");
    this.timeout = timeout;
  }

  /**
   * The timeout that was exceeded.
   *
   * @return the timeout of each attempt
   */
  public Duration timeout() {
    return timeout;
  }

  @Override
  public ErrorKind kind() {
    return ErrorKind.TIMEOUT;
  }
}
