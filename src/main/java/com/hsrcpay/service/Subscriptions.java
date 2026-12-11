package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Subscription;
import com.hsrcpay.param.CancelSubscription;
import com.hsrcpay.param.CreateSubscription;
import com.hsrcpay.param.ListSubscriptions;
import com.hsrcpay.param.UpdateSubscription;
import java.util.Map;

/** The subscriptions API. Get it with {@code HsrcpayClient.subscriptions()}. */
public final class Subscriptions {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Subscriptions(Transport transport) {
    this.transport = transport;
  }

  /**
   * Plan, quantity and item changes of subscriptions.
   *
   * @return the API
   */
  public SubscriptionChanges changes() {
    return new SubscriptionChanges(transport);
  }

  /**
   * Creates a subscription with one to 20 recurring items that share one billing cadence. {@code
   * POST /v1/subscriptions}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Subscription> create(CreateSubscription params) {
    Request request =
        Request.post("v1", "subscriptions")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Subscription>() {});
  }

  /**
   * Returns one subscription with its items and dunning state. <code>
   * GET /v1/subscriptions/&#123;id&#125;</code>
   *
   * @param subscriptionId the subscription id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Subscription> retrieve(String subscriptionId) {
    return Call.data(
        transport,
        Request.get("v1", "subscriptions", subscriptionId),
        new TypeReference<Subscription>() {});
  }

  /**
   * Returns one page of subscriptions, optionally filtered by customer or status. {@code GET
   * /v1/subscriptions}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Subscription>> list(ListSubscriptions params) {
    return Call.page(
        transport,
        Request.get("v1", "subscriptions").query(params),
        new TypeReference<Page<Subscription>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Subscription>> list() {
    return list(ListSubscriptions.empty());
  }

  /**
   * Updates the payment method, metadata, collection behavior or days until due. <code>
   * PATCH /v1/subscriptions/&#123;id&#125;</code>
   *
   * <p>A new payment method on a subscription in dunning schedules an immediate retry with it.
   *
   * @param subscriptionId the subscription id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Subscription> update(String subscriptionId, UpdateSubscription params) {
    Request request =
        Request.patch("v1", "subscriptions", subscriptionId).json(Map.of("subscription", params));
    return Call.data(transport, request, new TypeReference<Subscription>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param subscriptionId the subscription id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Subscription> update(String subscriptionId) {
    return update(subscriptionId, UpdateSubscription.empty());
  }

  /**
   * Cancels a subscription immediately (the default) or at the end of the current period. <code>
   * POST /v1/subscriptions/&#123;id&#125;/cancel</code>
   *
   * <p>Automatic collection stops; open invoices stay open and payable until they are paid or
   * voided with {@code invoices().void(...)}. {@code prorate} only applies to an immediate cancel;
   * with {@code cancel_at_period_end} the API answers 400.
   *
   * @param subscriptionId the subscription id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Subscription> cancel(String subscriptionId, CancelSubscription params) {
    Request request =
        Request.post("v1", "subscriptions", subscriptionId, "cancel")
            .json(Map.of("cancel", params));
    return Call.data(transport, request, new TypeReference<Subscription>() {});
  }

  /**
   * Same as {@link #cancel} with empty parameters.
   *
   * @param subscriptionId the subscription id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Subscription> cancel(String subscriptionId) {
    return cancel(subscriptionId, CancelSubscription.empty());
  }

  /**
   * Clears {@code cancel_at_period_end} on a subscription scheduled to cancel. <code>
   * POST /v1/subscriptions/&#123;id&#125;/resume</code>
   *
   * @param subscriptionId the subscription id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Subscription> resume(String subscriptionId) {
    return Call.data(
        transport,
        Request.post("v1", "subscriptions", subscriptionId, "resume"),
        new TypeReference<Subscription>() {});
  }
}
