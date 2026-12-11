package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.FeatureAggregation;
import com.hsrcpay.model.FeatureType;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code features().update(...)}. */
public final class UpdateFeature extends Params {
  private UpdateFeature(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateFeature} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateFeature}
   */
  public static UpdateFeature empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateFeature}. */
  public static final class Builder extends Params.Builder<Builder, UpdateFeature> {
    private Builder() {}

    /**
     * Sets {@code account_id} (sent in the query string): account of the feature, sent as a query
     * parameter. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code name}: display name.
     *
     * @param name the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      return set("name", name);
    }

    /**
     * Sets {@code description}: description; {@code null} clears it.
     *
     * @param description the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      return setNullable("description", description);
    }

    /**
     * Sets {@code aggregation}: how several sources merge.
     *
     * @param aggregation the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder aggregation(@Nullable FeatureAggregation aggregation) {
      return set("aggregation", aggregation);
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

    /**
     * Sets {@code type}: fixed: only the stored value is accepted.
     *
     * @param type the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder type(@Nullable FeatureType type) {
      return set("type", type);
    }

    /**
     * Sets {@code meter_id}: fixed: only the stored value is accepted.
     *
     * @param meterId the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder meterId(@Nullable String meterId) {
      return setNullable("meter_id", meterId);
    }

    @Override
    public UpdateFeature build() {
      return new UpdateFeature(this);
    }
  }
}
