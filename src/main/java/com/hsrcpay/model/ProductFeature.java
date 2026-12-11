package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A feature attached to a product, or to one price of it.
 *
 * @param id Row id.
 * @param accountId Owning account.
 * @param productId The product.
 * @param priceId {@code null}: the value applies to every price of the product. A price row wins
 *     for that price.
 * @param featureId The feature.
 * @param value The value granted.
 * @param createdAt When the row was created, ISO 8601.
 * @param updatedAt When the row last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductFeature(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "product_id", required = true) String productId,
    @JsonProperty("price_id") @Nullable String priceId,
    @JsonProperty(value = "feature_id", required = true) String featureId,
    @JsonProperty(value = "value", required = true) EntitlementValue value,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link ProductFeature}.
   *
   * @return a builder with every field unset
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * A builder that starts from this value.
   *
   * @return a builder with the fields of this value
   */
  public Builder toBuilder() {
    Builder builder = new Builder();
    builder.id = id;
    builder.accountId = accountId;
    builder.productId = productId;
    builder.priceId = priceId;
    builder.featureId = featureId;
    builder.value = value;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link ProductFeature}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String productId;
    private @Nullable String priceId;
    private @Nullable String featureId;
    private @Nullable EntitlementValue value;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: row id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: owning account.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code productId}: the product.
     *
     * @param productId the value
     * @return this builder
     */
    public Builder productId(@Nullable String productId) {
      this.productId = productId;
      return this;
    }

    /**
     * Sets {@code priceId}: {@code null}: the value applies to every price of the product. A price
     * row wins for that price.
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      this.priceId = priceId;
      return this;
    }

    /**
     * Sets {@code featureId}: the feature.
     *
     * @param featureId the value
     * @return this builder
     */
    public Builder featureId(@Nullable String featureId) {
      this.featureId = featureId;
      return this;
    }

    /**
     * Sets {@code value}: the value granted.
     *
     * @param value the value
     * @return this builder
     */
    public Builder value(@Nullable EntitlementValue value) {
      this.value = value;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the row was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the row last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link ProductFeature}.
     *
     * @return a new {@link ProductFeature}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ProductFeature build() {
      return new ProductFeature(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(productId, "productId"),
          priceId,
          Models.required(featureId, "featureId"),
          Models.required(value, "value"),
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
