package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.EntitlementCheck;
import com.hsrcpay.param.CheckEntitlement;

/** The entitlement check API. Get it with {@code HsrcpayClient.entitlements()}. */
public final class Entitlements {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Entitlements(Transport transport) {
    this.transport = transport;
  }

  /**
   * Answers whether a customer may use a feature now. {@code POST /v1/entitlements/check}
   *
   * <p>Give exactly one of {@code customer_id} or {@code customer_external_reference}. {@code
   * current_usage} is for capacity features only; metered checks read the platform's own usage and
   * refuse it. With {@code consume: true} a passing check also records the credit consumption; it
   * needs an {@code idempotency_key}, and repeating the key replays the first result and debits
   * once.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<EntitlementCheck> check(CheckEntitlement params) {
    Request request =
        Request.post("v1", "entitlements", "check")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<EntitlementCheck>() {});
  }
}
