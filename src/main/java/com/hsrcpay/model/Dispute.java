package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A chargeback opened by a cardholder.
 *
 * @param id Dispute id.
 * @param accountId Account the dispute belongs to.
 * @param paymentId Disputed payment.
 * @param chargeId Disputed charge.
 * @param amount Disputed amount in minor units.
 * @param currency Currency of the amount.
 * @param reason Why the cardholder disputes the charge.
 * @param status Where the dispute stands.
 * @param evidence The evidence saved so far.
 * @param evidenceDueBy You must respond before this time, ISO 8601.
 * @param providerReference Reference of the dispute at the provider.
 * @param metadata Your key-value data. Values are strings.
 * @param submittedAt When the evidence was sent, ISO 8601.
 * @param closedAt When the dispute was decided, ISO 8601.
 * @param createdAt When the dispute was opened, ISO 8601.
 * @param updatedAt When the dispute last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Dispute(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "payment_id", required = true) String paymentId,
    @JsonProperty(value = "charge_id", required = true) String chargeId,
    @JsonProperty(value = "amount", required = true) long amount,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "reason", required = true) DisputeReason reason,
    @JsonProperty(value = "status", required = true) DisputeStatus status,
    @JsonProperty("evidence") @Nullable DisputeEvidence evidence,
    @JsonProperty(value = "evidence_due_by", required = true) String evidenceDueBy,
    @JsonProperty("provider_reference") @Nullable String providerReference,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty("submitted_at") @Nullable String submittedAt,
    @JsonProperty("closed_at") @Nullable String closedAt,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public Dispute {
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link Dispute}.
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
    builder.paymentId = paymentId;
    builder.chargeId = chargeId;
    builder.amount = amount;
    builder.currency = currency;
    builder.reason = reason;
    builder.status = status;
    builder.evidence = evidence;
    builder.evidenceDueBy = evidenceDueBy;
    builder.providerReference = providerReference;
    builder.metadata = metadata;
    builder.submittedAt = submittedAt;
    builder.closedAt = closedAt;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Dispute}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String paymentId;
    private @Nullable String chargeId;
    private @Nullable Long amount;
    private @Nullable Currency currency;
    private @Nullable DisputeReason reason;
    private @Nullable DisputeStatus status;
    private @Nullable DisputeEvidence evidence;
    private @Nullable String evidenceDueBy;
    private @Nullable String providerReference;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String submittedAt;
    private @Nullable String closedAt;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: dispute id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the dispute belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code paymentId}: disputed payment.
     *
     * @param paymentId the value
     * @return this builder
     */
    public Builder paymentId(@Nullable String paymentId) {
      this.paymentId = paymentId;
      return this;
    }

    /**
     * Sets {@code chargeId}: disputed charge.
     *
     * @param chargeId the value
     * @return this builder
     */
    public Builder chargeId(@Nullable String chargeId) {
      this.chargeId = chargeId;
      return this;
    }

    /**
     * Sets {@code amount}: disputed amount in minor units.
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
     * Sets {@code reason}: why the cardholder disputes the charge.
     *
     * @param reason the value
     * @return this builder
     */
    public Builder reason(@Nullable DisputeReason reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Sets {@code status}: where the dispute stands.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable DisputeStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code evidence}: the evidence saved so far.
     *
     * @param evidence the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder evidence(@Nullable DisputeEvidence evidence) {
      this.evidence = evidence;
      return this;
    }

    /**
     * Sets {@code evidenceDueBy}: you must respond before this time, ISO 8601.
     *
     * @param evidenceDueBy the value
     * @return this builder
     */
    public Builder evidenceDueBy(@Nullable String evidenceDueBy) {
      this.evidenceDueBy = evidenceDueBy;
      return this;
    }

    /**
     * Sets {@code providerReference}: reference of the dispute at the provider.
     *
     * @param providerReference the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder providerReference(@Nullable String providerReference) {
      this.providerReference = providerReference;
      return this;
    }

    /**
     * Sets {@code metadata}: your key-value data. Values are strings.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code submittedAt}: when the evidence was sent, ISO 8601.
     *
     * @param submittedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder submittedAt(@Nullable String submittedAt) {
      this.submittedAt = submittedAt;
      return this;
    }

    /**
     * Sets {@code closedAt}: when the dispute was decided, ISO 8601.
     *
     * @param closedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder closedAt(@Nullable String closedAt) {
      this.closedAt = closedAt;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the dispute was opened, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the dispute last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Dispute}.
     *
     * @return a new {@link Dispute}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Dispute build() {
      return new Dispute(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(paymentId, "paymentId"),
          Models.required(chargeId, "chargeId"),
          Models.required(amount, "amount"),
          Models.required(currency, "currency"),
          Models.required(reason, "reason"),
          Models.required(status, "status"),
          evidence,
          Models.required(evidenceDueBy, "evidenceDueBy"),
          providerReference,
          metadata,
          submittedAt,
          closedAt,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
