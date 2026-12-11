package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.AvailableMethods;
import com.hsrcpay.model.ConfirmedPayment;
import com.hsrcpay.model.Payment;
import com.hsrcpay.model.Timeline;
import com.hsrcpay.param.ConfirmPayment;
import com.hsrcpay.param.CreatePayment;
import com.hsrcpay.param.ListPayments;
import com.hsrcpay.param.ListTimeline;
import com.hsrcpay.param.RefundPayment;
import com.hsrcpay.param.RetrievePayment;

/** The payments API. Get it with {@code HsrcpayClient.payments()}. */
public final class Payments {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Payments(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a payment in {@code CREATED}. {@code POST /v1/payments}
   *
   * <p>Without {@code amount} and {@code price_id} the API charges 100 minor units.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> create(CreatePayment params) {
    return Call.data(
        transport,
        Request.post("v1", "payments")
            .queryParam("account_id", params.query("account_id"))
            .json(params),
        new TypeReference<Payment>() {});
  }

  /**
   * Same as {@link #create} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> create() {
    return create(CreatePayment.empty());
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
   * Returns one page of the payments of an account. {@code GET /v1/payments}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Payment>> list(ListPayments params) {
    return Call.page(
        transport,
        Request.get("v1", "payments").query(params),
        new TypeReference<Page<Payment>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Payment>> list() {
    return list(ListPayments.empty());
  }

  /**
   * Attaches a payment method and runs the attempt. <code>POST /v1/payments/&#123;id&#125;/confirm
   * </code>
   *
   * <p>Pass an idempotency key with {@code Call.idempotencyKey()}: the same key on the same payment
   * returns the first result instead of confirming again, and only then does the SDK retry the
   * call. While the outcome of an earlier attempt is unknown the API answers {@code 409} with
   * {@code payment_outcome_pending}.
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
   * Captures an authorized payment in full. <code>POST /v1/payments/&#123;id&#125;/capture</code>
   *
   * @param paymentId the payment id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> capture(String paymentId) {
    return Call.data(
        transport,
        Request.post("v1", "payments", paymentId, "capture"),
        new TypeReference<Payment>() {});
  }

  /**
   * Voids an authorized payment before capture. <code>POST /v1/payments/&#123;id&#125;/cancel
   * </code>
   *
   * @param paymentId the payment id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> cancel(String paymentId) {
    return Call.data(
        transport,
        Request.post("v1", "payments", paymentId, "cancel"),
        new TypeReference<Payment>() {});
  }

  /**
   * Refunds a succeeded payment in full. <code>POST /v1/payments/&#123;id&#125;/refund</code>
   *
   * <p>On a crypto payment in {@code REQUIRES_REVIEW} it returns everything received and cancels
   * the payment.
   *
   * @param paymentId the payment id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> refund(String paymentId, RefundPayment params) {
    return Call.data(
        transport,
        Request.post("v1", "payments", paymentId, "refund").json(params),
        new TypeReference<Payment>() {});
  }

  /**
   * Same as {@link #refund} with empty parameters.
   *
   * @param paymentId the payment id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> refund(String paymentId) {
    return refund(paymentId, RefundPayment.empty());
  }

  /**
   * Accepts the received funds of a crypto payment in {@code REQUIRES_REVIEW}; the payment
   * succeeds. <code>POST /v1/payments/&#123;id&#125;/accept</code>
   *
   * <p>Underpaid: the received amount is captured at the quote rate. Overpaid: the full amount is
   * captured; return the difference with a refund that sets {@code overpay_return}.
   *
   * @param paymentId the payment id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Payment> accept(String paymentId) {
    return Call.data(
        transport,
        Request.post("v1", "payments", paymentId, "accept"),
        new TypeReference<Payment>() {});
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
   * <p>The timeline is cursor based: pass the last entry id as {@code starting_after} while {@code
   * has_more} is true. The merchant can switch it off for API keys; the API then answers {@code
   * 403}.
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
