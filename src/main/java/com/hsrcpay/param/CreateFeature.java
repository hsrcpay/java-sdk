package com.hsrcpay.param;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.Params;
import com.hsrcpay.model.FeatureAggregation;
import com.hsrcpay.model.FeatureConfigKind;
import com.hsrcpay.model.FeatureType;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code features().create(...)}. */
public final class CreateFeature extends Params {
  private CreateFeature(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateFeature} from its required fields.
   *
   * @param lookupKey Key unique per account: lowercase letters, digits, {@code _}, {@code .} or
   *     {@code -}.
   * @param name Display name.
   * @param type Kind of feature. Fixed after creation.
   * @return a builder
   */
  public static Builder builder(String lookupKey, String name, FeatureType type) {
    return new Builder(lookupKey, name, type);
  }

  /** Builder of {@link CreateFeature}. */
  public static final class Builder extends Params.Builder<Builder, CreateFeature> {
    private Builder(String lookupKey, String name, FeatureType type) {
      set("lookup_key", required(lookupKey, "lookupKey"));
      set("name", required(name, "name"));
      set("type", required(type, "type"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): owning account, sent as a query
     * parameter. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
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
     * Sets {@code aggregation}: defaults to the first aggregation allowed for the type.
     *
     * @param aggregation the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder aggregation(@Nullable FeatureAggregation aggregation) {
      return set("aggregation", aggregation);
    }

    /**
     * Sets {@code config_kind}: required for {@code config} features.
     *
     * @param configKind the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder configKind(@Nullable FeatureConfigKind configKind) {
      return set("config_kind", configKind);
    }

    /**
     * Sets {@code allowed_values}: values a {@code config} feature may take (texts, numbers or
     * booleans).
     *
     * @param allowedValues the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder allowedValues(@Nullable List<JsonNode> allowedValues) {
      return set("allowed_values", allowedValues);
    }

    /**
     * Sets {@code unit_label}: required for {@code capacity} and {@code credit} features.
     *
     * @param unitLabel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitLabel(@Nullable String unitLabel) {
      return set("unit_label", unitLabel);
    }

    /**
     * Sets {@code meter_id}: required for {@code metered} and {@code credit} features: an active
     * meter of the account. Fixed after creation.
     *
     * @param meterId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder meterId(@Nullable String meterId) {
      return set("meter_id", meterId);
    }

    /**
     * Sets {@code metadata}: free-form metadata.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public CreateFeature build() {
      return new CreateFeature(this);
    }
  }
}
