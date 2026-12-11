package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.CreatePaymentMethod;
import com.hsrcpay.model.CreateWalletPaymentMethod;
import com.hsrcpay.model.PaymentMethod;
import com.hsrcpay.param.AttachPaymentMethod;
import com.hsrcpay.param.CreateCryptoPaymentMethod;
import com.hsrcpay.param.ListPaymentMethods;
import java.util.Map;

/** The payment methods API. Get it with {@code HsrcpayClient.paymentMethods()}. */
public final class PaymentMethods {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public PaymentMethods(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of payment methods. {@code GET /v1/payment-methods}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PaymentMethod>> list(ListPaymentMethods params) {
    return Call.page(
        transport,
        Request.get("v1", "payment-methods").query(params),
        new TypeReference<Page<PaymentMethod>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PaymentMethod>> list() {
    return list(ListPaymentMethods.empty());
  }

  /**
   * Returns one payment method. <code>GET /v1/payment-methods/&#123;id&#125;</code>
   *
   * @param paymentMethodId the payment method id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentMethod> retrieve(String paymentMethodId) {
    return Call.data(
        transport,
        Request.get("v1", "payment-methods", paymentMethodId),
        new TypeReference<PaymentMethod>() {});
  }

  /**
   * Creates a wallet payment method. {@code POST /v1/payment-methods}
   *
   * @param params the wallet to create
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentMethod> create(CreateWalletPaymentMethod params) {
    Request request =
        Request.post("v1", "payment-methods").json(CreatePaymentMethod.wallet(params));
    return Call.data(transport, request, new TypeReference<PaymentMethod>() {});
  }

  /**
   * Creates a crypto payment method. {@code POST /v1/payment-methods}
   *
   * @param params the crypto method to create
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentMethod> create(CreateCryptoPaymentMethod params) {
    Request request =
        Request.post("v1", "payment-methods").json(CreatePaymentMethod.crypto(params));
    return Call.data(transport, request, new TypeReference<PaymentMethod>() {});
  }

  /**
   * Attaches a payment method to a customer. <code>POST /v1/payment-methods/&#123;id&#125;/attach
   * </code>
   *
   * <p>The method must be active and not a guest method; the customer must not be a guest and must
   * belong to the same account.
   *
   * @param paymentMethodId the payment method id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentMethod> attach(String paymentMethodId, AttachPaymentMethod params) {
    Request request = Request.post("v1", "payment-methods", paymentMethodId, "attach").json(params);
    return Call.data(transport, request, new TypeReference<PaymentMethod>() {});
  }

  /**
   * Takes a payment method off its customer. <code>POST /v1/payment-methods/&#123;id&#125;/detach
   * </code>
   *
   * @param paymentMethodId the payment method id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentMethod> detach(String paymentMethodId) {
    Request request =
        Request.post("v1", "payment-methods", paymentMethodId, "detach").json(Map.of());
    return Call.data(transport, request, new TypeReference<PaymentMethod>() {});
  }

  /**
   * Detaches a payment method from its customer and removes it. <code>
   * DELETE /v1/payment-methods/&#123;id&#125;</code>
   *
   * @param paymentMethodId the payment method id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> delete(String paymentMethodId) {
    return Call.empty(transport, Request.delete("v1", "payment-methods", paymentMethodId));
  }
}
