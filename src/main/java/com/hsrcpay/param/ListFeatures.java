package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.FeatureStatus;
import com.hsrcpay.model.FeatureType;
import org.jspecify.annotations.Nullable;

/** Filters of {@code features().list(...)}. */
public final class ListFeatures extends Params {
  private ListFeatures(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListFeatures} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListFeatures}
   */
  public static ListFeatures empty() {
    return builder().build();
  }

  /** Builder of {@link ListFeatures}. */
  public static final class Builder extends Params.Builder<Builder, ListFeatures> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account to read. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code lookup_key}: only the feature with this lookup key.
     *
     * @param lookupKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lookupKey(@Nullable String lookupKey) {
      return set("lookup_key", lookupKey);
    }

    /**
     * Sets {@code type}: only features of this type.
     *
     * @param type the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder type(@Nullable FeatureType type) {
      return set("type", type);
    }

    /**
     * Sets {@code status}: only features with this status. Archived features are listed only with
     * {@code Archived}.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable FeatureStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code page}: page number, starting at 1.
     *
     * @param page the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder page(@Nullable Integer page) {
      return set("page", page);
    }

    /**
     * Sets {@code limit}: page size.
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    @Override
    public ListFeatures build() {
      return new ListFeatures(this);
    }
  }
}
