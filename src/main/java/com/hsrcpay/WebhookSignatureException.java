package com.hsrcpay;

/** A webhook signature is missing or does not match the payload and secret. */
public class WebhookSignatureException extends HsrcpayException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public WebhookSignatureException() {
    super("webhook signature does not match the payload", null);
  }

  @Override
  public ErrorKind kind() {
    return ErrorKind.WEBHOOK_SIGNATURE;
  }

  @Override
  public boolean isRetryable() {
    return false;
  }
}
