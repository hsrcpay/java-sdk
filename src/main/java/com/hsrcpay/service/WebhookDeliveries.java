package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.WebhookDelivery;
import com.hsrcpay.param.ListWebhookDeliveries;

/** The webhook deliveries API. Get it with {@code Webhooks.deliveries()}. */
public final class WebhookDeliveries {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public WebhookDeliveries(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of deliveries, newest first. {@code GET /v1/webhooks/deliveries}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<WebhookDelivery>> list(ListWebhookDeliveries params) {
    return Call.page(
        transport,
        Request.get("v1", "webhooks", "deliveries").query(params),
        new TypeReference<Page<WebhookDelivery>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<WebhookDelivery>> list() {
    return list(ListWebhookDeliveries.empty());
  }

  /**
   * Returns one delivery with its attempts and its webhook. <code>
   * GET /v1/webhooks/deliveries/&#123;id&#125;</code>
   *
   * @param deliveryId the delivery id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<WebhookDelivery> retrieve(String deliveryId) {
    return Call.data(
        transport,
        Request.get("v1", "webhooks", "deliveries", deliveryId),
        new TypeReference<WebhookDelivery>() {});
  }
}
