package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Feature;
import com.hsrcpay.param.CreateFeature;
import com.hsrcpay.param.FeatureScope;
import com.hsrcpay.param.ListFeatures;
import com.hsrcpay.param.UpdateFeature;

/** The features API. Get it with {@code HsrcpayClient.features()}. */
public final class Features {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Features(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a feature. {@code type} and {@code meter_id} are fixed afterwards. {@code POST
   * /v1/features}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Feature> create(CreateFeature params) {
    Request request =
        Request.post("v1", "features")
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Feature>() {});
  }

  /**
   * Returns one page of features. Archived features are listed only when filtering on {@code
   * FeatureStatus.Archived}. {@code GET /v1/features}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Feature>> list(ListFeatures params) {
    return Call.page(
        transport,
        Request.get("v1", "features").query(params),
        new TypeReference<Page<Feature>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Feature>> list() {
    return list(ListFeatures.empty());
  }

  /**
   * Returns one feature. <code>GET /v1/features/&#123;id&#125;</code>
   *
   * @param featureId the feature id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Feature> retrieve(String featureId) {
    return retrieveWith(featureId, FeatureScope.empty());
  }

  /**
   * Returns one feature of the given account. <code>GET /v1/features/&#123;id&#125;</code>
   *
   * @param featureId the feature id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Feature> retrieveWith(String featureId, FeatureScope params) {
    Request request = Request.get("v1", "features", featureId).query(params);
    return Call.data(transport, request, new TypeReference<Feature>() {});
  }

  /**
   * Updates the name, description, aggregation or metadata of a feature. <code>
   * PATCH /v1/features/&#123;id&#125;</code>
   *
   * <p>{@code type} and {@code meter_id} are fixed: sending the stored value does nothing, a
   * different value is refused with status 400 and the bare body <code>
   * &#123; "code": "immutable_field", "field": "..." &#125;</code> (the error then has {@code
   * error_code} {@code immutable_field} and the field name in {@code details.field}).
   *
   * @param featureId the feature id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Feature> update(String featureId, UpdateFeature params) {
    Request request =
        Request.patch("v1", "features", featureId)
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<Feature>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param featureId the feature id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Feature> update(String featureId) {
    return update(featureId, UpdateFeature.empty());
  }

  /**
   * Archives a feature: it then produces no entitlements. Archiving an archived feature succeeds.
   * <code>POST /v1/features/&#123;id&#125;/archive</code>
   *
   * @param featureId the feature id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Feature> archive(String featureId) {
    return archiveWith(featureId, FeatureScope.empty());
  }

  /**
   * Archives a feature of the given account. <code>POST /v1/features/&#123;id&#125;/archive</code>
   *
   * @param featureId the feature id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Feature> archiveWith(String featureId, FeatureScope params) {
    Request request = Request.post("v1", "features", featureId, "archive").query(params);
    return Call.data(transport, request, new TypeReference<Feature>() {});
  }
}
