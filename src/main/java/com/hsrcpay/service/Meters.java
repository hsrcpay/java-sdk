package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Meter;
import com.hsrcpay.model.MeterEventSummary;
import com.hsrcpay.param.CreateMeter;
import com.hsrcpay.param.ListMeterEventSummaries;
import com.hsrcpay.param.ListMeters;
import com.hsrcpay.param.MeterScope;
import com.hsrcpay.param.UpdateMeter;
import java.util.List;

/** The meters API. Get it with {@code HsrcpayClient.meters()}. */
public final class Meters {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Meters(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a meter. {@code POST /v1/billing/meters}
   *
   * <p>{@code event_name} is unique per account (409 with the error code {@code event_name_taken}).
   * {@code event_name}, {@code aggregation}, {@code value_key} and {@code customer_key} are fixed
   * after creation.
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> create(CreateMeter params) {
    Request request =
        Request.post("v1", "billing", "meters")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Meter>() {});
  }

  /**
   * Returns one page of meters, optionally filtered by status. {@code GET /v1/billing/meters}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Meter>> list(ListMeters params) {
    return Call.page(
        transport,
        Request.get("v1", "billing", "meters").query(params),
        new TypeReference<Page<Meter>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Meter>> list() {
    return list(ListMeters.empty());
  }

  /**
   * Returns one meter. A meter of another account answers 404. <code>
   * GET /v1/billing/meters/&#123;id&#125;</code>
   *
   * @param meterId the meter id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> retrieve(String meterId) {
    return retrieveWith(meterId, MeterScope.empty());
  }

  /**
   * Returns one meter of the given account. <code>GET /v1/billing/meters/&#123;id&#125;</code>
   *
   * @param meterId the meter id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> retrieveWith(String meterId, MeterScope params) {
    return Call.data(
        transport,
        Request.get("v1", "billing", "meters", meterId).query(params),
        new TypeReference<Meter>() {});
  }

  /**
   * Changes {@code display_name} or {@code status}. <code>PATCH /v1/billing/meters/&#123;id&#125;
   * </code>
   *
   * <p>{@code event_name}, {@code aggregation}, {@code value_key} and {@code customer_key} are
   * fixed: the stored value is a no-op, a different value answers 400 with the error code {@code
   * immutable_field} and the field in {@code details.field}.
   *
   * @param meterId the meter id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> update(String meterId, UpdateMeter params) {
    Request request =
        Request.patch("v1", "billing", "meters", meterId)
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Meter>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param meterId the meter id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> update(String meterId) {
    return update(meterId, UpdateMeter.empty());
  }

  /**
   * Stops the meter from accepting new events; its data stays. <code>
   * POST /v1/billing/meters/&#123;id&#125;/deactivate</code>
   *
   * @param meterId the meter id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> deactivate(String meterId) {
    return deactivateWith(meterId, MeterScope.empty());
  }

  /**
   * Deactivates a meter of the given account. <code>
   * POST /v1/billing/meters/&#123;id&#125;/deactivate</code>
   *
   * @param meterId the meter id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> deactivateWith(String meterId, MeterScope params) {
    return Call.data(
        transport,
        Request.post("v1", "billing", "meters", meterId, "deactivate").query(params),
        new TypeReference<Meter>() {});
  }

  /**
   * Lets the meter accept events again. <code>POST /v1/billing/meters/&#123;id&#125;/reactivate
   * </code>
   *
   * @param meterId the meter id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> reactivate(String meterId) {
    return reactivateWith(meterId, MeterScope.empty());
  }

  /**
   * Reactivates a meter of the given account. <code>
   * POST /v1/billing/meters/&#123;id&#125;/reactivate</code>
   *
   * @param meterId the meter id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Meter> reactivateWith(String meterId, MeterScope params) {
    return Call.data(
        transport,
        Request.post("v1", "billing", "meters", meterId, "reactivate").query(params),
        new TypeReference<Meter>() {});
  }

  /**
   * Returns the usage of one customer on the meter per UTC hour or UTC day, as a plain list. <code>
   * GET /v1/billing/meters/&#123;id&#125;/event-summaries</code>
   *
   * <p>Built from processed events; windows without data are left out. A range that yields more
   * than 1000 windows is refused.
   *
   * @param meterId the meter id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<MeterEventSummary>> eventSummaries(
      String meterId, ListMeterEventSummaries params) {
    return Call.data(
        transport,
        Request.get("v1", "billing", "meters", meterId, "event-summaries").query(params),
        new TypeReference<List<MeterEventSummary>>() {});
  }
}
