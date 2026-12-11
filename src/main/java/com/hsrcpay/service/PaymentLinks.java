package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.OpenedPaymentLink;
import com.hsrcpay.model.PaymentLink;
import com.hsrcpay.model.PaymentLinkStats;
import com.hsrcpay.param.CreatePaymentLink;
import com.hsrcpay.param.ListPaymentLinks;
import com.hsrcpay.param.OpenPaymentLink;
import com.hsrcpay.param.UpdatePaymentLink;

/** The payment links API. Get it with {@code HsrcpayClient.paymentLinks()}. */
public final class PaymentLinks {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public PaymentLinks(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a payment link. {@code POST /v1/payment-links}
   *
   * <p>{@code FIXED} needs {@code fixed_amount}; {@code CUSTOMER_INPUT} needs {@code
   * customer_input_min} or {@code customer_input_max}; {@code LINE_ITEMS} takes no amount. {@code
   * REDIRECT} needs {@code after_completion_url}, {@code MESSAGE} needs {@code
   * after_completion_message}.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentLink> create(CreatePaymentLink params) {
    Request request =
        Request.post("v1", "payment-links")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<PaymentLink>() {});
  }

  /**
   * Returns one payment link. <code>GET /v1/payment-links/&#123;id&#125;</code>
   *
   * @param paymentLinkId the payment link id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentLink> retrieve(String paymentLinkId) {
    return Call.data(
        transport,
        Request.get("v1", "payment-links", paymentLinkId),
        new TypeReference<PaymentLink>() {});
  }

  /**
   * Returns one page of payment links. {@code GET /v1/payment-links}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PaymentLink>> list(ListPaymentLinks params) {
    return Call.page(
        transport,
        Request.get("v1", "payment-links").query(params),
        new TypeReference<Page<PaymentLink>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<PaymentLink>> list() {
    return list(ListPaymentLinks.empty());
  }

  /**
   * Changes a payment link; at least one field must be set. <code>
   * PATCH /v1/payment-links/&#123;id&#125;</code>
   *
   * @param paymentLinkId the payment link id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentLink> update(String paymentLinkId, UpdatePaymentLink params) {
    Request request = Request.patch("v1", "payment-links", paymentLinkId).json(params);
    return Call.data(transport, request, new TypeReference<PaymentLink>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param paymentLinkId the payment link id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentLink> update(String paymentLinkId) {
    return update(paymentLinkId, UpdatePaymentLink.empty());
  }

  /**
   * Archives a payment link: it stops new checkouts and stays readable. <code>
   * POST /v1/payment-links/&#123;id&#125;/archive</code>
   *
   * @param paymentLinkId the payment link id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentLink> archive(String paymentLinkId) {
    Request request = Request.post("v1", "payment-links", paymentLinkId, "archive");
    return Call.data(transport, request, new TypeReference<PaymentLink>() {});
  }

  /**
   * Creates a checkout session from a payment link and returns it with the URL to send the payer
   * to. <code>POST /v1/payment-links/&#123;id&#125;/open</code>
   *
   * <p>The link must be {@code ACTIVE}, not expired, and {@code FIXED} or {@code CUSTOMER_INPUT};
   * otherwise the API answers 422.
   *
   * @param paymentLinkId the payment link id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<OpenedPaymentLink> open(String paymentLinkId, OpenPaymentLink params) {
    Request request = Request.post("v1", "payment-links", paymentLinkId, "open").json(params);
    return Call.data(transport, request, new TypeReference<OpenedPaymentLink>() {});
  }

  /**
   * Same as {@link #open} with empty parameters.
   *
   * @param paymentLinkId the payment link id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<OpenedPaymentLink> open(String paymentLinkId) {
    return open(paymentLinkId, OpenPaymentLink.empty());
  }

  /**
   * Returns payment counts, the success rate, revenue per currency and the recent payments of a
   * link. <code>GET /v1/payment-links/&#123;id&#125;/stats</code>
   *
   * @param paymentLinkId the payment link id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentLinkStats> stats(String paymentLinkId) {
    Request request = Request.get("v1", "payment-links", paymentLinkId, "stats");
    return Call.data(transport, request, new TypeReference<PaymentLinkStats>() {});
  }
}
