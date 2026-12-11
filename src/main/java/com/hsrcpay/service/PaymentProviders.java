package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.PaymentProvider;
import com.hsrcpay.param.ListPaymentProviders;
import com.hsrcpay.param.RetrievePaymentProvider;

/** The payment providers API. Get it with {@code HsrcpayClient.paymentProviders()}. */
public final class PaymentProviders {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public PaymentProviders(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of the catalog, ordered by name. {@code GET /v1/payment-providers}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PaymentProvider>> list(ListPaymentProviders params) {
    Request request =
        Request.get("v1", "payment-providers")
            .query(params)
            .queryParam("sandbox_mode", Request.flag(params.query("sandbox_mode")));
    return Call.page(transport, request, new TypeReference<Page<PaymentProvider>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PaymentProvider>> list() {
    return list(ListPaymentProviders.empty());
  }

  /**
   * Returns one provider by its identifier, for example {@code stripe}. <code>
   * GET /v1/payment-providers/&#123;id&#125;</code>
   *
   * @param identifier the identifier
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentProvider> retrieve(String identifier) {
    return retrieveWith(identifier, RetrievePaymentProvider.empty());
  }

  /**
   * Returns one provider by its identifier, in the given mode. <code>
   * GET /v1/payment-providers/&#123;id&#125;</code>
   *
   * @param identifier the identifier
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentProvider> retrieveWith(String identifier, RetrievePaymentProvider params) {
    Request request =
        Request.get("v1", "payment-providers", identifier)
            .query(params)
            .queryParam("sandbox_mode", Request.flag(params.query("sandbox_mode")));
    return Call.data(transport, request, new TypeReference<PaymentProvider>() {});
  }
}
