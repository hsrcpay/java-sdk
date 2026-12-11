package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Price;
import com.hsrcpay.param.ListPrices;

/** The account-wide prices API. Get it with {@code HsrcpayClient.prices()}. */
public final class Prices {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Prices(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of the prices of the account, newest first. {@code GET /v1/prices}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Price>> list(ListPrices params) {
    Request request =
        Request.get("v1", "prices")
            .query(params)
            .queryParam("lookup_keys", Request.joined(params.query("lookup_keys")));
    return Call.page(transport, request, new TypeReference<Page<Price>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Price>> list() {
    return list(ListPrices.empty());
  }

  /**
   * Returns one price. <code>GET /v1/prices/&#123;id&#125;</code>
   *
   * @param priceId the price id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Price> retrieve(String priceId) {
    return Call.data(
        transport, Request.get("v1", "prices", priceId), new TypeReference<Price>() {});
  }
}
