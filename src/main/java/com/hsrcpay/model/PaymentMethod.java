package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A saved payment method. Holds tokenized metadata only, never a card number or CVV.
 *
 * @param id Payment method id.
 * @param accountId Account the method belongs to.
 * @param customerId Customer the method is attached to.
 * @param kind Kind of method. It decides the shape of {@code details}.
 * @param methodKey Stable method key, for example {@code card:visa}, {@code wallet:cash_app_pay} or
 *     {@code crypto:usdc@solana}.
 * @param displayBrand Brand to show, for example {@code visa}, {@code cash_app_pay} or {@code
 *     usdc}.
 * @param displaySuffix Suffix to show: the last 4 digits of a card, the end of a masked handle or
 *     of an address.
 * @param status Whether the method can be used.
 * @param isGuest Whether this is a guest method that cannot be attached to a customer.
 * @param country Country code.
 * @param details Kind specific fields, never secrets. Read them typed with {@code
 *     PaymentMethod.typedDetails()}.
 * @param savePreference Result of the last attempt to save the method for the customer.
 * @param fingerprint Fingerprint that identifies the same card or account across methods.
 * @param secondFingerprint Second fingerprint, computed another way.
 * @param metadata Your key-value data.
 * @param deleted Whether the method was deleted.
 * @param createdAt When the method was created, ISO 8601.
 * @param updatedAt When the method last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentMethod(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty("customer_id") @Nullable String customerId,
    @JsonProperty(value = "kind", required = true) MethodKind kind,
    @JsonProperty(value = "method_key", required = true) String methodKey,
    @JsonProperty("display_brand") @Nullable String displayBrand,
    @JsonProperty("display_suffix") @Nullable String displaySuffix,
    @JsonProperty(value = "status", required = true) PaymentMethodStatus status,
    @JsonProperty("is_guest") boolean isGuest,
    @JsonProperty("country") @Nullable String country,
    @JsonProperty("details") @Nullable JsonNode details,
    @JsonProperty("save_preference") @Nullable PaymentMethodSavePreference savePreference,
    @JsonProperty("fingerprint") @Nullable String fingerprint,
    @JsonProperty("second_fingerprint") @Nullable String secondFingerprint,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty("deleted") boolean deleted,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public PaymentMethod {
    metadata = Models.map(metadata);
  }

  /**
   * {@code details} read with the shape of {@code kind}. A kind or shape this version of the SDK
   * does not know comes back as {@link PaymentMethodDetails.Other}.
   *
   * @return the typed details
   */
  public PaymentMethodDetails typedDetails() {
    JsonNode json =
        details == null ? com.fasterxml.jackson.databind.node.NullNode.getInstance() : details;
    try {
      if (MethodKind.CARD.equals(kind)) {
        return new PaymentMethodDetails.Card(Models.read(json, CardDetails.class));
      } else if (MethodKind.WALLET.equals(kind)) {
        return new PaymentMethodDetails.Wallet(Models.read(json, WalletDetails.class));
      } else if (MethodKind.BANK_DEBIT.equals(kind)) {
        return new PaymentMethodDetails.BankDebit(Models.read(json, BankDebitDetails.class));
      } else if (MethodKind.BANK_TRANSFER.equals(kind)) {
        return new PaymentMethodDetails.BankTransfer(Models.read(json, BankTransferDetails.class));
      } else if (MethodKind.CRYPTO.equals(kind)) {
        return new PaymentMethodDetails.Crypto(Models.read(json, CryptoDetails.class));
      }
    } catch (IllegalArgumentException e) {
      // A shape this version cannot read: keep it as sent.
    }
    return new PaymentMethodDetails.Other(json);
  }

  /**
   * Starts a {@link PaymentMethod}.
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
    builder.kind = kind;
    builder.methodKey = methodKey;
    builder.displayBrand = displayBrand;
    builder.displaySuffix = displaySuffix;
    builder.status = status;
    builder.isGuest = isGuest;
    builder.country = country;
    builder.details = details;
    builder.savePreference = savePreference;
    builder.fingerprint = fingerprint;
    builder.secondFingerprint = secondFingerprint;
    builder.metadata = metadata;
    builder.deleted = deleted;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link PaymentMethod}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String customerId;
    private @Nullable MethodKind kind;
    private @Nullable String methodKey;
    private @Nullable String displayBrand;
    private @Nullable String displaySuffix;
    private @Nullable PaymentMethodStatus status;
    private @Nullable Boolean isGuest;
    private @Nullable String country;
    private @Nullable JsonNode details;
    private @Nullable PaymentMethodSavePreference savePreference;
    private @Nullable String fingerprint;
    private @Nullable String secondFingerprint;
    private @Nullable Map<String, Object> metadata;
    private @Nullable Boolean deleted;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: payment method id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the method belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code customerId}: customer the method is attached to.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code kind}: kind of method. It decides the shape of {@code details}.
     *
     * @param kind the value
     * @return this builder
     */
    public Builder kind(@Nullable MethodKind kind) {
      this.kind = kind;
      return this;
    }

    /**
     * Sets {@code methodKey}: stable method key, for example {@code card:visa}, {@code
     * wallet:cash_app_pay} or {@code crypto:usdc@solana}.
     *
     * @param methodKey the value
     * @return this builder
     */
    public Builder methodKey(@Nullable String methodKey) {
      this.methodKey = methodKey;
      return this;
    }

    /**
     * Sets {@code displayBrand}: brand to show, for example {@code visa}, {@code cash_app_pay} or
     * {@code usdc}.
     *
     * @param displayBrand the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder displayBrand(@Nullable String displayBrand) {
      this.displayBrand = displayBrand;
      return this;
    }

    /**
     * Sets {@code displaySuffix}: suffix to show: the last 4 digits of a card, the end of a masked
     * handle or of an address.
     *
     * @param displaySuffix the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder displaySuffix(@Nullable String displaySuffix) {
      this.displaySuffix = displaySuffix;
      return this;
    }

    /**
     * Sets {@code status}: whether the method can be used.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable PaymentMethodStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code isGuest}: whether this is a guest method that cannot be attached to a customer.
     *
     * @param isGuest the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder isGuest(@Nullable Boolean isGuest) {
      this.isGuest = isGuest;
      return this;
    }

    /**
     * Sets {@code country}: country code.
     *
     * @param country the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder country(@Nullable String country) {
      this.country = country;
      return this;
    }

    /**
     * Sets {@code details}: kind specific fields, never secrets. Read them typed with {@code
     * PaymentMethod.typedDetails()}.
     *
     * @param details the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder details(@Nullable JsonNode details) {
      this.details = details;
      return this;
    }

    /**
     * Sets {@code savePreference}: result of the last attempt to save the method for the customer.
     *
     * @param savePreference the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder savePreference(@Nullable PaymentMethodSavePreference savePreference) {
      this.savePreference = savePreference;
      return this;
    }

    /**
     * Sets {@code fingerprint}: fingerprint that identifies the same card or account across
     * methods.
     *
     * @param fingerprint the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder fingerprint(@Nullable String fingerprint) {
      this.fingerprint = fingerprint;
      return this;
    }

    /**
     * Sets {@code secondFingerprint}: second fingerprint, computed another way.
     *
     * @param secondFingerprint the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder secondFingerprint(@Nullable String secondFingerprint) {
      this.secondFingerprint = secondFingerprint;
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
     * Sets {@code deleted}: whether the method was deleted.
     *
     * @param deleted the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder deleted(@Nullable Boolean deleted) {
      this.deleted = deleted;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the method was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the method last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link PaymentMethod}.
     *
     * @return a new {@link PaymentMethod}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentMethod build() {
      return new PaymentMethod(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          customerId,
          Models.required(kind, "kind"),
          Models.required(methodKey, "methodKey"),
          displayBrand,
          displaySuffix,
          Models.required(status, "status"),
          isGuest == null ? false : isGuest,
          country,
          details,
          savePreference,
          fingerprint,
          secondFingerprint,
          metadata,
          deleted == null ? false : deleted,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
