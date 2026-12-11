package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code customers().entitlements().creditLedger().adjust(...)}. */
public final class AdjustCreditLedger extends Params {
  private AdjustCreditLedger(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link AdjustCreditLedger} from its required fields.
   *
   * @param feature Lookup key of the credit feature.
   * @param amount Signed decimal string with at most 9 fractional digits, never zero. Negative
   *     draws on spendable lots.
   * @param reason Why the balance is corrected, 3 to 500 characters.
   * @param idempotencyKey Letters, digits, {@code _} or {@code -}, up to 64. A repeat with the same
   *     amount returns the first result.
   * @return a builder
   */
  public static Builder builder(
      String feature, String amount, String reason, String idempotencyKey) {
    return new Builder(feature, amount, reason, idempotencyKey);
  }

  /** Builder of {@link AdjustCreditLedger}. */
  public static final class Builder extends Params.Builder<Builder, AdjustCreditLedger> {
    private Builder(String feature, String amount, String reason, String idempotencyKey) {
      set("feature", required(feature, "feature"));
      set("amount", required(amount, "amount"));
      set("reason", required(reason, "reason"));
      set("idempotency_key", required(idempotencyKey, "idempotencyKey"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account of the customer. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    @Override
    public AdjustCreditLedger build() {
      return new AdjustCreditLedger(this);
    }
  }
}
