package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Policy;
import com.hsrcpay.model.PolicyVersion;
import com.hsrcpay.param.ListPolicyVersions;
import com.hsrcpay.param.RetrievePolicy;

/** The version history of the routing policy. Get it with {@code RoutingPolicy.versions()}. */
public final class RoutingPolicyVersions {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public RoutingPolicyVersions(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of policy versions, newest first. {@code GET /v1/routing-policy/versions}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PolicyVersion>> list(ListPolicyVersions params) {
    return Call.page(
        transport,
        Request.get("v1", "routing-policy", "versions").query(params),
        new TypeReference<Page<PolicyVersion>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PolicyVersion>> list() {
    return list(ListPolicyVersions.empty());
  }

  /**
   * Returns one policy version with its rules. <code>GET /v1/routing-policy/versions/&#123;id&#125;
   * </code>
   *
   * @param versionId the version id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Policy> retrieve(String versionId) {
    return retrieveWith(versionId, RetrievePolicy.empty());
  }

  /**
   * Returns one policy version of the account in {@code params}. <code>
   * GET /v1/routing-policy/versions/&#123;id&#125;</code>
   *
   * @param versionId the version id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Policy> retrieveWith(String versionId, RetrievePolicy params) {
    return Call.data(
        transport,
        Request.get("v1", "routing-policy", "versions", versionId).query(params),
        new TypeReference<Policy>() {});
  }
}
