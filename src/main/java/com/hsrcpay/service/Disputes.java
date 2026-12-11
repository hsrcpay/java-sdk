package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Dispute;
import com.hsrcpay.param.AcceptDispute;
import com.hsrcpay.param.CloseTestDispute;
import com.hsrcpay.param.CreateTestDispute;
import com.hsrcpay.param.ListDisputes;
import com.hsrcpay.param.RetrieveDispute;
import com.hsrcpay.param.UpdateDispute;
import java.util.Map;

/** The disputes API. Get it with {@code HsrcpayClient.disputes()}. */
public final class Disputes {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Disputes(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of disputes, newest first. {@code GET /v1/disputes}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Dispute>> list(ListDisputes params) {
    return Call.page(
        transport,
        Request.get("v1", "disputes").query(params),
        new TypeReference<Page<Dispute>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Dispute>> list() {
    return list(ListDisputes.empty());
  }

  /**
   * Returns one dispute with its evidence. <code>GET /v1/disputes/&#123;id&#125;</code>
   *
   * @param disputeId the dispute id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Dispute> retrieve(String disputeId) {
    return retrieveWith(disputeId, RetrieveDispute.empty());
  }

  /**
   * Returns one dispute with its evidence, with options. <code>GET /v1/disputes/&#123;id&#125;
   * </code>
   *
   * @param disputeId the dispute id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Dispute> retrieveWith(String disputeId, RetrieveDispute params) {
    return Call.data(
        transport,
        Request.get("v1", "disputes", disputeId).query(params),
        new TypeReference<Dispute>() {});
  }

  /**
   * Saves evidence and metadata while the dispute needs a response. <code>
   * PATCH /v1/disputes/&#123;id&#125;</code>
   *
   * <p>Evidence fields merge, and an empty string clears one. {@code submit: true} sends the
   * evidence to the issuer: the dispute moves to {@code under_review} and the evidence locks.
   * Refused with 409 {@code dispute_evidence_window_closed} after the due date, 409 {@code
   * dispute_not_awaiting_response} once submitted, and 400 {@code dispute_evidence_missing} when
   * submitting without evidence.
   *
   * @param disputeId the dispute id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Dispute> update(String disputeId, UpdateDispute params) {
    Request request =
        Request.patch("v1", "disputes", disputeId)
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Dispute>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param disputeId the dispute id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Dispute> update(String disputeId) {
    return update(disputeId, UpdateDispute.empty());
  }

  /**
   * Concedes the dispute without evidence: it closes as {@code lost} and cannot be reopened. <code>
   * POST /v1/disputes/&#123;id&#125;/accept</code>
   *
   * @param disputeId the dispute id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Dispute> accept(String disputeId) {
    return acceptWith(disputeId, AcceptDispute.empty());
  }

  /**
   * Concedes the dispute without evidence, with options. <code>
   * POST /v1/disputes/&#123;id&#125;/accept</code>
   *
   * @param disputeId the dispute id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Dispute> acceptWith(String disputeId, AcceptDispute params) {
    Request request =
        Request.post("v1", "disputes", disputeId, "accept").query(params).json(Map.of());
    return Call.data(transport, request, new TypeReference<Dispute>() {});
  }

  /**
   * Opens a dispute on a captured payment so dispute handling can be rehearsed. {@code POST
   * /v1/disputes}
   *
   * <p>Test keys only: a live key is refused with 403 {@code dispute_test_mode_only}. A charge has
   * at most one open dispute (409 {@code dispute_already_open}).
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Dispute> createTest(CreateTestDispute params) {
    Request request =
        Request.post("v1", "disputes")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Dispute>() {});
  }

  /**
   * Plays the issuer's decision on an open test dispute. <code>
   * POST /v1/disputes/&#123;id&#125;/close</code>
   *
   * <p>Test keys only: a live key is refused with 403 {@code dispute_test_mode_only}.
   *
   * @param disputeId the dispute id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Dispute> closeTest(String disputeId, CloseTestDispute params) {
    Request request =
        Request.post("v1", "disputes", disputeId, "close")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Dispute>() {});
  }
}
