package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code webhooks().list(...)}. */
public final class ListWebhooks extends Params {
  private ListWebhooks(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListWebhooks} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListWebhooks}
   */
  public static ListWebhooks empty() {
    return builder().build();
  }

  /** Builder of {@link ListWebhooks}. */
  public static final class Builder extends Params.Builder<Builder, ListWebhooks> {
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

    @Override
    public ListWebhooks build() {
      return new ListWebhooks(this);
    }
  }
}
