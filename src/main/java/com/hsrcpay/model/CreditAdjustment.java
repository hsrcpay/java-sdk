package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The result of a credit ledger adjustment.
 *
 * @param entries The entries written: one for a positive amount, one per lot drawn on for a
 *     negative amount.
 * @param balance Balance of the feature after the adjustment, as a decimal string.
 * @param replayed Whether {@code idempotency_key} was already used and the first result is
 *     returned.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreditAdjustment(
    @JsonProperty("entries") List<CreditAdjustmentEntry> entries,
    @JsonProperty(value = "balance", required = true) String balance,
    @JsonProperty("replayed") boolean replayed) {

  /** Copies collections so the record stays immutable. */
  public CreditAdjustment {
    entries = Models.list(entries);
  }

  /**
   * Starts a {@link CreditAdjustment}.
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
    builder.entries = entries;
    builder.balance = balance;
    builder.replayed = replayed;
    return builder;
  }

  /** Builder of {@link CreditAdjustment}. */
  public static final class Builder {
    private @Nullable List<CreditAdjustmentEntry> entries;
    private @Nullable String balance;
    private @Nullable Boolean replayed;

    private Builder() {}

    /**
     * Sets {@code entries}: the entries written: one for a positive amount, one per lot drawn on
     * for a negative amount.
     *
     * @param entries the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder entries(@Nullable List<CreditAdjustmentEntry> entries) {
      this.entries = entries;
      return this;
    }

    /**
     * Sets {@code balance}: balance of the feature after the adjustment, as a decimal string.
     *
     * @param balance the value
     * @return this builder
     */
    public Builder balance(@Nullable String balance) {
      this.balance = balance;
      return this;
    }

    /**
     * Sets {@code replayed}: whether {@code idempotency_key} was already used and the first result
     * is returned.
     *
     * @param replayed the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder replayed(@Nullable Boolean replayed) {
      this.replayed = replayed;
      return this;
    }

    /**
     * Builds the {@link CreditAdjustment}.
     *
     * @return a new {@link CreditAdjustment}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CreditAdjustment build() {
      return new CreditAdjustment(
          entries, Models.required(balance, "balance"), replayed == null ? false : replayed);
    }
  }
}
