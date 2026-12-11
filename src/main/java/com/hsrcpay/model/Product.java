package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * An item of the catalog.
 *
 * @param id Product id.
 * @param accountId Owning account.
 * @param lookupKey Key unique per account, for looking the product up.
 * @param name Name shown to payers.
 * @param description Description.
 * @param status Lifecycle of the product.
 * @param active Whether {@code status} is {@code active}.
 * @param type Service or good.
 * @param category Free-form category.
 * @param images Image URLs.
 * @param marketingFeatures Bullet points shown on checkout.
 * @param packageDimensions Package size and weight; goods only.
 * @param shippable Whether the good is shipped; goods only.
 * @param statementDescriptor Text shown on card statements.
 * @param taxCode Tax code.
 * @param unitLabel Unit name, such as {@code seat} or {@code GB}.
 * @param entitlementPriority When config entitlements of several products merge, the highest value
 *     wins.
 * @param url Public product page.
 * @param defaultPriceId Id of the default price.
 * @param defaultPrice The default price, expanded.
 * @param metadata Catalog metadata.
 * @param prices Prices of the product.
 * @param archivedAt When the product was archived, ISO 8601.
 * @param createdAt When the product was created, ISO 8601.
 * @param updatedAt When the product last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Product(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "lookup_key", required = true) String lookupKey,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty("description") @Nullable String description,
    @JsonProperty(value = "status", required = true) ProductStatus status,
    @JsonProperty(value = "active", required = true) boolean active,
    @JsonProperty(value = "type", required = true) ProductType type,
    @JsonProperty("category") @Nullable String category,
    @JsonProperty("images") List<String> images,
    @JsonProperty("marketing_features") List<MarketingFeature> marketingFeatures,
    @JsonProperty("package_dimensions") @Nullable PackageDimensions packageDimensions,
    @JsonProperty("shippable") @Nullable Boolean shippable,
    @JsonProperty("statement_descriptor") @Nullable String statementDescriptor,
    @JsonProperty("tax_code") @Nullable String taxCode,
    @JsonProperty("unit_label") @Nullable String unitLabel,
    @JsonProperty("entitlement_priority") long entitlementPriority,
    @JsonProperty("url") @Nullable String url,
    @JsonProperty("default_price_id") @Nullable String defaultPriceId,
    @JsonProperty("default_price") @Nullable Price defaultPrice,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty("prices") List<Price> prices,
    @JsonProperty("archived_at") @Nullable String archivedAt,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public Product {
    images = Models.list(images);
    marketingFeatures = Models.list(marketingFeatures);
    metadata = Models.map(metadata);
    prices = Models.list(prices);
  }

  /**
   * Starts a {@link Product}.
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
    builder.lookupKey = lookupKey;
    builder.name = name;
    builder.description = description;
    builder.status = status;
    builder.active = active;
    builder.type = type;
    builder.category = category;
    builder.images = images;
    builder.marketingFeatures = marketingFeatures;
    builder.packageDimensions = packageDimensions;
    builder.shippable = shippable;
    builder.statementDescriptor = statementDescriptor;
    builder.taxCode = taxCode;
    builder.unitLabel = unitLabel;
    builder.entitlementPriority = entitlementPriority;
    builder.url = url;
    builder.defaultPriceId = defaultPriceId;
    builder.defaultPrice = defaultPrice;
    builder.metadata = metadata;
    builder.prices = prices;
    builder.archivedAt = archivedAt;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Product}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String lookupKey;
    private @Nullable String name;
    private @Nullable String description;
    private @Nullable ProductStatus status;
    private @Nullable Boolean active;
    private @Nullable ProductType type;
    private @Nullable String category;
    private @Nullable List<String> images;
    private @Nullable List<MarketingFeature> marketingFeatures;
    private @Nullable PackageDimensions packageDimensions;
    private @Nullable Boolean shippable;
    private @Nullable String statementDescriptor;
    private @Nullable String taxCode;
    private @Nullable String unitLabel;
    private @Nullable Long entitlementPriority;
    private @Nullable String url;
    private @Nullable String defaultPriceId;
    private @Nullable Price defaultPrice;
    private @Nullable Map<String, Object> metadata;
    private @Nullable List<Price> prices;
    private @Nullable String archivedAt;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: product id.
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
     * Sets {@code lookupKey}: key unique per account, for looking the product up.
     *
     * @param lookupKey the value
     * @return this builder
     */
    public Builder lookupKey(@Nullable String lookupKey) {
      this.lookupKey = lookupKey;
      return this;
    }

    /**
     * Sets {@code name}: name shown to payers.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets {@code description}: description.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets {@code status}: lifecycle of the product.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable ProductStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code active}: whether {@code status} is {@code active}.
     *
     * @param active the value
     * @return this builder
     */
    public Builder active(boolean active) {
      this.active = active;
      return this;
    }

    /**
     * Sets {@code type}: service or good.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable ProductType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code category}: free-form category.
     *
     * @param category the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder category(@Nullable String category) {
      this.category = category;
      return this;
    }

    /**
     * Sets {@code images}: image URLs.
     *
     * @param images the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder images(@Nullable List<String> images) {
      this.images = images;
      return this;
    }

    /**
     * Sets {@code marketingFeatures}: bullet points shown on checkout.
     *
     * @param marketingFeatures the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder marketingFeatures(@Nullable List<MarketingFeature> marketingFeatures) {
      this.marketingFeatures = marketingFeatures;
      return this;
    }

    /**
     * Sets {@code packageDimensions}: package size and weight; goods only.
     *
     * @param packageDimensions the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder packageDimensions(@Nullable PackageDimensions packageDimensions) {
      this.packageDimensions = packageDimensions;
      return this;
    }

    /**
     * Sets {@code shippable}: whether the good is shipped; goods only.
     *
     * @param shippable the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippable(@Nullable Boolean shippable) {
      this.shippable = shippable;
      return this;
    }

    /**
     * Sets {@code statementDescriptor}: text shown on card statements.
     *
     * @param statementDescriptor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder statementDescriptor(@Nullable String statementDescriptor) {
      this.statementDescriptor = statementDescriptor;
      return this;
    }

    /**
     * Sets {@code taxCode}: tax code.
     *
     * @param taxCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder taxCode(@Nullable String taxCode) {
      this.taxCode = taxCode;
      return this;
    }

    /**
     * Sets {@code unitLabel}: unit name, such as {@code seat} or {@code GB}.
     *
     * @param unitLabel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitLabel(@Nullable String unitLabel) {
      this.unitLabel = unitLabel;
      return this;
    }

    /**
     * Sets {@code entitlementPriority}: when config entitlements of several products merge, the
     * highest value wins.
     *
     * @param entitlementPriority the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder entitlementPriority(@Nullable Long entitlementPriority) {
      this.entitlementPriority = entitlementPriority;
      return this;
    }

    /**
     * Sets {@code url}: public product page.
     *
     * @param url the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder url(@Nullable String url) {
      this.url = url;
      return this;
    }

    /**
     * Sets {@code defaultPriceId}: id of the default price.
     *
     * @param defaultPriceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder defaultPriceId(@Nullable String defaultPriceId) {
      this.defaultPriceId = defaultPriceId;
      return this;
    }

    /**
     * Sets {@code defaultPrice}: the default price, expanded.
     *
     * @param defaultPrice the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder defaultPrice(@Nullable Price defaultPrice) {
      this.defaultPrice = defaultPrice;
      return this;
    }

    /**
     * Sets {@code metadata}: catalog metadata.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code prices}: prices of the product.
     *
     * @param prices the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder prices(@Nullable List<Price> prices) {
      this.prices = prices;
      return this;
    }

    /**
     * Sets {@code archivedAt}: when the product was archived, ISO 8601.
     *
     * @param archivedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder archivedAt(@Nullable String archivedAt) {
      this.archivedAt = archivedAt;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the product was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the product last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Product}.
     *
     * @return a new {@link Product}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Product build() {
      return new Product(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(lookupKey, "lookupKey"),
          Models.required(name, "name"),
          description,
          Models.required(status, "status"),
          Models.required(active, "active"),
          Models.required(type, "type"),
          category,
          images,
          marketingFeatures,
          packageDimensions,
          shippable,
          statementDescriptor,
          taxCode,
          unitLabel,
          entitlementPriority == null ? 0L : entitlementPriority,
          url,
          defaultPriceId,
          defaultPrice,
          metadata,
          prices,
          archivedAt,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
