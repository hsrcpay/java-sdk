package com.hsrcpay;

/** The arguments were rejected on the client. Nothing was sent. */
public class HsrcpayValidationException extends HsrcpayException {
  private static final long serialVersionUID = 1L;

  /**
   * Creates the exception.
   *
   * @param message what is wrong with the arguments
   */
  public HsrcpayValidationException(String message) {
    super("invalid arguments: " + message, null);
  }

  @Override
  public ErrorKind kind() {
    return ErrorKind.VALIDATION;
  }

  @Override
  public boolean isRetryable() {
    return false;
  }
}
