package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.CustomerCreditBalance;
import com.hsrcpay.model.CustomerCreditTransaction;
import com.hsrcpay.param.AdjustCustomerCredit;
import com.hsrcpay.param.ApplyCustomerCredit;
import com.hsrcpay.param.IssueCustomerCredit;
import com.hsrcpay.param.ListCreditBalances;
import com.hsrcpay.param.ListCreditTransactions;
import java.util.List;

/**
 * The customer credit API. Get it with {@code Customers.credits()}.
 *
 * <p>These calls take no {@code account_id}: the customer id already identifies the account.
 */
public final class CustomerCredits {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public CustomerCredits(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one balance per currency the customer holds credit in. <code>
   * GET /v1/customers/&#123;id&#125;/credits/balance</code>
   *
   * @param customerId the customer id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<CustomerCreditBalance>> balance(String customerId) {
    return balanceWith(customerId, ListCreditBalances.empty());
  }

  /**
   * Returns the balances of a customer, filtered. <code>
   * GET /v1/customers/&#123;id&#125;/credits/balance</code>
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<CustomerCreditBalance>> balanceWith(
      String customerId, ListCreditBalances params) {
    Request request =
        Request.get("v1", "customers", customerId, "credits", "balance").query(params);
    return Call.data(transport, request, new TypeReference<List<CustomerCreditBalance>>() {});
  }

  /**
   * Returns one page of credit transactions, newest first. <code>
   * GET /v1/customers/&#123;id&#125;/credits/transactions</code>
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<CustomerCreditTransaction>> transactions(
      String customerId, ListCreditTransactions params) {
    Request request =
        Request.get("v1", "customers", customerId, "credits", "transactions").query(params);
    return Call.page(transport, request, new TypeReference<Page<CustomerCreditTransaction>>() {});
  }

  /**
   * Same as {@link #transactions} with empty parameters.
   *
   * @param customerId the customer id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<CustomerCreditTransaction>> transactions(String customerId) {
    return transactions(customerId, ListCreditTransactions.empty());
  }

  /**
   * Grants credit to a customer. {@code amount} must be positive. <code>
   * POST /v1/customers/&#123;id&#125;/credits/issue</code>
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CustomerCreditTransaction> issue(String customerId, IssueCustomerCredit params) {
    Request request = Request.post("v1", "customers", customerId, "credits", "issue").json(params);
    return Call.data(transport, request, new TypeReference<CustomerCreditTransaction>() {});
  }

  /**
   * Applies available credit to a draft invoice of the customer, up to {@code max_amount} when
   * given. <code>POST /v1/customers/&#123;id&#125;/credits/apply</code>
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CustomerCreditTransaction> apply(String customerId, ApplyCustomerCredit params) {
    Request request = Request.post("v1", "customers", customerId, "credits", "apply").json(params);
    return Call.data(transport, request, new TypeReference<CustomerCreditTransaction>() {});
  }

  /**
   * Corrects a balance up or down. <code>POST /v1/customers/&#123;id&#125;/credits/adjust</code>
   *
   * <p>{@code amount} is non-zero and must not overdraw the balance.
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CustomerCreditTransaction> adjust(String customerId, AdjustCustomerCredit params) {
    Request request = Request.post("v1", "customers", customerId, "credits", "adjust").json(params);
    return Call.data(transport, request, new TypeReference<CustomerCreditTransaction>() {});
  }
}
