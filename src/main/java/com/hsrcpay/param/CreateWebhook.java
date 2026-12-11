package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code webhooks().create(...)}. */
public final class CreateWebhook extends Params {
  private CreateWebhook(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateWebhook} from its required fields.
   *
   * @param endpoint HTTPS URL that receives the signed deliveries.
   * @param enabledEvents Event types to deliver, for example {@code payment.succeeded}. An empty
   *     list delivers nothing.
   * @return a builder
   */
  public static Builder builder(String endpoint, List<String> enabledEvents) {
    return new Builder(endpoint, enabledEvents);
  }

  /** Builder of {@link CreateWebhook}. */
  public static final class Builder extends Params.Builder<Builder, CreateWebhook> {
    private Builder(String endpoint, List<String> enabledEvents) {
      set("endpoint", required(endpoint, "endpoint"));
      set("enabled_events", required(enabledEvents, "enabledEvents"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): owning account. Defaults to the account
     * of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    @Override
    public CreateWebhook build() {
      return new CreateWebhook(this);
    }
  }
}
