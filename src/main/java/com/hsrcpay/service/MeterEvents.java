package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.MeterEventIngestResult;
import com.hsrcpay.param.IngestMeterEvents;
import java.util.List;

/** The usage events API. Get it with {@code HsrcpayClient.meterEvents()}. */
public final class MeterEvents {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public MeterEvents(Transport transport) {
    this.transport = transport;
  }

  /**
   * Sends one usage event or a batch of up to 500, and returns one result per event in request
   * order. {@code POST /v1/billing/meter-events}
   *
   * <p>Each result is {@code accepted}, {@code duplicate} (an event with the same {@code
   * identifier} is already stored) or {@code invalid} (not stored). An invalid event does not fail
   * a batch; a single event that is invalid fails the call with a 400 error that carries its code.
   * The request is not retried: set {@code identifier} on every event so a resent event is not
   * counted twice.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<MeterEventIngestResult>> ingest(IngestMeterEvents params) {
    Request request =
        Request.post("v1", "billing", "meter-events")
            .queryParam("account_id", params.query("account_id"))
            .json(params.value("events"));
    return Call.data(transport, request, new TypeReference<List<MeterEventIngestResult>>() {});
  }
}
