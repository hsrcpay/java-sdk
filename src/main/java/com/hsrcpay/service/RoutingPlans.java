package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.RoutingPlan;
import com.hsrcpay.param.ListRoutingPlans;
import com.hsrcpay.param.RetrieveRoutingPlan;

/** The routing plans API. Get it with {@code HsrcpayClient.routingPlans()}. */
public final class RoutingPlans {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public RoutingPlans(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one routing plan. <code>GET /v1/routing-plans/&#123;id&#125;</code>
   *
   * @param routingPlanId the routing plan id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<RoutingPlan> retrieve(String routingPlanId) {
    return retrieveWith(routingPlanId, RetrieveRoutingPlan.empty());
  }

  /**
   * Returns one routing plan, with the expansions in {@code params}. <code>
   * GET /v1/routing-plans/&#123;id&#125;</code>
   *
   * @param routingPlanId the routing plan id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<RoutingPlan> retrieveWith(String routingPlanId, RetrieveRoutingPlan params) {
    return Call.data(
        transport,
        Request.get("v1", "routing-plans", routingPlanId).query(params),
        new TypeReference<RoutingPlan>() {});
  }

  /**
   * Returns one page of the routing plans of an account. {@code GET /v1/routing-plans}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<RoutingPlan>> list(ListRoutingPlans params) {
    return Call.page(
        transport,
        Request.get("v1", "routing-plans").query(params),
        new TypeReference<Page<RoutingPlan>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<RoutingPlan>> list() {
    return list(ListRoutingPlans.empty());
  }
}
