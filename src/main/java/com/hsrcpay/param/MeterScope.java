package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** The account a meter call acts on, for the {@code *_with} methods of {@code meters()}. */
public final class MeterScope extends Params {
  private MeterScope(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link MeterScope} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link MeterScope}
   */
  public static MeterScope empty() {
    return builder().build();
  }

  /** Builder of {@link MeterScope}. */
  public static final class Builder extends Params.Builder<Builder, MeterScope> {
    private Builder() {}

    /**
     * Sets {@code account_id}: account of the meter. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public MeterScope build() {
      return new MeterScope(this);
    }
  }
}
