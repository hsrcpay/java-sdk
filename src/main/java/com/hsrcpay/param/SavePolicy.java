package com.hsrcpay.param;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.Params;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code routingPolicy().save(...)}. */
public final class SavePolicy extends Params {
  private SavePolicy(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SavePolicy} from its required fields.
   *
   * @param rules The full rule list in priority order.
   * @return a builder
   */
  public static Builder builder(List<RoutingRule> rules) {
    return new Builder(rules);
  }

  /** Builder of {@link SavePolicy}. */
  public static final class Builder extends Params.Builder<Builder, SavePolicy> {
    private Builder(List<RoutingRule> rules) {
      set("rules", required(rules, "rules"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account to change. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code layout}: flow editor positions, stored as sent (at most 256 KB).
     *
     * @param layout the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder layout(@Nullable JsonNode layout) {
      return set("layout", layout);
    }

    @Override
    public SavePolicy build() {
      return new SavePolicy(this);
    }
  }
}
