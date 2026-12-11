package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Customer;
import com.hsrcpay.param.CreateCustomer;
import com.hsrcpay.param.ListCustomers;
import com.hsrcpay.param.UpdateCustomer;

/** The customers API. Get it with {@code HsrcpayClient.customers()}. */
public final class Customers {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Customers(Transport transport) {
    this.transport = transport;
  }

  /**
   * The currency credit of a customer: {@code balance}, {@code transactions}, {@code issue}, {@code
   * apply} and {@code adjust}.
   *
   * @return the API
   */
  public CustomerCredits credits() {
    return new CustomerCredits(transport);
  }

  /**
   * The addresses of a customer.
   *
   * @return the API
   */
  public CustomerAddresses addresses() {
    return new CustomerAddresses(transport);
  }

  /**
   * Creates a customer. {@code POST /v1/customers}
   *
   * <p>{@code external_reference} must be unique per account among live customers; a taken one is
   * refused with 409 and the error code {@code external_reference_taken}.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Customer> create(CreateCustomer params) {
    Request request =
        Request.post("v1", "customers")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Customer>() {});
  }

  /**
   * Returns one customer with its addresses. <code>GET /v1/customers/&#123;id&#125;</code>
   *
   * @param customerId the customer id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Customer> retrieve(String customerId) {
    return Call.data(
        transport, Request.get("v1", "customers", customerId), new TypeReference<Customer>() {});
  }

  /**
   * Returns one page of customers. {@code GET /v1/customers}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Customer>> list(ListCustomers params) {
    return Call.page(
        transport,
        Request.get("v1", "customers").query(params),
        new TypeReference<Page<Customer>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Customer>> list() {
    return list(ListCustomers.empty());
  }

  /**
   * Changes the profile, contact fields and metadata of a customer. <code>
   * PATCH /v1/customers/&#123;id&#125;</code>
   *
   * <p>Structured addresses are changed through {@code addresses()}.
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Customer> update(String customerId, UpdateCustomer params) {
    return Call.data(
        transport,
        Request.patch("v1", "customers", customerId).json(params),
        new TypeReference<Customer>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param customerId the customer id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Customer> update(String customerId) {
    return update(customerId, UpdateCustomer.empty());
  }

  /**
   * Soft-deletes a customer. <code>DELETE /v1/customers/&#123;id&#125;</code>
   *
   * <p>A customer that still has a subscription is refused with 409 and the error code {@code
   * customer_has_active_subscriptions}: cancel the subscriptions first.
   *
   * @param customerId the customer id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> delete(String customerId) {
    return Call.empty(transport, Request.delete("v1", "customers", customerId));
  }

  /**
   * The entitlements of a customer: {@code active}, plus {@code grants()} and {@code
   * creditLedger()}.
   *
   * @return the API
   */
  public CustomerEntitlements entitlements() {
    return new CustomerEntitlements(transport);
  }
}
