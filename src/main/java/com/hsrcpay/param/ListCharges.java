package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code charges().list(...)}. */
public final class ListCharges extends Params {
  private ListCharges(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListCharges} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListCharges}
   */
  public static ListCharges empty() {
    return builder().build();
  }

  /** Builder of {@link ListCharges}. */
  public static final class Builder extends Params.Builder<Builder, ListCharges> {
    private Builder() {}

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

    /**
     * Sets {@code account_id}: account to read. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    @Override
    public ListCharges build() {
      return new ListCharges(this);
    }
  }
}
