package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code routingPolicy().simulate(...)}. */
public final class SimulateRouting extends Params {
  private SimulateRouting(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SimulateRouting} from its required fields.
   *
   * @param sample The sample payment.
   * @return a builder
   */
  public static Builder builder(SimulationSample sample) {
    return new Builder(sample);
  }

  /** Builder of {@link SimulateRouting}. */
  public static final class Builder extends Params.Builder<Builder, SimulateRouting> {
    private Builder(SimulationSample sample) {
      set("sample", required(sample, "sample"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account to simulate for. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code rules}: candidate rules, as for a save. Unset runs the active policy.
     *
     * @param rules the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder rules(@Nullable List<RoutingRule> rules) {
      return set("rules", rules);
    }

    @Override
    public SimulateRouting build() {
      return new SimulateRouting(this);
    }
  }
}
