package com.hsrcpay;

import org.jspecify.annotations.Nullable;

/** No usable response: DNS, socket or TLS failure. */
public class HsrcpayConnectionException extends HsrcpayException {
  private static final long serialVersionUID = 1L;

  /**
   * Creates the exception.
   *
   * @param message what failed
   * @param cause the cause, or {@code null}
   */
  public HsrcpayConnectionException(String message, @Nullable Throwable cause) {
    super("connection failed: " + message, cause);
  }

  /**
   * For subclasses with their own message.
   *
   * @param cause the cause, or {@code null}
   * @param message the full message
   */
  protected HsrcpayConnectionException(@Nullable Throwable cause, String message) {
    super(message, cause);
  }

  @Override
  public ErrorKind kind() {
    return ErrorKind.NETWORK;
  }

  @Override
  public boolean isRetryable() {
    return true;
  }
}
