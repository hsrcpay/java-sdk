package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One entry of the append-only credit ledger.
 *
 * @param id Entry id.
 * @param accountId Account the entry belongs to.
 * @param customerId Customer the entry belongs to.
 * @param featureId Credit feature of the entry.
 * @param type Type of the entry.
 * @param amount Signed decimal string: positive for grants, rollovers and positive adjustments,
 *     negative for consumption and expiry.
 * @param periodStart Start of the period a per-period grant belongs to, ISO 8601.
 * @param expiresAt When the lot this entry opens stops being spendable, ISO 8601. {@code null}
 *     means no expiry.
 * @param sourceType Where the entry came from, for example {@code grant}, {@code entitlement_check}
 *     or {@code manual}.
 * @param sourceId Lot id for consumption and expiry entries, source id for grants.
 * @param idempotencyKey Key that keeps the entry from being written twice.
 * @param createdAt When the entry was written, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreditLedgerEntry(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "customer_id", required = true) String customerId,
    @JsonProperty(value = "feature_id", required = true) String featureId,
    @JsonProperty(value = "type", required = true) CreditLedgerEntryType type,
    @JsonProperty(value = "amount", required = true) String amount,
    @JsonProperty("period_start") @Nullable String periodStart,
    @JsonProperty("expires_at") @Nullable String expiresAt,
    @JsonProperty(value = "source_type", required = true) String sourceType,
    @JsonProperty("source_id") @Nullable String sourceId,
    @JsonProperty(value = "idempotency_key", required = true) String idempotencyKey,
    @JsonProperty(value = "created_at", required = true) String createdAt) {

  /**
   * Starts a {@link CreditLedgerEntry}.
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
    builder.accountId = accountId;
    builder.customerId = customerId;
    builder.featureId = featureId;
    builder.type = type;
    builder.amount = amount;
    builder.periodStart = periodStart;
    builder.expiresAt = expiresAt;
    builder.sourceType = sourceType;
    builder.sourceId = sourceId;
    builder.idempotencyKey = idempotencyKey;
    builder.createdAt = createdAt;
    return builder;
  }

  /** Builder of {@link CreditLedgerEntry}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String customerId;
    private @Nullable String featureId;
    private @Nullable CreditLedgerEntryType type;
    private @Nullable String amount;
    private @Nullable String periodStart;
    private @Nullable String expiresAt;
    private @Nullable String sourceType;
    private @Nullable String sourceId;
    private @Nullable String idempotencyKey;
    private @Nullable String createdAt;

    private Builder() {}

    /**
     * Sets {@code id}: entry id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the entry belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code customerId}: customer the entry belongs to.
     *
     * @param customerId the value
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code featureId}: credit feature of the entry.
     *
     * @param featureId the value
     * @return this builder
     */
    public Builder featureId(@Nullable String featureId) {
      this.featureId = featureId;
      return this;
    }

    /**
     * Sets {@code type}: type of the entry.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable CreditLedgerEntryType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code amount}: signed decimal string: positive for grants, rollovers and positive
     * adjustments, negative for consumption and expiry.
     *
     * @param amount the value
     * @return this builder
     */
    public Builder amount(@Nullable String amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Sets {@code periodStart}: start of the period a per-period grant belongs to, ISO 8601.
     *
     * @param periodStart the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder periodStart(@Nullable String periodStart) {
      this.periodStart = periodStart;
      return this;
    }

    /**
     * Sets {@code expiresAt}: when the lot this entry opens stops being spendable, ISO 8601. {@code
     * null} means no expiry.
     *
     * @param expiresAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      this.expiresAt = expiresAt;
      return this;
    }

    /**
     * Sets {@code sourceType}: where the entry came from, for example {@code grant}, {@code
     * entitlement_check} or {@code manual}.
     *
     * @param sourceType the value
     * @return this builder
     */
    public Builder sourceType(@Nullable String sourceType) {
      this.sourceType = sourceType;
      return this;
    }

    /**
     * Sets {@code sourceId}: lot id for consumption and expiry entries, source id for grants.
     *
     * @param sourceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder sourceId(@Nullable String sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    /**
     * Sets {@code idempotencyKey}: key that keeps the entry from being written twice.
     *
     * @param idempotencyKey the value
     * @return this builder
     */
    public Builder idempotencyKey(@Nullable String idempotencyKey) {
      this.idempotencyKey = idempotencyKey;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the entry was written, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Builds the {@link CreditLedgerEntry}.
     *
     * @return a new {@link CreditLedgerEntry}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CreditLedgerEntry build() {
      return new CreditLedgerEntry(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(customerId, "customerId"),
          Models.required(featureId, "featureId"),
          Models.required(type, "type"),
          Models.required(amount, "amount"),
          periodStart,
          expiresAt,
          Models.required(sourceType, "sourceType"),
          sourceId,
          Models.required(idempotencyKey, "idempotencyKey"),
          Models.required(createdAt, "createdAt"));
    }
  }
}
