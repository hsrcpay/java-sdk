package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Price;
import com.hsrcpay.model.PriceStatus;
import com.hsrcpay.param.CreatePrice;
import com.hsrcpay.param.ListProductPrices;
import com.hsrcpay.param.UpdatePrice;
import java.util.Map;

/**
 * The prices of one product. Get it with {@code client.products().prices()}.
 *
 * <p>The product id identifies the account, so these methods take no {@code account_id}. Deleting a
 * price is reserved to the platform: archive it with {@code updateStatus(.., PriceStatus.Archived)}
 * instead.
 */
public final class ProductPrices {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public ProductPrices(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns one page of the prices of a product, newest first. <code>
   * GET /v1/products/&#123;id&#125;/prices</code>
   *
   * @param productId the product id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Price>> list(String productId, ListProductPrices params) {
    Request request = Request.get("v1", "products", productId, "prices").query(params);
    return Call.page(transport, request, new TypeReference<Page<Price>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @param productId the product id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Price>> list(String productId) {
    return list(productId, ListProductPrices.empty());
  }

  /**
   * Adds a price to a product. Amount, currency, type and tiers can never change afterwards. <code>
   * POST /v1/products/&#123;id&#125;/prices</code>
   *
   * @param productId the product id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Price> create(String productId, CreatePrice params) {
    Request request = Request.post("v1", "products", productId, "prices").json(params);
    return Call.data(transport, request, new TypeReference<Price>() {});
  }

  /**
   * Returns one price of a product; 404 when the price belongs to another product. <code>
   * GET /v1/products/&#123;id&#125;/prices/&#123;price_id&#125;</code>
   *
   * @param productId the product id
   * @param priceId the price id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Price> retrieve(String productId, String priceId) {
    Request request = Request.get("v1", "products", productId, "prices", priceId);
    return Call.data(transport, request, new TypeReference<Price>() {});
  }

  /**
   * Updates the bookkeeping fields of a price. <code>
   * PUT /v1/products/&#123;id&#125;/prices/&#123;price_id&#125;</code>
   *
   * <p>Changing a fixed field (such as a different {@code meter_id}) is refused with status 400 and
   * the bare body <code>&#123; "code": "immutable_field", "field": "..." &#125;</code>: the error
   * then has {@code error_code} {@code immutable_field} and the field name in {@code
   * details.field}.
   *
   * @param productId the product id
   * @param priceId the price id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Price> update(String productId, String priceId, UpdatePrice params) {
    Request request = Request.put("v1", "products", productId, "prices", priceId).json(params);
    return Call.data(transport, request, new TypeReference<Price>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param productId the product id
   * @param priceId the price id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Price> update(String productId, String priceId) {
    return update(productId, priceId, UpdatePrice.empty());
  }

  /**
   * Moves a price between active and inactive, or archives it (terminal). The default price of a
   * product must stay active. <code>
   * POST /v1/products/&#123;id&#125;/prices/&#123;price_id&#125;/status</code>
   *
   * @param productId the product id
   * @param priceId the price id
   * @param status the status
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Price> updateStatus(String productId, String priceId, PriceStatus status) {
    Request request =
        Request.post("v1", "products", productId, "prices", priceId, "status")
            .json(Map.of("status", status));
    return Call.data(transport, request, new TypeReference<Price>() {});
  }
}
