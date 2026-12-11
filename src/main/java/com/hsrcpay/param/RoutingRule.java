package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.RuleConditions;
import com.hsrcpay.model.RuleTarget;
import org.jspecify.annotations.Nullable;

/** A rule to save: {@code when} the payment matches, use {@code then}. */
public final class RoutingRule extends Params {
  private RoutingRule(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RoutingRule} from its required fields.
   *
   * @param then The configs and how to order them.
   * @return a builder
   */
  public static Builder builder(RuleTarget then) {
    return new Builder(then);
  }

  /** Builder of {@link RoutingRule}. */
  public static final class Builder extends Params.Builder<Builder, RoutingRule> {
    private Builder(RuleTarget then) {
      set("then", required(then, "then"));
    }

    /**
     * Sets {@code when}: conditions; unset matches every payment.
     *
     * @param when the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder when(@Nullable RuleConditions when) {
      return set("when", when);
    }

    @Override
    public RoutingRule build() {
      return new RoutingRule(this);
    }
  }
}
