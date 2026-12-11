package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.Page;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.Product;
import com.hsrcpay.model.ProductStatus;
import com.hsrcpay.model.ProductUsage;
import com.hsrcpay.param.CreateProduct;
import com.hsrcpay.param.ListProducts;
import com.hsrcpay.param.UpdateProduct;
import java.util.Map;

/** The products API. Get it with {@code HsrcpayClient.products()}. */
public final class Products {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public Products(Transport transport) {
    this.transport = transport;
  }

  /**
   * The prices of a product.
   *
   * @return the API
   */
  public ProductPrices prices() {
    return new ProductPrices(transport);
  }

  /**
   * The feature values a product grants.
   *
   * @return the API
   */
  public ProductFeatures features() {
    return new ProductFeatures(transport);
  }

  /**
   * Adds a product to the catalog, optionally with its default price, in one step. {@code POST
   * /v1/products}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Product> create(CreateProduct params) {
    return Call.data(
        transport, Request.post("v1", "products").json(params), new TypeReference<Product>() {});
  }

  /**
   * Returns one product with its prices and its default price. <code>
   * GET /v1/products/&#123;id&#125;</code>
   *
   * @param productId the product id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Product> retrieve(String productId) {
    return Call.data(
        transport, Request.get("v1", "products", productId), new TypeReference<Product>() {});
  }

  /**
   * Returns one page of products, newest first, with their prices. {@code GET /v1/products}
   *
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Product>> list(ListProducts params) {
    return Call.page(
        transport,
        Request.get("v1", "products").query(params),
        new TypeReference<Page<Product>>() {});
  }

  /**
   * Same as {@link #list} with empty parameters.
   *
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Page<Product>> list() {
    return list(ListProducts.empty());
  }

  /**
   * Updates the catalog fields and the default price. Status changes go through {@code
   * updateStatus}; the type never changes. <code>PUT /v1/products/&#123;id&#125;</code>
   *
   * @param productId the product id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Product> update(String productId, UpdateProduct params) {
    Request request = Request.put("v1", "products", productId).json(params);
    return Call.data(transport, request, new TypeReference<Product>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param productId the product id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Product> update(String productId) {
    return update(productId, UpdateProduct.empty());
  }

  /**
   * Moves a product between active, inactive and archived. Archiving is terminal. <code>
   * POST /v1/products/&#123;id&#125;/status</code>
   *
   * @param productId the product id
   * @param status the status
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Product> updateStatus(String productId, ProductStatus status) {
    Request request =
        Request.post("v1", "products", productId, "status").json(Map.of("status", status));
    return Call.data(transport, request, new TypeReference<Product>() {});
  }

  /**
   * Deletes a product. Only works for a product without prices that nothing references; archive the
   * others. <code>DELETE /v1/products/&#123;id&#125;</code>
   *
   * @param productId the product id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Void> delete(String productId) {
    return Call.empty(transport, Request.delete("v1", "products", productId));
  }

  /**
   * Counts what references a product and says whether it can still be deleted. <code>
   * GET /v1/products/&#123;id&#125;/usage</code>
   *
   * @param productId the product id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<ProductUsage> usage(String productId) {
    return Call.data(
        transport,
        Request.get("v1", "products", productId, "usage"),
        new TypeReference<ProductUsage>() {});
  }
}
