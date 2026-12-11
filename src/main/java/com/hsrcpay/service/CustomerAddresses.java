package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.CustomerAddress;
import com.hsrcpay.param.CreateCustomerAddress;
import com.hsrcpay.param.UpdateCustomerAddress;
import java.util.Map;

/** The addresses of a customer. Get it with {@code Customers.addresses()}. */
public final class CustomerAddresses {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public CustomerAddresses(Transport transport) {
    this.transport = transport;
  }

  /**
   * Adds an address to a customer. <code>POST /v1/customers/&#123;id&#125;/addresses</code>
   *
   * @param customerId the customer id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CustomerAddress> create(String customerId, CreateCustomerAddress params) {
    return Call.data(
        transport,
        Request.post("v1", "customers", customerId, "addresses").json(params),
        new TypeReference<CustomerAddress>() {});
  }

  /**
   * Changes fields of an address. <code>
   * PATCH /v1/customers/&#123;id&#125;/addresses/&#123;address_id&#125;</code>
   *
   * @param customerId the customer id
   * @param addressId the address id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CustomerAddress> update(
      String customerId, String addressId, UpdateCustomerAddress params) {
    Request request =
        Request.patch("v1", "customers", customerId, "addresses", addressId).json(params);
    return Call.data(transport, request, new TypeReference<CustomerAddress>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param customerId the customer id
   * @param addressId the address id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CustomerAddress> update(String customerId, String addressId) {
    return update(customerId, addressId, UpdateCustomerAddress.empty());
  }

  /**
   * Makes the address the default of its type. <code>
   * POST /v1/customers/&#123;id&#125;/addresses/&#123;address_id&#125;/mark-primary</code>
   *
   * @param customerId the customer id
   * @param addressId the address id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<CustomerAddress> markPrimary(String customerId, String addressId) {
    Request request =
        Request.post("v1", "customers", customerId, "addresses", addressId, "mark-primary")
            .json(Map.of());
    return Call.data(transport, request, new TypeReference<CustomerAddress>() {});
  }

  /**
   * Removes an address. <code>DELETE /v1/customers/&#123;id&#125;/addresses/&#123;address_id&#125;
   * </code>
   *
   * @param customerId the customer id
   * @param addressId the address id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> delete(String customerId, String addressId) {
    Request request = Request.delete("v1", "customers", customerId, "addresses", addressId);
    return Call.empty(transport, request);
  }
}
