package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Transaction;

/** The transactions API. Get it with {@code HsrcpayClient.transactions()}. */
public final class Transactions {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Transactions(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns a payment with the payment methods, provider configs and providers its attempts used.
   * <code>GET /v1/transactions/&#123;id&#125;</code>
   *
   * <p>The id is a payment id: there is no separate transaction object or id.
   *
   * @param paymentId the payment id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Transaction> retrieve(String paymentId) {
    return Call.data(
        transport,
        Request.get("v1", "transactions", paymentId),
        new TypeReference<Transaction>() {});
  }
}
