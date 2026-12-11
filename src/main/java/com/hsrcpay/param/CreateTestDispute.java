package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.DisputeReason;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code disputes().createTest(...)}. */
public final class CreateTestDispute extends Params {
  private CreateTestDispute(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateTestDispute} from its required fields.
   *
   * @param paymentId Captured payment to dispute.
   * @return a builder
   */
  public static Builder builder(String paymentId) {
    return new Builder(paymentId);
  }

  /** Builder of {@link CreateTestDispute}. */
  public static final class Builder extends Params.Builder<Builder, CreateTestDispute> {
    private Builder(String paymentId) {
      set("payment_id", required(paymentId, "paymentId"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account of the payment. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code reason}: why the charge is disputed.
     *
     * @param reason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reason(@Nullable DisputeReason reason) {
      return set("reason", reason);
    }

    /**
     * Sets {@code amount}: disputed amount in minor units. Defaults to the captured amount still
     * held on the payment.
     *
     * @param amount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amount(@Nullable Long amount) {
      return set("amount", amount);
    }

    /**
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, String> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public CreateTestDispute build() {
      return new CreateTestDispute(this);
    }
  }
}
