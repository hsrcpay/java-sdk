package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.BillingSettings;
import com.hsrcpay.param.RetrieveBillingSettings;
import com.hsrcpay.param.UpdateBillingSettings;

/** The billing settings API. Get it with {@code HsrcpayClient.billingSettings()}. */
public final class BillingSettingsApi {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public BillingSettingsApi(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns the billing settings of the account of the API key. {@code GET /v1/billing/settings}
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<BillingSettings> retrieve() {
    return retrieveWith(RetrieveBillingSettings.empty());
  }

  /**
   * Returns the billing settings of an account. {@code GET /v1/billing/settings}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<BillingSettings> retrieveWith(RetrieveBillingSettings params) {
    return Call.data(
        transport,
        Request.get("v1", "billing", "settings").query(params),
        new TypeReference<BillingSettings>() {});
  }

  /**
   * Changes the billing settings and returns all of them. {@code PATCH /v1/billing/settings}
   *
   * <p>A partial patch: sections left out keep their current value.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<BillingSettings> update(UpdateBillingSettings params) {
    Request request =
        Request.patch("v1", "billing", "settings")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<BillingSettings>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<BillingSettings> update() {
    return update(UpdateBillingSettings.empty());
  }
}
