package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code webhooks().deliveries().list(...)}. */
public final class ListWebhookDeliveries extends Params {
  private ListWebhookDeliveries(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListWebhookDeliveries} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListWebhookDeliveries}
   */
  public static ListWebhookDeliveries empty() {
    return builder().build();
  }

  /** Builder of {@link ListWebhookDeliveries}. */
  public static final class Builder extends Params.Builder<Builder, ListWebhookDeliveries> {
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
     * Sets {@code limit}: page size. The API default is 20.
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

    /**
     * Sets {@code webhook_id}: only deliveries of this webhook.
     *
     * @param webhookId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder webhookId(@Nullable String webhookId) {
      return set("webhook_id", webhookId);
    }

    @Override
    public ListWebhookDeliveries build() {
      return new ListWebhookDeliveries(this);
    }
  }
}
