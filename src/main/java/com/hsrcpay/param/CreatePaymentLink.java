package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.AfterCompletionType;
import com.hsrcpay.model.AmountMode;
import com.hsrcpay.model.CollectAddress;
import com.hsrcpay.model.Currency;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code paymentLinks().create(...)}. Amounts are minor units, such as {@code
 * 29900i64} for 299.00.
 */
public final class CreatePaymentLink extends Params {
  private CreatePaymentLink(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreatePaymentLink} from its required fields.
   *
   * @param name Name, 1 to 255 characters.
   * @param currency Currency of the amounts.
   * @param amountMode Where the amount comes from.
   * @return a builder
   */
  public static Builder builder(String name, Currency currency, AmountMode amountMode) {
    return new Builder(name, currency, amountMode);
  }

  /** Builder of {@link CreatePaymentLink}. */
  public static final class Builder extends Params.Builder<Builder, CreatePaymentLink> {
    private Builder(String name, Currency currency, AmountMode amountMode) {
      set("name", required(name, "name"));
      set("currency", required(currency, "currency"));
      set("amount_mode", required(amountMode, "amountMode"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): owning account, sent as a query
     * parameter. Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code fixed_amount}: amount of a {@code FIXED} link. Required for {@code FIXED},
     * refused otherwise.
     *
     * @param fixedAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder fixedAmount(@Nullable Long fixedAmount) {
      return set("fixed_amount", fixedAmount == null ? null : fixedAmount.toString());
    }

    /**
     * Sets {@code customer_input_min}: lowest amount the payer may enter ({@code CUSTOMER_INPUT}).
     *
     * @param customerInputMin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerInputMin(@Nullable Long customerInputMin) {
      return set(
          "customer_input_min", customerInputMin == null ? null : customerInputMin.toString());
    }

    /**
     * Sets {@code customer_input_max}: highest amount the payer may enter ({@code CUSTOMER_INPUT}).
     *
     * @param customerInputMax the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerInputMax(@Nullable Long customerInputMax) {
      return set(
          "customer_input_max", customerInputMax == null ? null : customerInputMax.toString());
    }

    /**
     * Sets {@code customer_input_preset}: amount suggested to the payer ({@code CUSTOMER_INPUT}).
     *
     * @param customerInputPreset the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerInputPreset(@Nullable Long customerInputPreset) {
      return set(
          "customer_input_preset",
          customerInputPreset == null ? null : customerInputPreset.toString());
    }

    /**
     * Sets {@code collect_address}: which addresses are asked for. Defaults to {@code NONE}.
     *
     * @param collectAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder collectAddress(@Nullable CollectAddress collectAddress) {
      return set("collect_address", collectAddress);
    }

    /**
     * Sets {@code collect_phone}: whether the payer's phone is asked for. Defaults to false.
     *
     * @param collectPhone the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder collectPhone(@Nullable Boolean collectPhone) {
      return set("collect_phone", collectPhone);
    }

    /**
     * Sets {@code after_completion_type}: what the payer sees after paying. Defaults to {@code
     * HOSTED_PAGE}.
     *
     * @param afterCompletionType the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder afterCompletionType(@Nullable AfterCompletionType afterCompletionType) {
      return set("after_completion_type", afterCompletionType);
    }

    /**
     * Sets {@code after_completion_url}: redirect target; required for {@code REDIRECT}.
     *
     * @param afterCompletionUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder afterCompletionUrl(@Nullable String afterCompletionUrl) {
      return set("after_completion_url", afterCompletionUrl);
    }

    /**
     * Sets {@code after_completion_message}: message; required for {@code MESSAGE}.
     *
     * @param afterCompletionMessage the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder afterCompletionMessage(@Nullable String afterCompletionMessage) {
      return set("after_completion_message", afterCompletionMessage);
    }

    /**
     * Sets {@code expires_at}: until when the link can be opened, ISO 8601, in the future.
     *
     * @param expiresAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      return set("expires_at", expiresAt);
    }

    /**
     * Sets {@code metadata}: free-form metadata.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public CreatePaymentLink build() {
      return new CreatePaymentLink(this);
    }
  }
}
