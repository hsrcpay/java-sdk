package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Fields of a crypto method.
 *
 * @param asset Asset, for example {@code usdc}.
 * @param network Network, for example {@code solana}.
 * @param payerAddress Address the customer pays from, when known.
 * @param refundAddress Where an overpay return or a refund goes.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CryptoDetails(
    @JsonProperty(value = "asset", required = true) String asset,
    @JsonProperty(value = "network", required = true) String network,
    @JsonProperty("payer_address") @Nullable String payerAddress,
    @JsonProperty("refund_address") @Nullable String refundAddress) {

  /**
   * Starts a {@link CryptoDetails}.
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
    builder.payerAddress = payerAddress;
    builder.refundAddress = refundAddress;
    return builder;
  }

  /** Builder of {@link CryptoDetails}. */
  public static final class Builder {
    private @Nullable String asset;
    private @Nullable String network;
    private @Nullable String payerAddress;
    private @Nullable String refundAddress;

    private Builder() {}

    /**
     * Sets {@code asset}: asset, for example {@code usdc}.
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
     * Sets {@code payerAddress}: address the customer pays from, when known.
     *
     * @param payerAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerAddress(@Nullable String payerAddress) {
      this.payerAddress = payerAddress;
      return this;
    }

    /**
     * Sets {@code refundAddress}: where an overpay return or a refund goes.
     *
     * @param refundAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder refundAddress(@Nullable String refundAddress) {
      this.refundAddress = refundAddress;
      return this;
    }

    /**
     * Builds the {@link CryptoDetails}.
     *
     * @return a new {@link CryptoDetails}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CryptoDetails build() {
      return new CryptoDetails(
          Models.required(asset, "asset"),
          Models.required(network, "network"),
          payerAddress,
          refundAddress);
    }
  }
}
