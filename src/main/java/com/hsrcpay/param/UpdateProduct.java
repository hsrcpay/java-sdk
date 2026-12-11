package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.MarketingFeature;
import com.hsrcpay.model.PackageDimensions;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code products().update(...)}. A field set to {@code null} is cleared. */
public final class UpdateProduct extends Params {
  private UpdateProduct(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateProduct} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateProduct}
   */
  public static UpdateProduct empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateProduct}. */
  public static final class Builder extends Params.Builder<Builder, UpdateProduct> {
    private Builder() {}

    /**
     * Sets {@code lookup_key}: unique per account.
     *
     * @param lookupKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lookupKey(@Nullable String lookupKey) {
      return set("lookup_key", lookupKey);
    }

    /**
     * Sets {@code name}: name shown to payers.
     *
     * @param name the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      return set("name", name);
    }

    /**
     * Sets {@code default_price_id}: an active price of this product; {@code null} unsets the
     * default.
     *
     * @param defaultPriceId the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder defaultPriceId(@Nullable String defaultPriceId) {
      return setNullable("default_price_id", defaultPriceId);
    }

    /**
     * Sets {@code description}: description.
     *
     * @param description the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      return setNullable("description", description);
    }

    /**
     * Sets {@code category}: free-form category.
     *
     * @param category the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder category(@Nullable String category) {
      return setNullable("category", category);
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
     * @param packageDimensions the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder packageDimensions(@Nullable PackageDimensions packageDimensions) {
      return setNullable("package_dimensions", packageDimensions);
    }

    /**
     * Sets {@code shippable}: whether the good is shipped; goods only.
     *
     * @param shippable the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder shippable(@Nullable Boolean shippable) {
      return setNullable("shippable", shippable);
    }

    /**
     * Sets {@code statement_descriptor}: 5 to 22 Latin characters shown on card statements.
     *
     * @param statementDescriptor the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder statementDescriptor(@Nullable String statementDescriptor) {
      return setNullable("statement_descriptor", statementDescriptor);
    }

    /**
     * Sets {@code tax_code}: tax code.
     *
     * @param taxCode the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder taxCode(@Nullable String taxCode) {
      return setNullable("tax_code", taxCode);
    }

    /**
     * Sets {@code unit_label}: unit name, such as {@code seat} or {@code GB}; up to 12 characters.
     *
     * @param unitLabel the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder unitLabel(@Nullable String unitLabel) {
      return setNullable("unit_label", unitLabel);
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
     * @param url the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder url(@Nullable String url) {
      return setNullable("url", url);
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

    @Override
    public UpdateProduct build() {
      return new UpdateProduct(this);
    }
  }
}
