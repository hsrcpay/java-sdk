package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Invoice;
import com.hsrcpay.param.CreateInvoice;
import com.hsrcpay.param.ListInvoices;
import com.hsrcpay.param.UpdateInvoice;
import java.util.Map;

/** The invoices API. Get it with {@code HsrcpayClient.invoices()}. */
public final class Invoices {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Invoices(Transport transport) {
    this.transport = transport;
  }

  /**
   * Line items of draft invoices.
   *
   * @return the API
   */
  public InvoiceLines lines() {
    return new InvoiceLines(transport);
  }

  /**
   * Creates a draft invoice for a customer, with optional line items. {@code POST /v1/invoices}
   *
   * <p>A platform-generated line type ({@code subscription}, {@code proration_credit}, {@code
   * proration_debit}, {@code credit}, {@code usage}, {@code overage}) is refused with 400 and the
   * error code {@code system_line_type_not_allowed}.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Invoice> create(CreateInvoice params) {
    Request request =
        Request.post("v1", "invoices")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Invoice>() {});
  }

  /**
   * Returns one invoice with its lines. <code>GET /v1/invoices/&#123;id&#125;</code>
   *
   * @param invoiceId the invoice id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Invoice> retrieve(String invoiceId) {
    return Call.data(
        transport, Request.get("v1", "invoices", invoiceId), new TypeReference<Invoice>() {});
  }

  /**
   * Returns one page of invoices, newest first. {@code GET /v1/invoices}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Invoice>> list(ListInvoices params) {
    return Call.page(
        transport,
        Request.get("v1", "invoices").query(params),
        new TypeReference<Page<Invoice>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Invoice>> list() {
    return list(ListInvoices.empty());
  }

  /**
   * Updates a draft invoice (description, collection behavior, metadata). <code>
   * PATCH /v1/invoices/&#123;id&#125;</code>
   *
   * @param invoiceId the invoice id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Invoice> update(String invoiceId, UpdateInvoice params) {
    Request request = Request.patch("v1", "invoices", invoiceId).json(Map.of("invoice", params));
    return Call.data(transport, request, new TypeReference<Invoice>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param invoiceId the invoice id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Invoice> update(String invoiceId) {
    return update(invoiceId, UpdateInvoice.empty());
  }

  /**
   * Deletes a draft invoice. <code>DELETE /v1/invoices/&#123;id&#125;</code>
   *
   * <p>The draft is voided and kept in the history; a credit applied to it goes back to the
   * customer.
   *
   * @param invoiceId the invoice id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> delete(String invoiceId) {
    return Call.empty(transport, Request.delete("v1", "invoices", invoiceId));
  }

  /**
   * Moves a draft invoice to {@code open}. <code>POST /v1/invoices/&#123;id&#125;/finalize</code>
   *
   * @param invoiceId the invoice id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Invoice> finalize(String invoiceId) {
    return Call.data(
        transport,
        Request.post("v1", "invoices", invoiceId, "finalize"),
        new TypeReference<Invoice>() {});
  }

  /**
   * Marks an {@code open} or {@code uncollectible} invoice as {@code paid}, for a payment collected
   * outside HSRCPay. <code>POST /v1/invoices/&#123;id&#125;/mark-paid</code>
   *
   * @param invoiceId the invoice id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Invoice> markPaid(String invoiceId) {
    return Call.data(
        transport,
        Request.post("v1", "invoices", invoiceId, "mark-paid"),
        new TypeReference<Invoice>() {});
  }

  /**
   * Writes off an {@code open} invoice as {@code uncollectible}; it can still be paid or voided
   * afterwards. <code>POST /v1/invoices/&#123;id&#125;/mark-uncollectible</code>
   *
   * @param invoiceId the invoice id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Invoice> markUncollectible(String invoiceId) {
    return Call.data(
        transport,
        Request.post("v1", "invoices", invoiceId, "mark-uncollectible"),
        new TypeReference<Invoice>() {});
  }

  /**
   * Voids a {@code draft}, {@code open} or {@code uncollectible} invoice. <code>
   * POST /v1/invoices/&#123;id&#125;/void</code>
   *
   * @param invoiceId the invoice id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Invoice> voidValue(String invoiceId) {
    return Call.data(
        transport,
        Request.post("v1", "invoices", invoiceId, "void"),
        new TypeReference<Invoice>() {});
  }
}
