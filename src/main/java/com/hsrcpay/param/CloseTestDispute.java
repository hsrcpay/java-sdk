package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.DisputeOutcome;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code disputes().closeTest(...)}. */
public final class CloseTestDispute extends Params {
  private CloseTestDispute(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CloseTestDispute} from its required fields.
   *
   * @param outcome The issuer's decision.
   * @return a builder
   */
  public static Builder builder(DisputeOutcome outcome) {
    return new Builder(outcome);
  }

  /** Builder of {@link CloseTestDispute}. */
  public static final class Builder extends Params.Builder<Builder, CloseTestDispute> {
    private Builder(DisputeOutcome outcome) {
      set("outcome", required(outcome, "outcome"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account of the dispute. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    @Override
    public CloseTestDispute build() {
      return new CloseTestDispute(this);
    }
  }
}
