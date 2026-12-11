package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Charge;
import com.hsrcpay.param.ListCharges;
import com.hsrcpay.param.RetrieveCharge;

/** The charges API. Get it with {@code HsrcpayClient.charges()}. */
public final class Charges {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Charges(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one charge. <code>GET /v1/charges/&#123;id&#125;</code>
   *
   * @param chargeId the charge id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Charge> retrieve(String chargeId) {
    return retrieveWith(chargeId, RetrieveCharge.empty());
  }

  /**
   * Returns one charge, with the expansions in {@code params}. <code>GET /v1/charges/&#123;id&#125;
   * </code>
   *
   * @param chargeId the charge id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Charge> retrieveWith(String chargeId, RetrieveCharge params) {
    return Call.data(
        transport,
        Request.get("v1", "charges", chargeId).query(params),
        new TypeReference<Charge>() {});
  }

  /**
   * Returns one page of the charges of an account. {@code GET /v1/charges}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Charge>> list(ListCharges params) {
    return Call.page(
        transport,
        Request.get("v1", "charges").query(params),
        new TypeReference<Page<Charge>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Charge>> list() {
    return list(ListCharges.empty());
  }
}
