package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.ProductFeature;
import com.hsrcpay.param.ListProductFeatures;
import com.hsrcpay.param.RemoveProductFeature;
import com.hsrcpay.param.SetProductFeature;
import java.util.List;

/**
 * The features of one product. Get it with {@code client.products().features()}.
 *
 * <p>The product id identifies the account, so {@code account_id} is only needed to name another
 * account.
 */
public final class ProductFeatures {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public ProductFeatures(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns the product-level values and the per-price overrides of a product, in one list (not
   * paginated). <code>GET /v1/products/&#123;id&#125;/features</code>
   *
   * @param productId the product id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<ProductFeature>> list(String productId, ListProductFeatures params) {
    Request request = Request.get("v1", "products", productId, "features").query(params);
    return Call.data(transport, request, new TypeReference<List<ProductFeature>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @param productId the product id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<ProductFeature>> list(String productId) {
    return list(productId, ListProductFeatures.empty());
  }

  /**
   * Attaches a feature to a product or changes its value; with {@code price_id}, sets an override
   * for that price only. <code>PUT /v1/products/&#123;id&#125;/features/&#123;feature_id&#125;
   * </code>
   *
   * @param productId the product id
   * @param featureId the feature id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<ProductFeature> set(String productId, String featureId, SetProductFeature params) {
    Request request =
        Request.put("v1", "products", productId, "features", featureId)
            .queryParam("account_id", params.query("account_id"))
            .json(params);
    return Call.data(transport, request, new TypeReference<ProductFeature>() {});
  }

  /**
   * Detaches a feature from a product, or only its override for one price when {@code price_id} is
   * given. <code>DELETE /v1/products/&#123;id&#125;/features/&#123;feature_id&#125;</code>
   *
   * @param productId the product id
   * @param featureId the feature id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> remove(String productId, String featureId, RemoveProductFeature params) {
    Request request =
        Request.delete("v1", "products", productId, "features", featureId).query(params);
    return Call.empty(transport, request);
  }

  /**
   * Same as {@link #remove} with empty parameters.
   *
   * @param productId the product id
   * @param featureId the feature id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> remove(String productId, String featureId) {
    return remove(productId, featureId, RemoveProductFeature.empty());
  }
}
