package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.CustomerCreditReason;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code customers().credits().issue(...)}. */
public final class IssueCustomerCredit extends Params {
  private IssueCustomerCredit(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link IssueCustomerCredit} from its required fields.
   *
   * @param currency Currency of the credit.
   * @param amount Positive amount in minor units.
   * @param reason Why the credit is issued.
   * @return a builder
   */
  public static Builder builder(Currency currency, long amount, CustomerCreditReason reason) {
    return new Builder(currency, amount, reason);
  }

  /** Builder of {@link IssueCustomerCredit}. */
  public static final class Builder extends Params.Builder<Builder, IssueCustomerCredit> {
    private Builder(Currency currency, long amount, CustomerCreditReason reason) {
      set("currency", required(currency, "currency"));
      set("amount", required(amount, "amount"));
      set("reason", required(reason, "reason"));
    }

    /**
     * Sets {@code subscription_change_id}: subscription change the credit comes from.
     *
     * @param subscriptionChangeId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionChangeId(@Nullable String subscriptionChangeId) {
      return set("subscription_change_id", subscriptionChangeId);
    }

    /**
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public IssueCustomerCredit build() {
      return new IssueCustomerCredit(this);
    }
  }
}
