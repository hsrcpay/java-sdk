package com.hsrcpay.internal;

import com.hsrcpay.HsrcpayValidationException;
import java.net.URI;
import java.net.URISyntaxException;

/** Checks origins given to the builders. Internal: not part of the public API. */
public final class BaseUrls {
  private BaseUrls() {}

  /**
   * An absolute http(s) URL without query or fragment; trailing slashes are dropped.
   *
   * @param url the URL as given
   * @param name the setting name, for the message
   * @return the normalized URL
   * @throws HsrcpayValidationException when the URL is not an absolute http(s) URL
   */
  public static String normalize(String url, String name) {
    String trimmed = url.strip();
    while (trimmed.endsWith("/")) {
      trimmed = trimmed.substring(0, trimmed.length() - 1);
    }
    URI uri;
    try {
      uri = new URI(trimmed);
    } catch (URISyntaxException e) {
      throw new HsrcpayValidationException(
          name + " must be an absolute URL such as https://api.hsrcpay.com");
    }
    String scheme = uri.getScheme();
    if (scheme == null || !(scheme.equals("http") || scheme.equals("https"))) {
      throw new HsrcpayValidationException(name + " must start with http:// or https://");
    }
    if (uri.getHost() == null) {
      throw new HsrcpayValidationException(
          name + " must be an absolute URL such as https://api.hsrcpay.com");
    }
    if (uri.getRawQuery() != null || uri.getRawFragment() != null) {
      throw new HsrcpayValidationException(name + " must not have a query or a fragment");
    }
    return trimmed;
  }
}
