package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * Conditions of a rule. A payment matches when every set condition holds.
 *
 * @param methodKinds Method kinds.
 * @param methodKeys Method keys, for example {@code card:visa}.
 * @param currencies Currencies.
 * @param amountMinor Amount range in minor units.
 * @param cardNetworks Card networks.
 * @param cardCountries Card issuer countries (ISO 3166-1 alpha-2).
 * @param issuers Card issuers.
 * @param binRanges Inclusive ranges of BIN prefixes.
 * @param installments Installment count range; a single payment counts as 1.
 * @param metadata Metadata values the payment must have.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RuleConditions(
    @JsonProperty("methodKinds") @Nullable List<MethodKind> methodKinds,
    @JsonProperty("methodKeys") @Nullable List<String> methodKeys,
    @JsonProperty("currencies") @Nullable List<Currency> currencies,
    @JsonProperty("amountMinor") @Nullable AmountRange amountMinor,
    @JsonProperty("cardNetworks") @Nullable List<CardNetwork> cardNetworks,
    @JsonProperty("cardCountries") @Nullable List<String> cardCountries,
    @JsonProperty("issuers") @Nullable List<String> issuers,
    @JsonProperty("binRanges") @Nullable List<BinRange> binRanges,
    @JsonProperty("installments") @Nullable InstallmentRange installments,
    @JsonProperty("metadata") @Nullable Map<String, String> metadata) {

  /** Copies collections so the record stays immutable. */
  public RuleConditions {
    methodKinds = methodKinds == null ? null : Models.list(methodKinds);
    methodKeys = methodKeys == null ? null : Models.list(methodKeys);
    currencies = currencies == null ? null : Models.list(currencies);
    cardNetworks = cardNetworks == null ? null : Models.list(cardNetworks);
    cardCountries = cardCountries == null ? null : Models.list(cardCountries);
    issuers = issuers == null ? null : Models.list(issuers);
    binRanges = binRanges == null ? null : Models.list(binRanges);
    metadata = metadata == null ? null : Models.map(metadata);
  }

  /**
   * Starts a {@link RuleConditions}.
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
    builder.methodKinds = methodKinds;
    builder.methodKeys = methodKeys;
    builder.currencies = currencies;
    builder.amountMinor = amountMinor;
    builder.cardNetworks = cardNetworks;
    builder.cardCountries = cardCountries;
    builder.issuers = issuers;
    builder.binRanges = binRanges;
    builder.installments = installments;
    builder.metadata = metadata;
    return builder;
  }

  /** Builder of {@link RuleConditions}. */
  public static final class Builder {
    private @Nullable List<MethodKind> methodKinds;
    private @Nullable List<String> methodKeys;
    private @Nullable List<Currency> currencies;
    private @Nullable AmountRange amountMinor;
    private @Nullable List<CardNetwork> cardNetworks;
    private @Nullable List<String> cardCountries;
    private @Nullable List<String> issuers;
    private @Nullable List<BinRange> binRanges;
    private @Nullable InstallmentRange installments;
    private @Nullable Map<String, String> metadata;

    private Builder() {}

    /**
     * Sets {@code methodKinds}: method kinds.
     *
     * @param methodKinds the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKinds(@Nullable List<MethodKind> methodKinds) {
      this.methodKinds = methodKinds;
      return this;
    }

    /**
     * Sets {@code methodKeys}: method keys, for example {@code card:visa}.
     *
     * @param methodKeys the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKeys(@Nullable List<String> methodKeys) {
      this.methodKeys = methodKeys;
      return this;
    }

    /**
     * Sets {@code currencies}: currencies.
     *
     * @param currencies the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currencies(@Nullable List<Currency> currencies) {
      this.currencies = currencies;
      return this;
    }

    /**
     * Sets {@code amountMinor}: amount range in minor units.
     *
     * @param amountMinor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amountMinor(@Nullable AmountRange amountMinor) {
      this.amountMinor = amountMinor;
      return this;
    }

    /**
     * Sets {@code cardNetworks}: card networks.
     *
     * @param cardNetworks the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cardNetworks(@Nullable List<CardNetwork> cardNetworks) {
      this.cardNetworks = cardNetworks;
      return this;
    }

    /**
     * Sets {@code cardCountries}: card issuer countries (ISO 3166-1 alpha-2).
     *
     * @param cardCountries the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cardCountries(@Nullable List<String> cardCountries) {
      this.cardCountries = cardCountries;
      return this;
    }

    /**
     * Sets {@code issuers}: card issuers.
     *
     * @param issuers the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder issuers(@Nullable List<String> issuers) {
      this.issuers = issuers;
      return this;
    }

    /**
     * Sets {@code binRanges}: inclusive ranges of BIN prefixes.
     *
     * @param binRanges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder binRanges(@Nullable List<BinRange> binRanges) {
      this.binRanges = binRanges;
      return this;
    }

    /**
     * Sets {@code installments}: installment count range; a single payment counts as 1.
     *
     * @param installments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installments(@Nullable InstallmentRange installments) {
      this.installments = installments;
      return this;
    }

    /**
     * Sets {@code metadata}: metadata values the payment must have.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, String> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Builds the {@link RuleConditions}.
     *
     * @return a new {@link RuleConditions}
     */
    public RuleConditions build() {
      return new RuleConditions(
          methodKinds,
          methodKeys,
          currencies,
          amountMinor,
          cardNetworks,
          cardCountries,
          issuers,
          binRanges,
          installments,
          metadata);
    }
  }
}
