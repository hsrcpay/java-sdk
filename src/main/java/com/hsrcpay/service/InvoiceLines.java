package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.InvoiceLineItem;
import com.hsrcpay.param.NewInvoiceLine;
import com.hsrcpay.param.UpdateInvoiceLine;
import java.util.Map;

/**
 * The line items API of invoices. Get it with {@code Invoices.lines()}.
 *
 * <p>A refused line change carries a short code in {@code Error.errorCode()}: {@code
 * invoice_not_draft} (409) when the invoice is no longer a draft, {@code system_line_not_removable}
 * (409) when removing a platform-generated line, {@code system_line_type_not_allowed} (400) when
 * adding a platform-generated line type.
 */
public final class InvoiceLines {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public InvoiceLines(Transport transport) {
    this.transport = transport;
  }

  /**
   * Adds a line item to a draft invoice. <code>POST /v1/invoices/&#123;id&#125;/lines</code>
   *
   * <p>Refused with {@code invoice_not_draft} (409) when the invoice is not a draft, and with
   * {@code system_line_type_not_allowed} (400) for a platform-generated line type.
   *
   * @param invoiceId the invoice id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<InvoiceLineItem> add(String invoiceId, NewInvoiceLine params) {
    Request request = Request.post("v1", "invoices", invoiceId, "lines").json(params);
    return Call.data(transport, request, new TypeReference<InvoiceLineItem>() {});
  }

  /**
   * Changes a line item of a draft invoice. <code>
   * PATCH /v1/invoices/&#123;id&#125;/lines/&#123;line_id&#125;</code>
   *
   * <p>Refused with {@code invoice_not_draft} (409) when the invoice is not a draft.
   *
   * @param invoiceId the invoice id
   * @param lineId the line id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<InvoiceLineItem> update(String invoiceId, String lineId, UpdateInvoiceLine params) {
    Request request =
        Request.patch("v1", "invoices", invoiceId, "lines", lineId).json(Map.of("line", params));
    return Call.data(transport, request, new TypeReference<InvoiceLineItem>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param invoiceId the invoice id
   * @param lineId the line id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<InvoiceLineItem> update(String invoiceId, String lineId) {
    return update(invoiceId, lineId, UpdateInvoiceLine.empty());
  }

  /**
   * Removes a line item from a draft invoice. <code>
   * DELETE /v1/invoices/&#123;id&#125;/lines/&#123;line_id&#125;</code>
   *
   * <p>Refused with {@code invoice_not_draft} (409) when the invoice is not a draft, and with
   * {@code system_line_not_removable} (409) for a platform-generated line.
   *
   * @param invoiceId the invoice id
   * @param lineId the line id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> remove(String invoiceId, String lineId) {
    return Call.empty(transport, Request.delete("v1", "invoices", invoiceId, "lines", lineId));
  }
}
