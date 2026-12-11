package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** The account of a call that addresses one feature by id. */
public final class FeatureScope extends Params {
  private FeatureScope(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link FeatureScope} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link FeatureScope}
   */
  public static FeatureScope empty() {
    return builder().build();
  }

  /** Builder of {@link FeatureScope}. */
  public static final class Builder extends Params.Builder<Builder, FeatureScope> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account of the feature. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public FeatureScope build() {
      return new FeatureScope(this);
    }
  }
}
