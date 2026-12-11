package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Where a crypto refund was sent.
 *
 * @param address Receiving address.
 * @param network Network of the address, for example {@code solana}.
 * @param asset Asset code, for example {@code usdc}.
 * @param memo Memo or tag some networks need.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RefundDestination(
    @JsonProperty(value = "address", required = true) String address,
    @JsonProperty(value = "network", required = true) String network,
    @JsonProperty("asset") @Nullable String asset,
    @JsonProperty("memo") @Nullable String memo) {

  /**
   * Starts a {@link RefundDestination}.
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
    builder.address = address;
    builder.network = network;
    builder.asset = asset;
    builder.memo = memo;
    return builder;
  }

  /** Builder of {@link RefundDestination}. */
  public static final class Builder {
    private @Nullable String address;
    private @Nullable String network;
    private @Nullable String asset;
    private @Nullable String memo;

    private Builder() {}

    /**
     * Sets {@code address}: receiving address.
     *
     * @param address the value
     * @return this builder
     */
    public Builder address(@Nullable String address) {
      this.address = address;
      return this;
    }

    /**
     * Sets {@code network}: network of the address, for example {@code solana}.
     *
     * @param network the value
     * @return this builder
     */
    public Builder network(@Nullable String network) {
      this.network = network;
      return this;
    }

    /**
     * Sets {@code asset}: asset code, for example {@code usdc}.
     *
     * @param asset the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder asset(@Nullable String asset) {
      this.asset = asset;
      return this;
    }

    /**
     * Sets {@code memo}: memo or tag some networks need.
     *
     * @param memo the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder memo(@Nullable String memo) {
      this.memo = memo;
      return this;
    }

    /**
     * Builds the {@link RefundDestination}.
     *
     * @return a new {@link RefundDestination}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public RefundDestination build() {
      return new RefundDestination(
          Models.required(address, "address"), Models.required(network, "network"), asset, memo);
    }
  }
}
