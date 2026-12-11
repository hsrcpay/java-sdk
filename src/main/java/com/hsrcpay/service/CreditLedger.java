package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.CreditAdjustment;
import com.hsrcpay.model.CreditLedgerEntry;
import com.hsrcpay.param.AdjustCreditLedger;
import com.hsrcpay.param.ListCreditLedger;

/**
 * The per-feature credit ledger of one customer. Get it with {@code
 * CustomerEntitlements.creditLedger()}.
 *
 * <p>This is the balance of credit features, in feature units. The currency credit of a customer is
 * {@code customers().credits()}.
 */
public final class CreditLedger {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public CreditLedger(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of ledger entries, newest first. <code>
   * GET /v1/customers/&#123;id&#125;/credit-ledger</code>
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<CreditLedgerEntry>> list(String customerId, ListCreditLedger params) {
    Request request = Request.get("v1", "customers", customerId, "credit-ledger").query(params);
    return Call.page(transport, request, new TypeReference<Page<CreditLedgerEntry>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @param customerId the customer id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<CreditLedgerEntry>> list(String customerId) {
    return list(customerId, ListCreditLedger.empty());
  }

  /**
   * Corrects the balance of one credit feature. <code>
   * POST /v1/customers/&#123;id&#125;/credit-ledger/adjustments</code>
   *
   * <p>A negative amount draws on the spendable balance and is refused with {@code
   * insufficient_credit} when it holds less. Repeating {@code idempotency_key} with the same amount
   * returns the first result with {@code replayed: true}.
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CreditAdjustment> adjust(String customerId, AdjustCreditLedger params) {
    Request request =
        Request.post("v1", "customers", customerId, "credit-ledger", "adjustments")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<CreditAdjustment>() {});
  }
}
