package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.SearchHit;
import com.hsrcpay.param.SearchParams;
import java.util.List;

/** The search API. Get it with {@code HsrcpayClient.search()}. */
public final class Search {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Search(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns the resources of one category that match {@code text} (at least 3 characters), as a
   * plain list. <code>GET /v1/search/&#123;query&#125;</code>
   *
   * @param text the text
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<SearchHit>> query(String text, SearchParams params) {
    return Call.data(
        transport,
        Request.get("v1", "search", text).query(params),
        new TypeReference<List<SearchHit>>() {});
  }
}
