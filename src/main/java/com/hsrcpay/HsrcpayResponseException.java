package com.hsrcpay;

import org.jspecify.annotations.Nullable;

/** The API answered 2xx, but the body is not what this version of the SDK expects. */
public class HsrcpayResponseException extends HsrcpayException {
  private static final long serialVersionUID = 1L;

  /**
   * Creates the exception.
   *
   * @param message what could not be read
   * @param cause the cause, or {@code null}
   */
  public HsrcpayResponseException(String message, @Nullable Throwable cause) {
    super("unexpected response from the API: " + message, cause);
  }

  @Override
  public ErrorKind kind() {
    return ErrorKind.RESPONSE_MISMATCH;
  }

  @Override
  public boolean isRetryable() {
    return false;
  }
}
