package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The product of a line item, as shown on hosted checkout.
 *
 * @param id Product id.
 * @param name Name.
 * @param description Description.
 * @param images Image URLs.
 * @param marketingFeatures Bullet points.
 * @param unitLabel Unit name.
 * @param url Public product page.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CatalogProductSnapshot(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty("description") @Nullable String description,
    @JsonProperty("images") List<String> images,
    @JsonProperty("marketing_features") List<String> marketingFeatures,
    @JsonProperty("unit_label") @Nullable String unitLabel,
    @JsonProperty("url") @Nullable String url) {

  /** Copies collections so the record stays immutable. */
  public CatalogProductSnapshot {
    images = Models.list(images);
    marketingFeatures = Models.list(marketingFeatures);
  }

  /**
   * Starts a {@link CatalogProductSnapshot}.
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
    builder.name = name;
    builder.description = description;
    builder.images = images;
    builder.marketingFeatures = marketingFeatures;
    builder.unitLabel = unitLabel;
    builder.url = url;
    return builder;
  }

  /** Builder of {@link CatalogProductSnapshot}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String name;
    private @Nullable String description;
    private @Nullable List<String> images;
    private @Nullable List<String> marketingFeatures;
    private @Nullable String unitLabel;
    private @Nullable String url;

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
     * Sets {@code name}: name.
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
     * Sets {@code marketingFeatures}: bullet points.
     *
     * @param marketingFeatures the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder marketingFeatures(@Nullable List<String> marketingFeatures) {
      this.marketingFeatures = marketingFeatures;
      return this;
    }

    /**
     * Sets {@code unitLabel}: unit name.
     *
     * @param unitLabel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitLabel(@Nullable String unitLabel) {
      this.unitLabel = unitLabel;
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
     * Builds the {@link CatalogProductSnapshot}.
     *
     * @return a new {@link CatalogProductSnapshot}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CatalogProductSnapshot build() {
      return new CatalogProductSnapshot(
          Models.required(id, "id"),
          Models.required(name, "name"),
          description,
          images,
          marketingFeatures,
          unitLabel,
          url);
    }
  }
}
