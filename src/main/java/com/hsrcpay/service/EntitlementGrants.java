package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.EntitlementGrant;
import com.hsrcpay.param.CreateEntitlementGrant;
import com.hsrcpay.param.ListEntitlementGrants;
import com.hsrcpay.param.RevokeEntitlementGrant;

/** The entitlement grants of one customer. Get it with {@code CustomerEntitlements.grants()}. */
public final class EntitlementGrants {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public EntitlementGrants(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of grants, newest first. Revoked grants stay listed with {@code expires_at}
   * set. <code>GET /v1/customers/&#123;id&#125;/entitlement-grants</code>
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<EntitlementGrant>> list(String customerId, ListEntitlementGrants params) {
    Request request =
        Request.get("v1", "customers", customerId, "entitlement-grants").query(params);
    return Call.page(transport, request, new TypeReference<Page<EntitlementGrant>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @param customerId the customer id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<EntitlementGrant>> list(String customerId) {
    return list(customerId, ListEntitlementGrants.empty());
  }

  /**
   * Grants a feature value to a customer outside any subscription. <code>
   * POST /v1/customers/&#123;id&#125;/entitlement-grants</code>
   *
   * <p>{@code mode} {@code add} (the default) combines with subscription entitlements; {@code
   * replace} overrides them. A grant of a credit feature also writes a {@code GRANT} entry to the
   * credit ledger.
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<EntitlementGrant> create(String customerId, CreateEntitlementGrant params) {
    Request request =
        Request.post("v1", "customers", customerId, "entitlement-grants")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<EntitlementGrant>() {});
  }

  /**
   * Ends a grant now by setting its {@code expires_at}. Revoking a revoked grant changes nothing.
   * <code>DELETE /v1/customers/&#123;id&#125;/entitlement-grants/&#123;grant_id&#125;</code>
   *
   * @param customerId the customer id
   * @param grantId the grant id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<EntitlementGrant> revoke(String customerId, String grantId) {
    return revokeWith(customerId, grantId, RevokeEntitlementGrant.empty());
  }

  /**
   * Ends a grant now, with options. <code>
   * DELETE /v1/customers/&#123;id&#125;/entitlement-grants/&#123;grant_id&#125;</code>
   *
   * @param customerId the customer id
   * @param grantId the grant id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<EntitlementGrant> revokeWith(
      String customerId, String grantId, RevokeEntitlementGrant params) {
    Request request =
        Request.delete("v1", "customers", customerId, "entitlement-grants", grantId).query(params);
    return Call.data(transport, request, new TypeReference<EntitlementGrant>() {});
  }
}
