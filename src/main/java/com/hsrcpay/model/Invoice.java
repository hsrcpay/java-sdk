package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A bill for a customer.
 *
 * @param id Invoice id.
 * @param accountId Account the invoice belongs to.
 * @param customerId The billed customer.
 * @param subscriptionId The subscription the invoice bills.
 * @param status Status of the invoice.
 * @param reason Why the invoice was created.
 * @param currency Currency of every amount.
 * @param subtotal Sum of the lines before tax, discounts and credit, in minor units.
 * @param taxAmount Tax in minor units.
 * @param discountAmount Discounts in minor units.
 * @param creditAmount Customer credit applied, in minor units.
 * @param total Total in minor units.
 * @param amountDue Amount to collect, in minor units.
 * @param amountPaid Amount paid, in minor units.
 * @param amountRemaining Amount still to pay, in minor units.
 * @param dueAt When the invoice is due, ISO 8601.
 * @param finalizedAt When the invoice was finalized, ISO 8601.
 * @param paidAt When the invoice was paid, ISO 8601.
 * @param voidedAt When the invoice was voided, ISO 8601.
 * @param expiredAt When the invoice expired, ISO 8601.
 * @param publicToken Token of the hosted invoice page.
 * @param hostedUrl URL of the hosted invoice page.
 * @param pdfUrl URL of the invoice PDF.
 * @param number Sequential invoice number, set at finalization.
 * @param description Description shown on the invoice.
 * @param collectionBehavior Per-invoice collection behavior; {@code null} falls back to the
 *     subscription, then the account settings.
 * @param overdueAt When the invoice became overdue, ISO 8601.
 * @param idempotencyKey Idempotency key the invoice was created with.
 * @param customerSnapshot Billed-to details of the customer, frozen at finalization ({@code id},
 *     {@code name}, {@code email}, {@code phone}, {@code country}, {@code external_reference},
 *     {@code addresses}). {@code null} on a draft.
 * @param metadata Metadata of the invoice.
 * @param createdAt When the invoice was created, ISO 8601.
 * @param updatedAt When the invoice last changed, ISO 8601.
 * @param lines Line items of the invoice.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Invoice(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "customer_id", required = true) String customerId,
    @JsonProperty("subscription_id") @Nullable String subscriptionId,
    @JsonProperty(value = "status", required = true) InvoiceStatus status,
    @JsonProperty(value = "reason", required = true) InvoiceReason reason,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty("subtotal") long subtotal,
    @JsonProperty("tax_amount") long taxAmount,
    @JsonProperty("discount_amount") long discountAmount,
    @JsonProperty("credit_amount") long creditAmount,
    @JsonProperty("total") long total,
    @JsonProperty("amount_due") long amountDue,
    @JsonProperty("amount_paid") long amountPaid,
    @JsonProperty("amount_remaining") long amountRemaining,
    @JsonProperty("due_at") @Nullable String dueAt,
    @JsonProperty("finalized_at") @Nullable String finalizedAt,
    @JsonProperty("paid_at") @Nullable String paidAt,
    @JsonProperty("voided_at") @Nullable String voidedAt,
    @JsonProperty("expired_at") @Nullable String expiredAt,
    @JsonProperty("public_token") @Nullable String publicToken,
    @JsonProperty("hosted_url") @Nullable String hostedUrl,
    @JsonProperty("pdf_url") @Nullable String pdfUrl,
    @JsonProperty("number") @Nullable String number,
    @JsonProperty("description") @Nullable String description,
    @JsonProperty("collection_behavior") @Nullable CollectionBehavior collectionBehavior,
    @JsonProperty("overdue_at") @Nullable String overdueAt,
    @JsonProperty("idempotency_key") @Nullable String idempotencyKey,
    @JsonProperty("customer_snapshot") @Nullable JsonNode customerSnapshot,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("lines") List<InvoiceLineItem> lines) {

  /** Copies collections so the record stays immutable. */
  public Invoice {
    metadata = Models.map(metadata);
    lines = Models.list(lines);
  }

  /**
   * Starts a {@link Invoice}.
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
    builder.subscriptionId = subscriptionId;
    builder.status = status;
    builder.reason = reason;
    builder.currency = currency;
    builder.subtotal = subtotal;
    builder.taxAmount = taxAmount;
    builder.discountAmount = discountAmount;
    builder.creditAmount = creditAmount;
    builder.total = total;
    builder.amountDue = amountDue;
    builder.amountPaid = amountPaid;
    builder.amountRemaining = amountRemaining;
    builder.dueAt = dueAt;
    builder.finalizedAt = finalizedAt;
    builder.paidAt = paidAt;
    builder.voidedAt = voidedAt;
    builder.expiredAt = expiredAt;
    builder.publicToken = publicToken;
    builder.hostedUrl = hostedUrl;
    builder.pdfUrl = pdfUrl;
    builder.number = number;
    builder.description = description;
    builder.collectionBehavior = collectionBehavior;
    builder.overdueAt = overdueAt;
    builder.idempotencyKey = idempotencyKey;
    builder.customerSnapshot = customerSnapshot;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.lines = lines;
    return builder;
  }

  /** Builder of {@link Invoice}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String customerId;
    private @Nullable String subscriptionId;
    private @Nullable InvoiceStatus status;
    private @Nullable InvoiceReason reason;
    private @Nullable Currency currency;
    private @Nullable Long subtotal;
    private @Nullable Long taxAmount;
    private @Nullable Long discountAmount;
    private @Nullable Long creditAmount;
    private @Nullable Long total;
    private @Nullable Long amountDue;
    private @Nullable Long amountPaid;
    private @Nullable Long amountRemaining;
    private @Nullable String dueAt;
    private @Nullable String finalizedAt;
    private @Nullable String paidAt;
    private @Nullable String voidedAt;
    private @Nullable String expiredAt;
    private @Nullable String publicToken;
    private @Nullable String hostedUrl;
    private @Nullable String pdfUrl;
    private @Nullable String number;
    private @Nullable String description;
    private @Nullable CollectionBehavior collectionBehavior;
    private @Nullable String overdueAt;
    private @Nullable String idempotencyKey;
    private @Nullable JsonNode customerSnapshot;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable List<InvoiceLineItem> lines;

    private Builder() {}

    /**
     * Sets {@code id}: invoice id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the invoice belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code customerId}: the billed customer.
     *
     * @param customerId the value
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code subscriptionId}: the subscription the invoice bills.
     *
     * @param subscriptionId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionId(@Nullable String subscriptionId) {
      this.subscriptionId = subscriptionId;
      return this;
    }

    /**
     * Sets {@code status}: status of the invoice.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable InvoiceStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code reason}: why the invoice was created.
     *
     * @param reason the value
     * @return this builder
     */
    public Builder reason(@Nullable InvoiceReason reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Sets {@code currency}: currency of every amount.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code subtotal}: sum of the lines before tax, discounts and credit, in minor units.
     *
     * @param subtotal the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subtotal(@Nullable Long subtotal) {
      this.subtotal = subtotal;
      return this;
    }

    /**
     * Sets {@code taxAmount}: tax in minor units.
     *
     * @param taxAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder taxAmount(@Nullable Long taxAmount) {
      this.taxAmount = taxAmount;
      return this;
    }

    /**
     * Sets {@code discountAmount}: discounts in minor units.
     *
     * @param discountAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder discountAmount(@Nullable Long discountAmount) {
      this.discountAmount = discountAmount;
      return this;
    }

    /**
     * Sets {@code creditAmount}: customer credit applied, in minor units.
     *
     * @param creditAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder creditAmount(@Nullable Long creditAmount) {
      this.creditAmount = creditAmount;
      return this;
    }

    /**
     * Sets {@code total}: total in minor units.
     *
     * @param total the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder total(@Nullable Long total) {
      this.total = total;
      return this;
    }

    /**
     * Sets {@code amountDue}: amount to collect, in minor units.
     *
     * @param amountDue the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amountDue(@Nullable Long amountDue) {
      this.amountDue = amountDue;
      return this;
    }

    /**
     * Sets {@code amountPaid}: amount paid, in minor units.
     *
     * @param amountPaid the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amountPaid(@Nullable Long amountPaid) {
      this.amountPaid = amountPaid;
      return this;
    }

    /**
     * Sets {@code amountRemaining}: amount still to pay, in minor units.
     *
     * @param amountRemaining the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amountRemaining(@Nullable Long amountRemaining) {
      this.amountRemaining = amountRemaining;
      return this;
    }

    /**
     * Sets {@code dueAt}: when the invoice is due, ISO 8601.
     *
     * @param dueAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder dueAt(@Nullable String dueAt) {
      this.dueAt = dueAt;
      return this;
    }

    /**
     * Sets {@code finalizedAt}: when the invoice was finalized, ISO 8601.
     *
     * @param finalizedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder finalizedAt(@Nullable String finalizedAt) {
      this.finalizedAt = finalizedAt;
      return this;
    }

    /**
     * Sets {@code paidAt}: when the invoice was paid, ISO 8601.
     *
     * @param paidAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paidAt(@Nullable String paidAt) {
      this.paidAt = paidAt;
      return this;
    }

    /**
     * Sets {@code voidedAt}: when the invoice was voided, ISO 8601.
     *
     * @param voidedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder voidedAt(@Nullable String voidedAt) {
      this.voidedAt = voidedAt;
      return this;
    }

    /**
     * Sets {@code expiredAt}: when the invoice expired, ISO 8601.
     *
     * @param expiredAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiredAt(@Nullable String expiredAt) {
      this.expiredAt = expiredAt;
      return this;
    }

    /**
     * Sets {@code publicToken}: token of the hosted invoice page.
     *
     * @param publicToken the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder publicToken(@Nullable String publicToken) {
      this.publicToken = publicToken;
      return this;
    }

    /**
     * Sets {@code hostedUrl}: URL of the hosted invoice page.
     *
     * @param hostedUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder hostedUrl(@Nullable String hostedUrl) {
      this.hostedUrl = hostedUrl;
      return this;
    }

    /**
     * Sets {@code pdfUrl}: URL of the invoice PDF.
     *
     * @param pdfUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder pdfUrl(@Nullable String pdfUrl) {
      this.pdfUrl = pdfUrl;
      return this;
    }

    /**
     * Sets {@code number}: sequential invoice number, set at finalization.
     *
     * @param number the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder number(@Nullable String number) {
      this.number = number;
      return this;
    }

    /**
     * Sets {@code description}: description shown on the invoice.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets {@code collectionBehavior}: per-invoice collection behavior; {@code null} falls back to
     * the subscription, then the account settings.
     *
     * @param collectionBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder collectionBehavior(@Nullable CollectionBehavior collectionBehavior) {
      this.collectionBehavior = collectionBehavior;
      return this;
    }

    /**
     * Sets {@code overdueAt}: when the invoice became overdue, ISO 8601.
     *
     * @param overdueAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder overdueAt(@Nullable String overdueAt) {
      this.overdueAt = overdueAt;
      return this;
    }

    /**
     * Sets {@code idempotencyKey}: idempotency key the invoice was created with.
     *
     * @param idempotencyKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder idempotencyKey(@Nullable String idempotencyKey) {
      this.idempotencyKey = idempotencyKey;
      return this;
    }

    /**
     * Sets {@code customerSnapshot}: billed-to details of the customer, frozen at finalization
     * ({@code id}, {@code name}, {@code email}, {@code phone}, {@code country}, {@code
     * external_reference}, {@code addresses}). {@code null} on a draft.
     *
     * @param customerSnapshot the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerSnapshot(@Nullable JsonNode customerSnapshot) {
      this.customerSnapshot = customerSnapshot;
      return this;
    }

    /**
     * Sets {@code metadata}: metadata of the invoice.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the invoice was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the invoice last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code lines}: line items of the invoice.
     *
     * @param lines the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lines(@Nullable List<InvoiceLineItem> lines) {
      this.lines = lines;
      return this;
    }

    /**
     * Builds the {@link Invoice}.
     *
     * @return a new {@link Invoice}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Invoice build() {
      return new Invoice(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(customerId, "customerId"),
          subscriptionId,
          Models.required(status, "status"),
          Models.required(reason, "reason"),
          Models.required(currency, "currency"),
          subtotal == null ? 0L : subtotal,
          taxAmount == null ? 0L : taxAmount,
          discountAmount == null ? 0L : discountAmount,
          creditAmount == null ? 0L : creditAmount,
          total == null ? 0L : total,
          amountDue == null ? 0L : amountDue,
          amountPaid == null ? 0L : amountPaid,
          amountRemaining == null ? 0L : amountRemaining,
          dueAt,
          finalizedAt,
          paidAt,
          voidedAt,
          expiredAt,
          publicToken,
          hostedUrl,
          pdfUrl,
          number,
          description,
          collectionBehavior,
          overdueAt,
          idempotencyKey,
          customerSnapshot,
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          lines);
    }
  }
}
