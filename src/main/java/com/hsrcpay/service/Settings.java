package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.AccountSettings;
import com.hsrcpay.model.SettingsAuditEntry;
import com.hsrcpay.param.ListSettingsAudit;
import com.hsrcpay.param.UpdateAccountSettings;
import java.util.List;

/** The account settings API. Get it with {@code Accounts.settings()}. */
public final class Settings {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Settings(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns every setting with its effective value, default and constraints for the mode of the key
   * (live or sandbox). <code>GET /v1/accounts/&#123;id&#125;/settings</code>
   *
   * @param accountId the account id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<AccountSettings> retrieve(String accountId) {
    return Call.data(
        transport,
        Request.get("v1", "accounts", accountId, "settings"),
        new TypeReference<AccountSettings>() {});
  }

  /**
   * Changes settings, all or nothing, and returns every setting.
   *
   * <p>A secret key cannot change settings flagged {@code sensitive} (403); change those in the
   * dashboard. A mismatch with {@code expected} fails with 409 {@code setting_conflict}. <code>
   * PATCH /v1/accounts/&#123;id&#125;/settings</code>
   *
   * @param accountId the account id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<AccountSettings> update(String accountId, UpdateAccountSettings params) {
    Request request = Request.patch("v1", "accounts", accountId, "settings").json(params);
    return Call.data(transport, request, new TypeReference<AccountSettings>() {});
  }

  /**
   * Returns the change log of the settings, newest first, as a plain list (not a page). Continue
   * with the {@code id} of the last entry as {@code starting_after}. <code>
   * GET /v1/accounts/&#123;id&#125;/settings/audit</code>
   *
   * @param accountId the account id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<SettingsAuditEntry>> audit(String accountId, ListSettingsAudit params) {
    Request request = Request.get("v1", "accounts", accountId, "settings", "audit").query(params);
    return Call.data(transport, request, new TypeReference<List<SettingsAuditEntry>>() {});
  }

  /**
   * Same as {@link #audit} with empty parameters.
   *
   * @param accountId the account id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<SettingsAuditEntry>> audit(String accountId) {
    return audit(accountId, ListSettingsAudit.empty());
  }
}
