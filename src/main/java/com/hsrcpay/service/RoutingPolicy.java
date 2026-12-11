package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.DisabledPolicy;
import com.hsrcpay.model.Policy;
import com.hsrcpay.model.SavedPolicy;
import com.hsrcpay.model.Simulation;
import com.hsrcpay.param.DisablePolicy;
import com.hsrcpay.param.RetrievePolicy;
import com.hsrcpay.param.SavePolicy;
import com.hsrcpay.param.SimulateRouting;

/** The routing policy API. Get it with {@code HsrcpayClient.routingPolicy()}. */
public final class RoutingPolicy {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public RoutingPolicy(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns the active policy, or {@code null} when the account runs on autopilot. {@code GET
   * /v1/routing-policy}
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Policy> retrieve() {
    return retrieveWith(RetrievePolicy.empty());
  }

  /**
   * Returns the active policy of the account in {@code params}, or {@code null}. {@code GET
   * /v1/routing-policy}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Policy> retrieveWith(RetrievePolicy params) {
    return Call.data(
        transport,
        Request.get("v1", "routing-policy").query(params),
        new TypeReference<Policy>() {});
  }

  /**
   * Saves the full rule list as a new version and activates it; the previous version is archived.
   * {@code PUT /v1/routing-policy}
   *
   * <p>Errors in the rules answer {@code 422} with the paths in {@code details.errors}; warnings
   * are saved and returned.
   *
   * <p>Every call writes a new version, so the SDK sends this request once and never repeats it on
   * its own.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<SavedPolicy> save(SavePolicy params) {
    return Call.data(
        transport,
        Request.put("v1", "routing-policy")
            .queryParam("account_id", params.query("account_id"))
            .json(params)
            .sendOnce(),
        new TypeReference<SavedPolicy>() {});
  }

  /**
   * Archives the active policy: payments go back to autopilot. {@code DELETE /v1/routing-policy}
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<DisabledPolicy> disable() {
    return disableWith(DisablePolicy.empty());
  }

  /**
   * Archives the active policy of the account in {@code params}. {@code DELETE /v1/routing-policy}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<DisabledPolicy> disableWith(DisablePolicy params) {
    return Call.data(
        transport,
        Request.delete("v1", "routing-policy").query(params),
        new TypeReference<DisabledPolicy>() {});
  }

  /**
   * Runs the real resolver on a sample payment and returns the ordered steps and the rejected
   * configs. Writes nothing. {@code POST /v1/routing-policy/simulate}
   *
   * <p>Without {@code rules} the active policy runs.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Simulation> simulate(SimulateRouting params) {
    return Call.data(
        transport,
        Request.post("v1", "routing-policy", "simulate")
            .queryParam("account_id", params.query("account_id"))
            .json(params),
        new TypeReference<Simulation>() {});
  }

  /**
   * The version history: {@code list} and {@code retrieve}.
   *
   * @return the API
   */
  public RoutingPolicyVersions versions() {
    return new RoutingPolicyVersions(transport);
  }
}
