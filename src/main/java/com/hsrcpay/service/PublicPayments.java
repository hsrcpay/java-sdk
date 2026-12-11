package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.AvailableMethods;
import com.hsrcpay.model.ConfirmedPayment;
import com.hsrcpay.model.Payment;
import com.hsrcpay.model.Timeline;
import com.hsrcpay.param.ConfirmPayment;
import com.hsrcpay.param.ListTimeline;
import com.hsrcpay.param.RetrievePayment;

/**
 * The payment calls open to a publishable key. Get it with {@code HsrcpayPublicClient.payments()}.
 *
 * <p>The payment id comes from preparing a checkout session. Creating, capturing, cancelling and
 * refunding need a secret key and {@code HsrcpayClient.payments()}.
 */
public final class PublicPayments {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public PublicPayments(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one payment. <code>GET /v1/payments/&#123;id&#125;</code>
   *
   * @param paymentId the payment id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> retrieve(String paymentId) {
    return Call.data(
        transport,
        Request.get("v1", "payments", paymentId).query(RetrievePayment.empty()),
        new TypeReference<Payment>() {});
  }

  /**
   * Returns one payment, with the expansions in {@code params}. <code>
   * GET /v1/payments/&#123;id&#125;</code>
   *
   * @param paymentId the payment id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> retrieveWith(String paymentId, RetrievePayment params) {
    return Call.data(
        transport,
        Request.get("v1", "payments", paymentId).query(params),
        new TypeReference<Payment>() {});
  }

  /**
   * Attaches the payer's payment method and runs the attempt. <code>
   * POST /v1/payments/&#123;id&#125;/confirm</code>
   *
   * <p>Pass an idempotency key with {@code Call.idempotencyKey()} so the SDK can retry the call
   * safely.
   *
   * @param paymentId the payment id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<ConfirmedPayment> confirm(String paymentId, ConfirmPayment params) {
    return Call.data(
        transport,
        Request.post("v1", "payments", paymentId, "confirm").json(params).honorsIdempotencyKey(),
        new TypeReference<ConfirmedPayment>() {});
  }

  /**
   * Lists the payment methods this payment can be paid with. <code>
   * GET /v1/payments/&#123;id&#125;/methods</code>
   *
   * @param paymentId the payment id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<AvailableMethods> methods(String paymentId) {
    return Call.data(
        transport,
        Request.get("v1", "payments", paymentId, "methods"),
        new TypeReference<AvailableMethods>() {});
  }

  /**
   * Returns one page of the timeline of a payment, oldest first. <code>
   * GET /v1/payments/&#123;id&#125;/timeline</code>
   *
   * @param paymentId the payment id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Timeline> timeline(String paymentId, ListTimeline params) {
    return Call.data(
        transport,
        Request.get("v1", "payments", paymentId, "timeline").query(params),
        new TypeReference<Timeline>() {});
  }

  /**
   * Same as {@link #timeline} with empty parameters.
   *
   * @param paymentId the payment id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Timeline> timeline(String paymentId) {
    return timeline(paymentId, ListTimeline.empty());
  }
}
