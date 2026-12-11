package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.AfterCompletionType;
import com.hsrcpay.model.AmountMode;
import com.hsrcpay.model.CollectAddress;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.PaymentLinkStatus;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code paymentLinks().update(...)}. At least one field must be set. */
public final class UpdatePaymentLink extends Params {
  private UpdatePaymentLink(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdatePaymentLink} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdatePaymentLink}
   */
  public static UpdatePaymentLink empty() {
    return builder().build();
  }

  /** Builder of {@link UpdatePaymentLink}. */
  public static final class Builder extends Params.Builder<Builder, UpdatePaymentLink> {
    private Builder() {}

    /**
     * Sets {@code name}: name, 1 to 255 characters.
     *
     * @param name the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      return set("name", name);
    }

    /**
     * Sets {@code status}: {@code ACTIVE}, {@code INACTIVE} or {@code ARCHIVED}. {@code EXPIRED} is
     * set by the platform only.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable PaymentLinkStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code currency}: currency of the amounts.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    /**
     * Sets {@code amount_mode}: where the amount comes from.
     *
     * @param amountMode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amountMode(@Nullable AmountMode amountMode) {
      return set("amount_mode", amountMode);
    }

    /**
     * Sets {@code fixed_amount}: amount of a {@code FIXED} link.
     *
     * @param fixedAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder fixedAmount(@Nullable Long fixedAmount) {
      return set("fixed_amount", fixedAmount == null ? null : fixedAmount.toString());
    }

    /**
     * Sets {@code customer_input_min}: lowest amount the payer may enter.
     *
     * @param customerInputMin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerInputMin(@Nullable Long customerInputMin) {
      return set(
          "customer_input_min", customerInputMin == null ? null : customerInputMin.toString());
    }

    /**
     * Sets {@code customer_input_max}: highest amount the payer may enter.
     *
     * @param customerInputMax the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerInputMax(@Nullable Long customerInputMax) {
      return set(
          "customer_input_max", customerInputMax == null ? null : customerInputMax.toString());
    }

    /**
     * Sets {@code customer_input_preset}: amount suggested to the payer.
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
     * Sets {@code collect_address}: which addresses are asked for.
     *
     * @param collectAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder collectAddress(@Nullable CollectAddress collectAddress) {
      return set("collect_address", collectAddress);
    }

    /**
     * Sets {@code collect_phone}: whether the payer's phone is asked for.
     *
     * @param collectPhone the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder collectPhone(@Nullable Boolean collectPhone) {
      return set("collect_phone", collectPhone);
    }

    /**
     * Sets {@code after_completion_type}: what the payer sees after paying.
     *
     * @param afterCompletionType the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder afterCompletionType(@Nullable AfterCompletionType afterCompletionType) {
      return set("after_completion_type", afterCompletionType);
    }

    /**
     * Sets {@code after_completion_url}: redirect target; {@code null} clears it.
     *
     * @param afterCompletionUrl the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder afterCompletionUrl(@Nullable String afterCompletionUrl) {
      return setNullable("after_completion_url", afterCompletionUrl);
    }

    /**
     * Sets {@code after_completion_message}: message; {@code null} clears it.
     *
     * @param afterCompletionMessage the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder afterCompletionMessage(@Nullable String afterCompletionMessage) {
      return setNullable("after_completion_message", afterCompletionMessage);
    }

    /**
     * Sets {@code expires_at}: until when the link can be opened, ISO 8601, in the future; {@code
     * null} removes the limit.
     *
     * @param expiresAt the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      return setNullable("expires_at", expiresAt);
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
    public UpdatePaymentLink build() {
      return new UpdatePaymentLink(this);
    }
  }
}
