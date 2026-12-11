package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Refund;
import com.hsrcpay.param.ListRefunds;

/** The refunds API. Get it with {@code HsrcpayClient.refunds()}. */
public final class Refunds {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Refunds(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one refund. <code>GET /v1/refunds/&#123;id&#125;</code>
   *
   * @param refundId the refund id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Refund> retrieve(String refundId) {
    return Call.data(
        transport, Request.get("v1", "refunds", refundId), new TypeReference<Refund>() {});
  }

  /**
   * Returns one page of refunds. {@code GET /v1/refunds}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Refund>> list(ListRefunds params) {
    return Call.page(
        transport,
        Request.get("v1", "refunds").query(params),
        new TypeReference<Page<Refund>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Refund>> list() {
    return list(ListRefunds.empty());
  }
}
