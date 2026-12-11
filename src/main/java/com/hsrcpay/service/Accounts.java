package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Account;
import com.hsrcpay.param.UpdateAccount;

/** The account API. Get it with {@code HsrcpayClient.account()}. */
public final class Accounts {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Accounts(Transport transport) {
    this.transport = transport;
  }

  /**
   * Settings of the account: {@code retrieve}, {@code update} and {@code audit}.
   *
   * @return the API
   */
  public Settings settings() {
    return new Settings(transport);
  }

  /**
   * Activity feed of the account: {@code list} and {@code retrieve}.
   *
   * @return the API
   */
  public Activity activity() {
    return new Activity(transport);
  }

  /**
   * Returns the account. <code>GET /v1/accounts/&#123;id&#125;</code>
   *
   * @param accountId the account id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Account> retrieve(String accountId) {
    return Call.data(
        transport, Request.get("v1", "accounts", accountId), new TypeReference<Account>() {});
  }

  /**
   * Changes the profile of the account. Fields left out keep their value; metadata keys you send
   * overwrite the stored ones and the other keys stay. <code>PUT /v1/accounts/&#123;id&#125;</code>
   *
   * @param accountId the account id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Account> update(String accountId, UpdateAccount params) {
    Request request = Request.put("v1", "accounts", accountId).json(params);
    return Call.data(transport, request, new TypeReference<Account>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param accountId the account id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Account> update(String accountId) {
    return update(accountId, UpdateAccount.empty());
  }
}
