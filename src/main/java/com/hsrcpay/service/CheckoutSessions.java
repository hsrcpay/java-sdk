package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.CheckoutSession;
import com.hsrcpay.param.CreateCheckoutSession;
import com.hsrcpay.param.ListCheckoutSessions;
import com.hsrcpay.param.SearchCheckoutSessions;
import com.hsrcpay.param.UpdateCheckoutSession;
import java.util.List;

/**
 * The checkout sessions API for a secret key. Get it with {@code HsrcpayClient.checkoutSessions()}.
 */
public final class CheckoutSessions {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public CheckoutSessions(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a hosted checkout session. The result carries the {@code token} the payer's page needs.
   * {@code POST /v1/checkout-sessions}
   *
   * <p>Give either {@code line_items}, or both {@code amount} and {@code url}.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CheckoutSession> create(CreateCheckoutSession params) {
    Request request =
        Request.post("v1", "checkout-sessions")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<CheckoutSession>() {});
  }

  /**
   * Returns one checkout session. <code>GET /v1/checkout-sessions/&#123;id&#125;</code>
   *
   * @param sessionId the session id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CheckoutSession> retrieve(String sessionId) {
    return Call.data(
        transport,
        Request.get("v1", "checkout-sessions", sessionId),
        new TypeReference<CheckoutSession>() {});
  }

  /**
   * Returns one page of checkout sessions. {@code GET /v1/checkout-sessions}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<CheckoutSession>> list(ListCheckoutSessions params) {
    return Call.page(
        transport,
        Request.get("v1", "checkout-sessions").query(params),
        new TypeReference<Page<CheckoutSession>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<CheckoutSession>> list() {
    return list(ListCheckoutSessions.empty());
  }

  /**
   * Changes the status or metadata of a session before its payment is confirmed. <code>
   * PUT /v1/checkout-sessions/&#123;id&#125;</code>
   *
   * @param sessionId the session id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CheckoutSession> update(String sessionId, UpdateCheckoutSession params) {
    Request request = Request.put("v1", "checkout-sessions", sessionId).json(params);
    return Call.data(transport, request, new TypeReference<CheckoutSession>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param sessionId the session id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CheckoutSession> update(String sessionId) {
    return update(sessionId, UpdateCheckoutSession.empty());
  }

  /**
   * Expires a pending session now. <code>POST /v1/checkout-sessions/&#123;id&#125;/expire</code>
   *
   * @param sessionId the session id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CheckoutSession> expire(String sessionId) {
    Request request = Request.post("v1", "checkout-sessions", sessionId, "expire");
    return Call.data(transport, request, new TypeReference<CheckoutSession>() {});
  }

  /**
   * Searches the sessions of one account by id, token, payer email or payer name. Returns a plain
   * list, not a page. {@code GET /v1/checkout-sessions/search}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<CheckoutSession>> search(SearchCheckoutSessions params) {
    Request request = Request.get("v1", "checkout-sessions", "search").query(params);
    return Call.data(transport, request, new TypeReference<List<CheckoutSession>>() {});
  }
}
