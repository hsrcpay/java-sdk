package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.ConfigRouting;
import com.hsrcpay.model.PaymentProviderConfig;
import com.hsrcpay.param.CreatePaymentProviderConfig;
import com.hsrcpay.param.GetConfigRouting;
import com.hsrcpay.param.ListPaymentProviderConfigs;
import com.hsrcpay.param.UpdatePaymentProviderConfig;

/** The payment provider configs API. Get it with {@code HsrcpayClient.paymentProviderConfigs()}. */
public final class PaymentProviderConfigs {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public PaymentProviderConfigs(Transport transport) {
    this.transport = transport;
  }

  /**
   * Fee rules of a config: {@code list}, {@code create}, {@code update}, {@code delete} and {@code
   * options}.
   *
   * @return the API
   */
  public FeeRules feeRules() {
    return new FeeRules(transport);
  }

  /**
   * Returns one page of the account's configs. Secret credentials are masked. {@code GET
   * /v1/payment-provider-configs}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PaymentProviderConfig>> list(ListPaymentProviderConfigs params) {
    return Call.page(
        transport,
        Request.get("v1", "payment-provider-configs").query(params),
        new TypeReference<Page<PaymentProviderConfig>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PaymentProviderConfig>> list() {
    return list(ListPaymentProviderConfigs.empty());
  }

  /**
   * Connects the account to a provider after validating the credentials, options and capabilities
   * against the provider definition. The API requires {@code account_id} here, even with a secret
   * key. {@code POST /v1/payment-provider-configs}
   *
   * @param accountId the account id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentProviderConfig> create(String accountId, CreatePaymentProviderConfig params) {
    Request request =
        Request.post("v1", "payment-provider-configs")
            .queryParam("account_id", accountId)
            .json(params);
    return Call.data(transport, request, new TypeReference<PaymentProviderConfig>() {});
  }

  /**
   * Returns one config with its fee rules and {@code definition_issues}. <code>
   * GET /v1/payment-provider-configs/&#123;id&#125;</code>
   *
   * @param configId the config id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentProviderConfig> retrieve(String configId) {
    return Call.data(
        transport,
        Request.get("v1", "payment-provider-configs", configId),
        new TypeReference<PaymentProviderConfig>() {});
  }

  /**
   * Changes a config. Fields left out keep their value; inside {@code credentials} and {@code
   * options}, keys left out keep their stored value. Credentials, options and capabilities are
   * validated again together. <code>PUT /v1/payment-provider-configs/&#123;id&#125;</code>
   *
   * @param configId the config id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentProviderConfig> update(String configId, UpdatePaymentProviderConfig params) {
    Request request = Request.put("v1", "payment-provider-configs", configId).json(params);
    return Call.data(transport, request, new TypeReference<PaymentProviderConfig>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param configId the config id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentProviderConfig> update(String configId) {
    return update(configId, UpdatePaymentProviderConfig.empty());
  }

  /**
   * Deletes a config; charges keep pointing to it. Returns {@code true} on success. <code>
   * DELETE /v1/payment-provider-configs/&#123;id&#125;</code>
   *
   * @param configId the config id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Boolean> delete(String configId) {
    return Call.data(
        transport,
        Request.delete("v1", "payment-provider-configs", configId),
        new TypeReference<Boolean>() {});
  }

  /**
   * Returns the rules of the active routing policy that use the config. <code>
   * GET /v1/payment-provider-configs/&#123;id&#125;/routing</code>
   *
   * @param configId the config id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<ConfigRouting> routing(String configId) {
    return routingWith(configId, GetConfigRouting.empty());
  }

  /**
   * Returns the rules of the active routing policy of the given account that use the config. <code>
   * GET /v1/payment-provider-configs/&#123;id&#125;/routing</code>
   *
   * @param configId the config id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<ConfigRouting> routingWith(String configId, GetConfigRouting params) {
    Request request =
        Request.get("v1", "payment-provider-configs", configId, "routing").query(params);
    return Call.data(transport, request, new TypeReference<ConfigRouting>() {});
  }
}
