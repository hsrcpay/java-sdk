package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * One ledger entry written by an adjustment.
 *
 * @param id Entry id.
 * @param amount Signed decimal string.
 * @param sourceId Lot the entry draws on.
 * @param idempotencyKey Key of the entry.
 * @param createdAt When the entry was written, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreditAdjustmentEntry(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "amount", required = true) String amount,
    @JsonProperty("source_id") @Nullable String sourceId,
    @JsonProperty(value = "idempotency_key", required = true) String idempotencyKey,
    @JsonProperty(value = "created_at", required = true) String createdAt) {

  /**
   * Starts a {@link CreditAdjustmentEntry}.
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
    builder.amount = amount;
    builder.sourceId = sourceId;
    builder.idempotencyKey = idempotencyKey;
    builder.createdAt = createdAt;
    return builder;
  }

  /** Builder of {@link CreditAdjustmentEntry}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String amount;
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
     * Sets {@code amount}: signed decimal string.
     *
     * @param amount the value
     * @return this builder
     */
    public Builder amount(@Nullable String amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Sets {@code sourceId}: lot the entry draws on.
     *
     * @param sourceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder sourceId(@Nullable String sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    /**
     * Sets {@code idempotencyKey}: key of the entry.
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
     * Builds the {@link CreditAdjustmentEntry}.
     *
     * @return a new {@link CreditAdjustmentEntry}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CreditAdjustmentEntry build() {
      return new CreditAdjustmentEntry(
          Models.required(id, "id"),
          Models.required(amount, "amount"),
          sourceId,
          Models.required(idempotencyKey, "idempotencyKey"),
          Models.required(createdAt, "createdAt"));
    }
  }
}
