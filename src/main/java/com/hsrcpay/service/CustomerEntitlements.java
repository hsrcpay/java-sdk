package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.ActiveEntitlement;
import com.hsrcpay.param.ListActiveEntitlements;
import java.util.List;

/** The entitlements of one customer. Get it with {@code Customers.entitlements()}. */
public final class CustomerEntitlements {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public CustomerEntitlements(Transport transport) {
    this.transport = transport;
  }

  /**
   * The entitlement grants of a customer: {@code list}, {@code create} and {@code revoke}.
   *
   * @return the API
   */
  public EntitlementGrants grants() {
    return new EntitlementGrants(transport);
  }

  /**
   * The per-feature credit ledger of a customer: {@code list} and {@code adjust}.
   *
   * @return the API
   */
  public CreditLedger creditLedger() {
    return new CreditLedger(transport);
  }

  /**
   * Returns the effective entitlements of a customer, resolved from active subscriptions, product
   * features and grants. Usage is not included; use {@code entitlements().check(...)} for that.
   * <code>GET /v1/customers/&#123;id&#125;/active-entitlements</code>
   *
   * @param customerId the customer id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<ActiveEntitlement>> active(String customerId) {
    return activeWith(customerId, ListActiveEntitlements.empty());
  }

  /**
   * Returns the effective entitlements of a customer, with options. <code>
   * GET /v1/customers/&#123;id&#125;/active-entitlements</code>
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<ActiveEntitlement>> activeWith(
      String customerId, ListActiveEntitlements params) {
    Request request =
        Request.get("v1", "customers", customerId, "active-entitlements").query(params);
    return Call.data(transport, request, new TypeReference<List<ActiveEntitlement>>() {});
  }
}
