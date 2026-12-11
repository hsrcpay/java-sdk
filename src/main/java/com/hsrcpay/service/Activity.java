package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.AccountActivityEvent;
import com.hsrcpay.model.AccountActivityPage;
import com.hsrcpay.param.ListAccountActivity;

/** The account activity API. Get it with {@code Accounts.activity()}. */
public final class Activity {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Activity(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one cursor page of the activity feed, newest first. Continue with {@code next_cursor}
   * as {@code starting_after}; {@code null} means the end. Actions of platform operators are not
   * listed. <code>GET /v1/accounts/&#123;id&#125;/activity</code>
   *
   * @param accountId the account id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<AccountActivityPage> list(String accountId, ListAccountActivity params) {
    Request request =
        Request.get("v1", "accounts", accountId, "activity")
            .query(params)
            .queryParam("actor_type", Request.joined(params.query("actor_type")));
    return Call.data(transport, request, new TypeReference<AccountActivityPage>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @param accountId the account id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<AccountActivityPage> list(String accountId) {
    return list(accountId, ListAccountActivity.empty());
  }

  /**
   * Returns one activity event. <code>GET /v1/accounts/&#123;id&#125;/activity/&#123;event_id&#125;
   * </code>
   *
   * @param accountId the account id
   * @param eventId the event id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<AccountActivityEvent> retrieve(String accountId, String eventId) {
    return Call.data(
        transport,
        Request.get("v1", "accounts", accountId, "activity", eventId),
        new TypeReference<AccountActivityEvent>() {});
  }
}
