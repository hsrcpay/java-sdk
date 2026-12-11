package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * What a fee rule of a config can match.
 *
 * @param methods Methods the config allows.
 * @param supportsInstallments Whether any allowed method offers installments.
 * @param cardOrigins Card origins a rule can match.
 * @param currencies Currencies a rule can match.
 * @param percentBps Allowed range of {@code percent_bps}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record FeeRuleOptions(
    @JsonProperty("methods") List<FeeRuleMethodOption> methods,
    @JsonProperty("supports_installments") boolean supportsInstallments,
    @JsonProperty("card_origins") List<CardOrigin> cardOrigins,
    @JsonProperty("currencies") List<Currency> currencies,
    @JsonProperty(value = "percent_bps", required = true) PercentBpsRange percentBps) {

  /** Copies collections so the record stays immutable. */
  public FeeRuleOptions {
    methods = Models.list(methods);
    cardOrigins = Models.list(cardOrigins);
    currencies = Models.list(currencies);
  }

  /**
   * Starts a {@link FeeRuleOptions}.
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
    builder.methods = methods;
    builder.supportsInstallments = supportsInstallments;
    builder.cardOrigins = cardOrigins;
    builder.currencies = currencies;
    builder.percentBps = percentBps;
    return builder;
  }

  /** Builder of {@link FeeRuleOptions}. */
  public static final class Builder {
    private @Nullable List<FeeRuleMethodOption> methods;
    private @Nullable Boolean supportsInstallments;
    private @Nullable List<CardOrigin> cardOrigins;
    private @Nullable List<Currency> currencies;
    private @Nullable PercentBpsRange percentBps;

    private Builder() {}

    /**
     * Sets {@code methods}: methods the config allows.
     *
     * @param methods the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methods(@Nullable List<FeeRuleMethodOption> methods) {
      this.methods = methods;
      return this;
    }

    /**
     * Sets {@code supportsInstallments}: whether any allowed method offers installments.
     *
     * @param supportsInstallments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder supportsInstallments(@Nullable Boolean supportsInstallments) {
      this.supportsInstallments = supportsInstallments;
      return this;
    }

    /**
     * Sets {@code cardOrigins}: card origins a rule can match.
     *
     * @param cardOrigins the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cardOrigins(@Nullable List<CardOrigin> cardOrigins) {
      this.cardOrigins = cardOrigins;
      return this;
    }

    /**
     * Sets {@code currencies}: currencies a rule can match.
     *
     * @param currencies the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currencies(@Nullable List<Currency> currencies) {
      this.currencies = currencies;
      return this;
    }

    /**
     * Sets {@code percentBps}: allowed range of {@code percent_bps}.
     *
     * @param percentBps the value
     * @return this builder
     */
    public Builder percentBps(@Nullable PercentBpsRange percentBps) {
      this.percentBps = percentBps;
      return this;
    }

    /**
     * Builds the {@link FeeRuleOptions}.
     *
     * @return a new {@link FeeRuleOptions}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public FeeRuleOptions build() {
      return new FeeRuleOptions(
          methods,
          supportsInstallments == null ? false : supportsInstallments,
          cardOrigins,
          currencies,
          Models.required(percentBps, "percentBps"));
    }
  }
}
