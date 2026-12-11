package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code products().features().list(...)}. */
public final class ListProductFeatures extends Params {
  private ListProductFeatures(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListProductFeatures} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListProductFeatures}
   */
  public static ListProductFeatures empty() {
    return builder().build();
  }

  /** Builder of {@link ListProductFeatures}. */
  public static final class Builder extends Params.Builder<Builder, ListProductFeatures> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account of the product. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public ListProductFeatures build() {
      return new ListProductFeatures(this);
    }
  }
}
