package com.hsrcpay;

/** A stable category of an {@link HsrcpayException}, to decide what to do without status codes. */
public enum ErrorKind {
  /** Arguments rejected on the client before any request was sent. */
  VALIDATION,
  /** The API rejected the request as malformed or semantically invalid (400, 422 and other 4xx). */
  INVALID_REQUEST,
  /** Missing, invalid or expired API key (401). */
  AUTHENTICATION,
  /** The key is valid but may not do this (403). */
  PERMISSION,
  /** The resource does not exist (404). */
  NOT_FOUND,
  /** The resource state forbids the operation (409). */
  CONFLICT,
  /** Rate limit exceeded (429). */
  RATE_LIMITED,
  /** The API failed (5xx). */
  SERVER,
  /** No usable response: DNS, socket or TLS. */
  NETWORK,
  /** An attempt exceeded the timeout. */
  TIMEOUT,
  /** A 2xx body that this version of the SDK cannot read. */
  RESPONSE_MISMATCH,
  /** A webhook signature that does not match. */
  WEBHOOK_SIGNATURE,
  /** Anything else. */
  UNKNOWN
}
