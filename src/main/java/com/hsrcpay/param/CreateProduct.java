package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.MarketingFeature;
import com.hsrcpay.model.PackageDimensions;
import com.hsrcpay.model.ProductStatus;
import com.hsrcpay.model.ProductType;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code products().create(...)}. */
public final class CreateProduct extends Params {
  private CreateProduct(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateProduct} from its required fields.
   *
   * @param name Name shown to payers.
   * @return a builder
   */
  public static Builder builder(String name) {
    return new Builder(name);
  }

  /** Builder of {@link CreateProduct}. */
  public static final class Builder extends Params.Builder<Builder, CreateProduct> {
    private Builder(String name) {
      set("name", required(name, "name"));
    }

    /**
     * Sets {@code account_id}: owning account, sent in the body. Defaults to the account of the API
     * key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code lookup_key}: unique per account. Generated when left out.
     *
     * @param lookupKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lookupKey(@Nullable String lookupKey) {
      return set("lookup_key", lookupKey);
    }

    /**
     * Sets {@code status}: {@code Active} (default) or {@code Inactive}.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable ProductStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code type}: service (default) or good. Fixed after creation.
     *
     * @param type the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder type(@Nullable ProductType type) {
      return set("type", type);
    }

    /**
     * Sets {@code description}: description.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      return set("description", description);
    }

    /**
     * Sets {@code category}: free-form category.
     *
     * @param category the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder category(@Nullable String category) {
      return set("category", category);
    }

    /**
     * Sets {@code images}: up to 8 absolute https URLs.
     *
     * @param images the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder images(@Nullable List<String> images) {
      return set("images", images);
    }

    /**
     * Sets {@code marketing_features}: up to 15 bullet points shown on checkout.
     *
     * @param marketingFeatures the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder marketingFeatures(@Nullable List<MarketingFeature> marketingFeatures) {
      return set("marketing_features", marketingFeatures);
    }

    /**
     * Sets {@code package_dimensions}: package size and weight; goods only.
     *
     * @param packageDimensions the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder packageDimensions(@Nullable PackageDimensions packageDimensions) {
      return set("package_dimensions", packageDimensions);
    }

    /**
     * Sets {@code shippable}: whether the good is shipped; goods only.
     *
     * @param shippable the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippable(@Nullable Boolean shippable) {
      return set("shippable", shippable);
    }

    /**
     * Sets {@code statement_descriptor}: 5 to 22 Latin characters shown on card statements.
     *
     * @param statementDescriptor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder statementDescriptor(@Nullable String statementDescriptor) {
      return set("statement_descriptor", statementDescriptor);
    }

    /**
     * Sets {@code tax_code}: tax code.
     *
     * @param taxCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder taxCode(@Nullable String taxCode) {
      return set("tax_code", taxCode);
    }

    /**
     * Sets {@code unit_label}: unit name, such as {@code seat} or {@code GB}; up to 12 characters.
     *
     * @param unitLabel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitLabel(@Nullable String unitLabel) {
      return set("unit_label", unitLabel);
    }

    /**
     * Sets {@code entitlement_priority}: when config entitlements of several products merge, the
     * highest value wins.
     *
     * @param entitlementPriority the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder entitlementPriority(@Nullable Long entitlementPriority) {
      return set("entitlement_priority", entitlementPriority);
    }

    /**
     * Sets {@code url}: public product page.
     *
     * @param url the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder url(@Nullable String url) {
      return set("url", url);
    }

    /**
     * Sets {@code metadata}: flat scalar values only: up to 50 keys.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code default_price_data}: creates the first price and makes it the default, together
     * with the product.
     *
     * @param defaultPriceData the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder defaultPriceData(@Nullable PriceData defaultPriceData) {
      return set("default_price_data", defaultPriceData);
    }

    @Override
    public CreateProduct build() {
      return new CreateProduct(this);
    }
  }
}
