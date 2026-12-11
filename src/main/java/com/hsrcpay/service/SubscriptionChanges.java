package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.SubscriptionChange;
import com.hsrcpay.model.SubscriptionChangePreview;
import com.hsrcpay.param.CancelSubscriptionChange;
import com.hsrcpay.param.ChangeSubscription;
import java.util.List;

/** The changes API of subscriptions. Get it with {@code Subscriptions.changes()}. */
public final class SubscriptionChanges {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public SubscriptionChanges(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns the applied, scheduled and canceled changes of a subscription, as a plain list (not a
   * page). <code>GET /v1/subscriptions/&#123;id&#125;/changes</code>
   *
   * @param subscriptionId the subscription id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<SubscriptionChange>> list(String subscriptionId) {
    return Call.data(
        transport,
        Request.get("v1", "subscriptions", subscriptionId, "changes"),
        new TypeReference<List<SubscriptionChange>>() {});
  }

  /**
   * Shows what a change would charge or credit right now, without applying it. <code>
   * POST /v1/subscriptions/&#123;id&#125;/changes/preview</code>
   *
   * @param subscriptionId the subscription id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<SubscriptionChangePreview> preview(String subscriptionId, ChangeSubscription params) {
    Request request =
        Request.post("v1", "subscriptions", subscriptionId, "changes", "preview").json(params);
    return Call.data(transport, request, new TypeReference<SubscriptionChangePreview>() {});
  }

  /**
   * Upgrades, downgrades, changes a quantity, or adds or removes an item. <code>
   * POST /v1/subscriptions/&#123;id&#125;/changes</code>
   *
   * <p>An immediate change is prorated right away. When it owes an amount it is invoiced first:
   * with {@code pending_if_incomplete} (the default) it stays {@code pending_payment} until the
   * invoice is paid and ends {@code expired} or {@code payment_failed} when it is not; with {@code
   * allow_incomplete} it applies at once. A {@code period_end} change applies before the next
   * renewal.
   *
   * @param subscriptionId the subscription id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<SubscriptionChange> schedule(String subscriptionId, ChangeSubscription params) {
    Request request = Request.post("v1", "subscriptions", subscriptionId, "changes").json(params);
    return Call.data(transport, request, new TypeReference<SubscriptionChange>() {});
  }

  /**
   * Cancels a change scheduled for the end of the period; other statuses answer 409. <code>
   * POST /v1/subscriptions/&#123;id&#125;/changes/&#123;change_id&#125;/cancel</code>
   *
   * @param subscriptionId the subscription id
   * @param changeId the change id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<SubscriptionChange> cancel(
      String subscriptionId, String changeId, CancelSubscriptionChange params) {
    Request request =
        Request.post("v1", "subscriptions", subscriptionId, "changes", changeId, "cancel")
            .json(params);
    return Call.data(transport, request, new TypeReference<SubscriptionChange>() {});
  }

  /**
   * Same as {@link #cancel} with empty parameters.
   *
   * @param subscriptionId the subscription id
   * @param changeId the change id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<SubscriptionChange> cancel(String subscriptionId, String changeId) {
    return cancel(subscriptionId, changeId, CancelSubscriptionChange.empty());
  }
}
