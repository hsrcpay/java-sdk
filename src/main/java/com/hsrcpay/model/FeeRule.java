package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * What a provider charges for the payments a rule matches.
 *
 * @param id Fee rule id.
 * @param paymentProviderConfigId Config the rule belongs to.
 * @param methodKey Method key the rule matches. {@code null} matches any method.
 * @param installments Installment count the rule matches. {@code null} is a single payment.
 * @param cardOrigin Card origin the rule matches. {@code null} matches any origin.
 * @param currency Payment currency the rule matches. {@code null} matches any currency.
 * @param percentBps Percentage fee in basis points (290 is 2.90%).
 * @param fixedMinor Fixed fee in minor units of {@code fixed_currency}.
 * @param fixedCurrency Currency of the fixed fee.
 * @param methodLabel Readable method name; "Any method" when {@code method_key} is {@code null}.
 *     Set by the fee rule routes.
 * @param methodKind Kind of the matched method. Set by the fee rule routes.
 * @param installmentsLabel "Single payment" or "N installments". Set by the fee rule routes.
 * @param percent {@code percent_bps} as a decimal string, for example {@code 2.90}. Set by the fee
 *     rule routes.
 * @param createdAt When the rule was created, ISO 8601.
 * @param updatedAt When the rule last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record FeeRule(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "payment_provider_config_id", required = true)
        String paymentProviderConfigId,
    @JsonProperty("method_key") @Nullable String methodKey,
    @JsonProperty("installments") @Nullable Integer installments,
    @JsonProperty("card_origin") @Nullable CardOrigin cardOrigin,
    @JsonProperty("currency") @Nullable Currency currency,
    @JsonProperty(value = "percent_bps", required = true) int percentBps,
    @JsonFormat(shape = JsonFormat.Shape.STRING)
        @JsonProperty(value = "fixed_minor", required = true)
        long fixedMinor,
    @JsonProperty(value = "fixed_currency", required = true) Currency fixedCurrency,
    @JsonProperty("method_label") @Nullable String methodLabel,
    @JsonProperty("method_kind") @Nullable MethodKind methodKind,
    @JsonProperty("installments_label") @Nullable String installmentsLabel,
    @JsonProperty("percent") @Nullable String percent,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link FeeRule}.
   *
   * @return a builder with every field unset
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * A builder that starts from this value.
   *
   * @return a builder with the fields of this value
   */
  public Builder toBuilder() {
    Builder builder = new Builder();
    builder.id = id;
    builder.paymentProviderConfigId = paymentProviderConfigId;
    builder.methodKey = methodKey;
    builder.installments = installments;
    builder.cardOrigin = cardOrigin;
    builder.currency = currency;
    builder.percentBps = percentBps;
    builder.fixedMinor = fixedMinor;
    builder.fixedCurrency = fixedCurrency;
    builder.methodLabel = methodLabel;
    builder.methodKind = methodKind;
    builder.installmentsLabel = installmentsLabel;
    builder.percent = percent;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link FeeRule}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String paymentProviderConfigId;
    private @Nullable String methodKey;
    private @Nullable Integer installments;
    private @Nullable CardOrigin cardOrigin;
    private @Nullable Currency currency;
    private @Nullable Integer percentBps;
    private @Nullable Long fixedMinor;
    private @Nullable Currency fixedCurrency;
    private @Nullable String methodLabel;
    private @Nullable MethodKind methodKind;
    private @Nullable String installmentsLabel;
    private @Nullable String percent;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: fee rule id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code paymentProviderConfigId}: config the rule belongs to.
     *
     * @param paymentProviderConfigId the value
     * @return this builder
     */
    public Builder paymentProviderConfigId(@Nullable String paymentProviderConfigId) {
      this.paymentProviderConfigId = paymentProviderConfigId;
      return this;
    }

    /**
     * Sets {@code methodKey}: method key the rule matches. {@code null} matches any method.
     *
     * @param methodKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKey(@Nullable String methodKey) {
      this.methodKey = methodKey;
      return this;
    }

    /**
     * Sets {@code installments}: installment count the rule matches. {@code null} is a single
     * payment.
     *
     * @param installments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installments(@Nullable Integer installments) {
      this.installments = installments;
      return this;
    }

    /**
     * Sets {@code cardOrigin}: card origin the rule matches. {@code null} matches any origin.
     *
     * @param cardOrigin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cardOrigin(@Nullable CardOrigin cardOrigin) {
      this.cardOrigin = cardOrigin;
      return this;
    }

    /**
     * Sets {@code currency}: payment currency the rule matches. {@code null} matches any currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code percentBps}: percentage fee in basis points (290 is 2.90%).
     *
     * @param percentBps the value
     * @return this builder
     */
    public Builder percentBps(int percentBps) {
      this.percentBps = percentBps;
      return this;
    }

    /**
     * Sets {@code fixedMinor}: fixed fee in minor units of {@code fixed_currency}.
     *
     * @param fixedMinor the value
     * @return this builder
     */
    public Builder fixedMinor(long fixedMinor) {
      this.fixedMinor = fixedMinor;
      return this;
    }

    /**
     * Sets {@code fixedCurrency}: currency of the fixed fee.
     *
     * @param fixedCurrency the value
     * @return this builder
     */
    public Builder fixedCurrency(@Nullable Currency fixedCurrency) {
      this.fixedCurrency = fixedCurrency;
      return this;
    }

    /**
     * Sets {@code methodLabel}: readable method name; "Any method" when {@code method_key} is
     * {@code null}. Set by the fee rule routes.
     *
     * @param methodLabel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodLabel(@Nullable String methodLabel) {
      this.methodLabel = methodLabel;
      return this;
    }

    /**
     * Sets {@code methodKind}: kind of the matched method. Set by the fee rule routes.
     *
     * @param methodKind the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKind(@Nullable MethodKind methodKind) {
      this.methodKind = methodKind;
      return this;
    }

    /**
     * Sets {@code installmentsLabel}: "Single payment" or "N installments". Set by the fee rule
     * routes.
     *
     * @param installmentsLabel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installmentsLabel(@Nullable String installmentsLabel) {
      this.installmentsLabel = installmentsLabel;
      return this;
    }

    /**
     * Sets {@code percent}: {@code percent_bps} as a decimal string, for example {@code 2.90}. Set
     * by the fee rule routes.
     *
     * @param percent the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder percent(@Nullable String percent) {
      this.percent = percent;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the rule was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the rule last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link FeeRule}.
     *
     * @return a new {@link FeeRule}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public FeeRule build() {
      return new FeeRule(
          Models.required(id, "id"),
          Models.required(paymentProviderConfigId, "paymentProviderConfigId"),
          methodKey,
          installments,
          cardOrigin,
          currency,
          Models.required(percentBps, "percentBps"),
          Models.required(fixedMinor, "fixedMinor"),
          Models.required(fixedCurrency, "fixedCurrency"),
          methodLabel,
          methodKind,
          installmentsLabel,
          percent,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
