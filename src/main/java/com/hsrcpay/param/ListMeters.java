package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.MeterStatus;
import org.jspecify.annotations.Nullable;

/** Filters of {@code meters().list(...)}. */
public final class ListMeters extends Params {
  private ListMeters(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListMeters} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListMeters}
   */
  public static ListMeters empty() {
    return builder().build();
  }

  /** Builder of {@link ListMeters}. */
  public static final class Builder extends Params.Builder<Builder, ListMeters> {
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
     * Sets {@code status}: only meters with this status.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable MeterStatus status) {
      return set("status", status);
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
    public ListMeters build() {
      return new ListMeters(this);
    }
  }
}
