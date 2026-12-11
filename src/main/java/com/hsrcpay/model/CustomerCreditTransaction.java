package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * One movement of a customer's credit balance.
 *
 * @param id Transaction id.
 * @param customerId Customer the transaction belongs to.
 * @param creditBalanceId Balance the transaction moved.
 * @param currency Currency of the amount.
 * @param amount Amount in minor units: positive for {@code ISSUE}, negative for {@code APPLY},
 *     either sign for {@code ADJUST}. The API sends it as an integer string.
 * @param type What the transaction did.
 * @param reason Why the credit was issued or adjusted.
 * @param subscriptionChangeId Subscription change the credit came from.
 * @param invoiceId Invoice the credit was applied to.
 * @param invoiceLineItemId Invoice line that carries the applied credit.
 * @param metadata Your key-value data.
 * @param createdAt When the transaction was made, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CustomerCreditTransaction(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "customer_id", required = true) String customerId,
    @JsonProperty(value = "credit_balance_id", required = true) String creditBalanceId,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonFormat(shape = JsonFormat.Shape.STRING) @JsonProperty(value = "amount", required = true)
        long amount,
    @JsonProperty(value = "type", required = true) CustomerCreditTransactionType type,
    @JsonProperty("reason") @Nullable CustomerCreditReason reason,
    @JsonProperty("subscription_change_id") @Nullable String subscriptionChangeId,
    @JsonProperty("invoice_id") @Nullable String invoiceId,
    @JsonProperty("invoice_line_item_id") @Nullable String invoiceLineItemId,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt) {

  /** Copies collections so the record stays immutable. */
  public CustomerCreditTransaction {
    metadata = Models.map(metadata);
  }

  /**
   * Starts a {@link CustomerCreditTransaction}.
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
    builder.customerId = customerId;
    builder.creditBalanceId = creditBalanceId;
    builder.currency = currency;
    builder.amount = amount;
    builder.type = type;
    builder.reason = reason;
    builder.subscriptionChangeId = subscriptionChangeId;
    builder.invoiceId = invoiceId;
    builder.invoiceLineItemId = invoiceLineItemId;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    return builder;
  }

  /** Builder of {@link CustomerCreditTransaction}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String customerId;
    private @Nullable String creditBalanceId;
    private @Nullable Currency currency;
    private @Nullable Long amount;
    private @Nullable CustomerCreditTransactionType type;
    private @Nullable CustomerCreditReason reason;
    private @Nullable String subscriptionChangeId;
    private @Nullable String invoiceId;
    private @Nullable String invoiceLineItemId;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;

    private Builder() {}

    /**
     * Sets {@code id}: transaction id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code customerId}: customer the transaction belongs to.
     *
     * @param customerId the value
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code creditBalanceId}: balance the transaction moved.
     *
     * @param creditBalanceId the value
     * @return this builder
     */
    public Builder creditBalanceId(@Nullable String creditBalanceId) {
      this.creditBalanceId = creditBalanceId;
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
     * Sets {@code amount}: amount in minor units: positive for {@code ISSUE}, negative for {@code
     * APPLY}, either sign for {@code ADJUST}. The API sends it as an integer string.
     *
     * @param amount the value
     * @return this builder
     */
    public Builder amount(long amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Sets {@code type}: what the transaction did.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable CustomerCreditTransactionType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code reason}: why the credit was issued or adjusted.
     *
     * @param reason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reason(@Nullable CustomerCreditReason reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Sets {@code subscriptionChangeId}: subscription change the credit came from.
     *
     * @param subscriptionChangeId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionChangeId(@Nullable String subscriptionChangeId) {
      this.subscriptionChangeId = subscriptionChangeId;
      return this;
    }

    /**
     * Sets {@code invoiceId}: invoice the credit was applied to.
     *
     * @param invoiceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder invoiceId(@Nullable String invoiceId) {
      this.invoiceId = invoiceId;
      return this;
    }

    /**
     * Sets {@code invoiceLineItemId}: invoice line that carries the applied credit.
     *
     * @param invoiceLineItemId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder invoiceLineItemId(@Nullable String invoiceLineItemId) {
      this.invoiceLineItemId = invoiceLineItemId;
      return this;
    }

    /**
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the transaction was made, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Builds the {@link CustomerCreditTransaction}.
     *
     * @return a new {@link CustomerCreditTransaction}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CustomerCreditTransaction build() {
      return new CustomerCreditTransaction(
          Models.required(id, "id"),
          Models.required(customerId, "customerId"),
          Models.required(creditBalanceId, "creditBalanceId"),
          Models.required(currency, "currency"),
          Models.required(amount, "amount"),
          Models.required(type, "type"),
          reason,
          subscriptionChangeId,
          invoiceId,
          invoiceLineItemId,
          metadata,
          Models.required(createdAt, "createdAt"));
    }
  }
}
