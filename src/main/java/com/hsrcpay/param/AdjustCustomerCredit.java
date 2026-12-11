package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.CustomerCreditReason;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code customers().credits().adjust(...)}. */
public final class AdjustCustomerCredit extends Params {
  private AdjustCustomerCredit(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link AdjustCustomerCredit} from its required fields.
   *
   * @param currency Currency of the balance.
   * @param amount Non-zero amount in minor units: positive adds credit, negative removes it.
   * @return a builder
   */
  public static Builder builder(Currency currency, long amount) {
    return new Builder(currency, amount);
  }

  /** Builder of {@link AdjustCustomerCredit}. */
  public static final class Builder extends Params.Builder<Builder, AdjustCustomerCredit> {
    private Builder(Currency currency, long amount) {
      set("currency", required(currency, "currency"));
      set("amount", required(amount, "amount"));
    }

    /**
     * Sets {@code reason}: why the balance is corrected. Defaults to {@code MANUAL}.
     *
     * @param reason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reason(@Nullable CustomerCreditReason reason) {
      return set("reason", reason);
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
    public AdjustCustomerCredit build() {
      return new AdjustCustomerCredit(this);
    }
  }
}
