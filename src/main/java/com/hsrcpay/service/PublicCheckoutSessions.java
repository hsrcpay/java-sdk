package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.CheckoutSession;
import com.hsrcpay.model.PreparedCheckout;
import com.hsrcpay.param.PrepareCheckoutSession;
import com.hsrcpay.param.UpdateCheckoutAmount;

/**
 * The hosted checkout steps open to a publishable key. Get it with {@code
 * HsrcpayPublicClient.checkoutSessions()}.
 *
 * <p>Every call is identified by the session token. The API accepts only a publishable key on these
 * routes: a secret key is refused with 403.
 */
public final class PublicCheckoutSessions {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public PublicCheckoutSessions(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns a session by its token, with what the hosted page needs to render it ({@code
   * payment_methods}, {@code payment}). <code>GET /v1/checkout-sessions/token/&#123;token&#125;
   * </code>
   *
   * @param token the token
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CheckoutSession> retrieveByToken(String token) {
    Request request = Request.get("v1", "checkout-sessions", "token", token);
    return Call.data(transport, request, new TypeReference<CheckoutSession>() {});
  }

  /**
   * Sets the amount the payer chose, within the session bounds, and recomputes {@code
   * final_amount}. Only for sessions whose {@code amount_mode} is {@code CUSTOMER_INPUT}; call it
   * before {@code prepare}. <code>PATCH /v1/checkout-sessions/token/&#123;token&#125;/amount</code>
   *
   * @param token the token
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CheckoutSession> updateAmount(String token, UpdateCheckoutAmount params) {
    Request request =
        Request.patch("v1", "checkout-sessions", "token", token, "amount").json(params);
    return Call.data(transport, request, new TypeReference<CheckoutSession>() {});
  }

  /**
   * Stores the payer details, moves the session to {@code PROCESSING} and creates (or reuses) the
   * payment to confirm with {@code payments().confirm(...)}. <code>
   * POST /v1/checkout-sessions/token/&#123;token&#125;/prepare</code>
   *
   * @param token the token
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PreparedCheckout> prepare(String token, PrepareCheckoutSession params) {
    Request request =
        Request.post("v1", "checkout-sessions", "token", token, "prepare").json(params);
    return Call.data(transport, request, new TypeReference<PreparedCheckout>() {});
  }

  /**
   * Same as {@link #prepare} with empty parameters.
   *
   * @param token the token
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PreparedCheckout> prepare(String token) {
    return prepare(token, PrepareCheckoutSession.empty());
  }
}
