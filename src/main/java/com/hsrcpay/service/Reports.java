package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.PaymentsSummary;
import com.hsrcpay.model.ReportExport;
import com.hsrcpay.param.ExportReport;
import com.hsrcpay.param.GetPaymentsSummary;

/** The reports API. Get it with {@code HsrcpayClient.reports()}. */
public final class Reports {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Reports(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns collected volume, completed refunds and disputes per currency, with a zero-filled daily
   * series. A range longer than 366 days fails with 400 {@code report_range_too_long}. {@code GET
   * /v1/reports/payments-summary}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentsSummary> paymentsSummary(GetPaymentsSummary params) {
    return Call.data(
        transport,
        Request.get("v1", "reports", "payments-summary").query(params),
        new TypeReference<PaymentsSummary>() {});
  }

  /**
   * Same as {@link #paymentsSummary} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<PaymentsSummary> paymentsSummary() {
    return paymentsSummary(GetPaymentsSummary.empty());
  }

  /**
   * Returns one dataset created in the range as CSV text. Amounts are minor units, times ISO 8601
   * UTC. A range with more than 20000 rows fails with 400 {@code report_too_large}. {@code POST
   * /v1/reports/export}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<ReportExport> export(ExportReport params) {
    Request request =
        Request.post("v1", "reports", "export")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<ReportExport>() {});
  }
}
