package com.hsrcpay;

import com.hsrcpay.internal.ApiKeys;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.service.PublicCheckoutSessions;
import com.hsrcpay.service.PublicPayments;

/**
 * Client for a publishable key ({@code pk_live_...} or {@code pk_test_...}), safe to ship in apps
 * you distribute.
 *
 * <p>The API limits a publishable key to the hosted checkout flow, so this client exposes exactly
 * that: read a checkout session by its token, set the customer-entered amount, prepare the payment,
 * then read or confirm it. Everything else needs a secret key on your server and {@link
 * HsrcpayClient}.
 */
public final class HsrcpayPublicClient {
  private final Transport transport;

  private HsrcpayPublicClient(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a client with the default settings.
   *
   * @param publishableKey a publishable key
   * @return the client
   * @throws HsrcpayValidationException when the key is empty, is a secret key or is not an API key
   */
  public static HsrcpayPublicClient create(String publishableKey) {
    return builder(publishableKey).build();
  }

  /**
   * Starts a client with custom settings.
   *
   * @param publishableKey a publishable key
   * @return the builder
   */
  public static ClientBuilder<HsrcpayPublicClient> builder(String publishableKey) {
    return new ClientBuilder<>(
        publishableKey,
        ClientBuilder.Credential.PUBLISHABLE,
        "HsrcpayPublicClient",
        HsrcpayPublicClient::new);
  }

  /**
   * Whether this client works in the sandbox, which is the case when its key contains {@code
   * _test_}.
   *
   * @return whether the key is a test key
   */
  public boolean isTestMode() {
    return KeyKind.isTestKey(transport.apiKey());
  }

  /**
   * The API origin this client talks to.
   *
   * @return the base URL
   */
  public String baseUrl() {
    return transport.baseUrl();
  }

  /**
   * The hosted checkout steps: {@code retrieveByToken}, {@code updateAmount}, {@code prepare}.
   *
   * @return the API
   */
  public PublicCheckoutSessions checkoutSessions() {
    return new PublicCheckoutSessions(transport);
  }

  /**
   * Payments as a publishable key may use them: {@code retrieve}, {@code confirm}, {@code methods}
   * and {@code timeline}.
   *
   * @return the API
   */
  public PublicPayments payments() {
    return new PublicPayments(transport);
  }

  @Override
  public String toString() {
    return "HsrcpayPublicClient[apiKey="
        + ApiKeys.masked(transport.apiKey())
        + ", baseUrl="
        + transport.baseUrl()
        + "]";
  }
}
