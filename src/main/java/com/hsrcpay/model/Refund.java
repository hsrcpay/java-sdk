package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Money returned to the payer for a charge.
 *
 * @param id Refund id.
 * @param chargeId The charge that was refunded.
 * @param status Status of the refund.
 * @param reason Why the payment was refunded.
 * @param reasonOther Free text given with the reason {@code OTHER}.
 * @param metadata Metadata given when the refund was made.
 * @param amount Refunded amount in minor units.
 * @param currency Currency of the amount.
 * @param destination Crypto refunds: where the funds were sent.
 * @param assetAmount Crypto refunds: the amount in the asset's own units, as a decimal string.
 * @param rate Crypto refunds: presentment units per asset unit, as a decimal string.
 * @param providerQuoteId Crypto refunds: the provider quote the refund was priced with.
 * @param overpayReturn Whether this refund returns the surplus of an overpaid crypto payment.
 * @param createdAt When the refund was created, ISO 8601.
 * @param updatedAt When the refund last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Refund(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "charge_id", required = true) String chargeId,
    @JsonProperty(value = "status", required = true) String status,
    @JsonProperty(value = "reason", required = true) RefundReason reason,
    @JsonProperty("reason_other") @Nullable String reasonOther,
    @JsonProperty("metadata") @Nullable JsonNode metadata,
    @JsonProperty(value = "amount", required = true) long amount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty("destination") @Nullable RefundDestination destination,
    @JsonProperty("asset_amount") @Nullable String assetAmount,
    @JsonProperty("rate") @Nullable String rate,
    @JsonProperty("provider_quote_id") @Nullable String providerQuoteId,
    @JsonProperty("overpay_return") boolean overpayReturn,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link Refund}.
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
    builder.chargeId = chargeId;
    builder.status = status;
    builder.reason = reason;
    builder.reasonOther = reasonOther;
    builder.metadata = metadata;
    builder.amount = amount;
    builder.currency = currency;
    builder.destination = destination;
    builder.assetAmount = assetAmount;
    builder.rate = rate;
    builder.providerQuoteId = providerQuoteId;
    builder.overpayReturn = overpayReturn;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Refund}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String chargeId;
    private @Nullable String status;
    private @Nullable RefundReason reason;
    private @Nullable String reasonOther;
    private @Nullable JsonNode metadata;
    private @Nullable Long amount;
    private @Nullable Currency currency;
    private @Nullable RefundDestination destination;
    private @Nullable String assetAmount;
    private @Nullable String rate;
    private @Nullable String providerQuoteId;
    private @Nullable Boolean overpayReturn;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: refund id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code chargeId}: the charge that was refunded.
     *
     * @param chargeId the value
     * @return this builder
     */
    public Builder chargeId(@Nullable String chargeId) {
      this.chargeId = chargeId;
      return this;
    }

    /**
     * Sets {@code status}: status of the refund.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable String status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code reason}: why the payment was refunded.
     *
     * @param reason the value
     * @return this builder
     */
    public Builder reason(@Nullable RefundReason reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Sets {@code reasonOther}: free text given with the reason {@code OTHER}.
     *
     * @param reasonOther the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reasonOther(@Nullable String reasonOther) {
      this.reasonOther = reasonOther;
      return this;
    }

    /**
     * Sets {@code metadata}: metadata given when the refund was made.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable JsonNode metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code amount}: refunded amount in minor units.
     *
     * @param amount the value
     * @return this builder
     */
    public Builder amount(long amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Sets {@code currency}: currency of the amount.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code destination}: crypto refunds: where the funds were sent.
     *
     * @param destination the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder destination(@Nullable RefundDestination destination) {
      this.destination = destination;
      return this;
    }

    /**
     * Sets {@code assetAmount}: crypto refunds: the amount in the asset's own units, as a decimal
     * string.
     *
     * @param assetAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder assetAmount(@Nullable String assetAmount) {
      this.assetAmount = assetAmount;
      return this;
    }

    /**
     * Sets {@code rate}: crypto refunds: presentment units per asset unit, as a decimal string.
     *
     * @param rate the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder rate(@Nullable String rate) {
      this.rate = rate;
      return this;
    }

    /**
     * Sets {@code providerQuoteId}: crypto refunds: the provider quote the refund was priced with.
     *
     * @param providerQuoteId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder providerQuoteId(@Nullable String providerQuoteId) {
      this.providerQuoteId = providerQuoteId;
      return this;
    }

    /**
     * Sets {@code overpayReturn}: whether this refund returns the surplus of an overpaid crypto
     * payment.
     *
     * @param overpayReturn the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder overpayReturn(@Nullable Boolean overpayReturn) {
      this.overpayReturn = overpayReturn;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the refund was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the refund last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Refund}.
     *
     * @return a new {@link Refund}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Refund build() {
      return new Refund(
          Models.required(id, "id"),
          Models.required(chargeId, "chargeId"),
          Models.required(status, "status"),
          Models.required(reason, "reason"),
          reasonOther,
          metadata,
          Models.required(amount, "amount"),
          Models.required(currency, "currency"),
          destination,
          assetAmount,
          rate,
          providerQuoteId,
          overpayReturn == null ? false : overpayReturn,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
