package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.UpdateWebhook;
import com.hsrcpay.model.Webhook;
import com.hsrcpay.model.WebhookSecret;
import com.hsrcpay.param.CreateWebhook;
import com.hsrcpay.param.ListWebhooks;
import java.util.List;

/** The webhooks API. Get it with {@code HsrcpayClient.webhooks()}. */
public final class Webhooks {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Webhooks(Transport transport) {
    this.transport = transport;
  }

  /**
   * Deliveries of the account's webhooks: {@code list} and {@code retrieve}.
   *
   * @return the API
   */
  public WebhookDeliveries deliveries() {
    return new WebhookDeliveries(transport);
  }

  /**
   * Returns every webhook endpoint of the account, as a plain list (not a page). {@code GET
   * /v1/webhooks}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<Webhook>> list(ListWebhooks params) {
    return Call.data(
        transport,
        Request.get("v1", "webhooks").query(params),
        new TypeReference<List<Webhook>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<Webhook>> list() {
    return list(ListWebhooks.empty());
  }

  /**
   * Registers a webhook endpoint. The server generates its signing secret; read it with {@code
   * secret}. {@code POST /v1/webhooks}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Webhook> create(CreateWebhook params) {
    Request request =
        Request.post("v1", "webhooks")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Webhook>() {});
  }

  /**
   * Returns one webhook endpoint. <code>GET /v1/webhooks/&#123;id&#125;</code>
   *
   * @param webhookId the webhook id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Webhook> retrieve(String webhookId) {
    return Call.data(
        transport, Request.get("v1", "webhooks", webhookId), new TypeReference<Webhook>() {});
  }

  /**
   * Changes the URL, the events or the signing secret of a webhook. Fields left out keep their
   * value; a new {@code endpoint} or {@code secret} applies from the next delivery. <code>
   * PUT /v1/webhooks/&#123;id&#125;</code>
   *
   * @param webhookId the webhook id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Webhook> update(String webhookId, UpdateWebhook params) {
    Request request = Request.put("v1", "webhooks", webhookId).json(params);
    return Call.data(transport, request, new TypeReference<Webhook>() {});
  }

  /**
   * Deletes a webhook endpoint. Pending deliveries may be cancelled. <code>
   * DELETE /v1/webhooks/&#123;id&#125;</code>
   *
   * @param webhookId the webhook id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> delete(String webhookId) {
    return Call.empty(transport, Request.delete("v1", "webhooks", webhookId));
  }

  /**
   * Returns the raw signing secret of a webhook. Store it like a password and never log it. <code>
   * GET /v1/webhooks/&#123;id&#125;/secret</code>
   *
   * @param webhookId the webhook id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<WebhookSecret> secret(String webhookId) {
    return Call.data(
        transport,
        Request.get("v1", "webhooks", webhookId, "secret"),
        new TypeReference<WebhookSecret>() {});
  }
}
