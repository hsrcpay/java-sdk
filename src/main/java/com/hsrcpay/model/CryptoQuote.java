package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Crypto quote of a charge and the amount received on chain.
 *
 * @param asset Asset code, for example {@code usdc}.
 * @param network Network, for example {@code solana}.
 * @param assetAmount Quoted asset amount, as a decimal string.
 * @param rate Presentment currency units per asset unit, as a decimal string.
 * @param expiresAt When the quote expires, ISO 8601.
 * @param providerQuoteId The provider's quote id.
 * @param receivedAmount Asset amount seen on chain, as a decimal string; {@code null} until funds
 *     are seen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CryptoQuote(
    @JsonProperty(value = "asset", required = true) String asset,
    @JsonProperty(value = "network", required = true) String network,
    @JsonProperty(value = "asset_amount", required = true) String assetAmount,
    @JsonProperty(value = "rate", required = true) String rate,
    @JsonProperty(value = "expires_at", required = true) String expiresAt,
    @JsonProperty("provider_quote_id") @Nullable String providerQuoteId,
    @JsonProperty("received_amount") @Nullable String receivedAmount) {

  /**
   * Starts a {@link CryptoQuote}.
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
    builder.asset = asset;
    builder.network = network;
    builder.assetAmount = assetAmount;
    builder.rate = rate;
    builder.expiresAt = expiresAt;
    builder.providerQuoteId = providerQuoteId;
    builder.receivedAmount = receivedAmount;
    return builder;
  }

  /** Builder of {@link CryptoQuote}. */
  public static final class Builder {
    private @Nullable String asset;
    private @Nullable String network;
    private @Nullable String assetAmount;
    private @Nullable String rate;
    private @Nullable String expiresAt;
    private @Nullable String providerQuoteId;
    private @Nullable String receivedAmount;

    private Builder() {}

    /**
     * Sets {@code asset}: asset code, for example {@code usdc}.
     *
     * @param asset the value
     * @return this builder
     */
    public Builder asset(@Nullable String asset) {
      this.asset = asset;
      return this;
    }

    /**
     * Sets {@code network}: network, for example {@code solana}.
     *
     * @param network the value
     * @return this builder
     */
    public Builder network(@Nullable String network) {
      this.network = network;
      return this;
    }

    /**
     * Sets {@code assetAmount}: quoted asset amount, as a decimal string.
     *
     * @param assetAmount the value
     * @return this builder
     */
    public Builder assetAmount(@Nullable String assetAmount) {
      this.assetAmount = assetAmount;
      return this;
    }

    /**
     * Sets {@code rate}: presentment currency units per asset unit, as a decimal string.
     *
     * @param rate the value
     * @return this builder
     */
    public Builder rate(@Nullable String rate) {
      this.rate = rate;
      return this;
    }

    /**
     * Sets {@code expiresAt}: when the quote expires, ISO 8601.
     *
     * @param expiresAt the value
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      this.expiresAt = expiresAt;
      return this;
    }

    /**
     * Sets {@code providerQuoteId}: the provider's quote id.
     *
     * @param providerQuoteId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder providerQuoteId(@Nullable String providerQuoteId) {
      this.providerQuoteId = providerQuoteId;
      return this;
    }

    /**
     * Sets {@code receivedAmount}: asset amount seen on chain, as a decimal string; {@code null}
     * until funds are seen.
     *
     * @param receivedAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder receivedAmount(@Nullable String receivedAmount) {
      this.receivedAmount = receivedAmount;
      return this;
    }

    /**
     * Builds the {@link CryptoQuote}.
     *
     * @return a new {@link CryptoQuote}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CryptoQuote build() {
      return new CryptoQuote(
          Models.required(asset, "asset"),
          Models.required(network, "network"),
          Models.required(assetAmount, "assetAmount"),
          Models.required(rate, "rate"),
          Models.required(expiresAt, "expiresAt"),
          providerQuoteId,
          receivedAmount);
    }
  }
}
