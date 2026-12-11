package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A reusable link to the hosted checkout. Amounts are in minor units.
 *
 * @param id Payment link id.
 * @param accountId Owning account.
 * @param name Name.
 * @param status Lifecycle of the link.
 * @param currency Currency of the amounts.
 * @param amountMode Where the amount comes from.
 * @param fixedAmount Amount of a {@code FIXED} link.
 * @param customerInputMin Lowest amount the payer may enter.
 * @param customerInputMax Highest amount the payer may enter.
 * @param customerInputPreset Amount suggested to the payer.
 * @param collectAddress Which addresses are asked for.
 * @param collectPhone Whether the payer's phone is asked for.
 * @param afterCompletionType What the payer sees after paying.
 * @param afterCompletionUrl Redirect target for {@code REDIRECT}.
 * @param afterCompletionMessage Message for {@code MESSAGE}.
 * @param expiresAt Until when the link can be opened, ISO 8601.
 * @param metadata Free-form metadata.
 * @param createdAt When the link was created, ISO 8601.
 * @param updatedAt When the link last changed, ISO 8601.
 * @param lineItems Line items, where the API loads them.
 * @param customFields Custom fields, where the API loads them.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentLink(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "name", required = true) String name,
    @JsonProperty(value = "status", required = true) PaymentLinkStatus status,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "amount_mode", required = true) AmountMode amountMode,
    @JsonProperty("fixed_amount") @Nullable Long fixedAmount,
    @JsonProperty("customer_input_min") @Nullable Long customerInputMin,
    @JsonProperty("customer_input_max") @Nullable Long customerInputMax,
    @JsonProperty("customer_input_preset") @Nullable Long customerInputPreset,
    @JsonProperty(value = "collect_address", required = true) CollectAddress collectAddress,
    @JsonProperty(value = "collect_phone", required = true) boolean collectPhone,
    @JsonProperty(value = "after_completion_type", required = true)
        AfterCompletionType afterCompletionType,
    @JsonProperty("after_completion_url") @Nullable String afterCompletionUrl,
    @JsonProperty("after_completion_message") @Nullable String afterCompletionMessage,
    @JsonProperty("expires_at") @Nullable String expiresAt,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("line_items") List<PaymentLinkLineItem> lineItems,
    @JsonProperty("custom_fields") List<PaymentLinkCustomField> customFields) {

  /** Copies collections so the record stays immutable. */
  public PaymentLink {
    metadata = Models.map(metadata);
    lineItems = Models.list(lineItems);
    customFields = Models.list(customFields);
  }

  /**
   * Starts a {@link PaymentLink}.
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
    builder.name = name;
    builder.status = status;
    builder.currency = currency;
    builder.amountMode = amountMode;
    builder.fixedAmount = fixedAmount;
    builder.customerInputMin = customerInputMin;
    builder.customerInputMax = customerInputMax;
    builder.customerInputPreset = customerInputPreset;
    builder.collectAddress = collectAddress;
    builder.collectPhone = collectPhone;
    builder.afterCompletionType = afterCompletionType;
    builder.afterCompletionUrl = afterCompletionUrl;
    builder.afterCompletionMessage = afterCompletionMessage;
    builder.expiresAt = expiresAt;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.lineItems = lineItems;
    builder.customFields = customFields;
    return builder;
  }

  /** Builder of {@link PaymentLink}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String name;
    private @Nullable PaymentLinkStatus status;
    private @Nullable Currency currency;
    private @Nullable AmountMode amountMode;
    private @Nullable Long fixedAmount;
    private @Nullable Long customerInputMin;
    private @Nullable Long customerInputMax;
    private @Nullable Long customerInputPreset;
    private @Nullable CollectAddress collectAddress;
    private @Nullable Boolean collectPhone;
    private @Nullable AfterCompletionType afterCompletionType;
    private @Nullable String afterCompletionUrl;
    private @Nullable String afterCompletionMessage;
    private @Nullable String expiresAt;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable List<PaymentLinkLineItem> lineItems;
    private @Nullable List<PaymentLinkCustomField> customFields;

    private Builder() {}

    /**
     * Sets {@code id}: payment link id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: owning account.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code name}: name.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets {@code status}: lifecycle of the link.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable PaymentLinkStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code currency}: currency of the amounts.
     *
     * @param currency the value
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      this.currency = currency;
      return this;
    }

    /**
     * Sets {@code amountMode}: where the amount comes from.
     *
     * @param amountMode the value
     * @return this builder
     */
    public Builder amountMode(@Nullable AmountMode amountMode) {
      this.amountMode = amountMode;
      return this;
    }

    /**
     * Sets {@code fixedAmount}: amount of a {@code FIXED} link.
     *
     * @param fixedAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder fixedAmount(@Nullable Long fixedAmount) {
      this.fixedAmount = fixedAmount;
      return this;
    }

    /**
     * Sets {@code customerInputMin}: lowest amount the payer may enter.
     *
     * @param customerInputMin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerInputMin(@Nullable Long customerInputMin) {
      this.customerInputMin = customerInputMin;
      return this;
    }

    /**
     * Sets {@code customerInputMax}: highest amount the payer may enter.
     *
     * @param customerInputMax the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerInputMax(@Nullable Long customerInputMax) {
      this.customerInputMax = customerInputMax;
      return this;
    }

    /**
     * Sets {@code customerInputPreset}: amount suggested to the payer.
     *
     * @param customerInputPreset the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerInputPreset(@Nullable Long customerInputPreset) {
      this.customerInputPreset = customerInputPreset;
      return this;
    }

    /**
     * Sets {@code collectAddress}: which addresses are asked for.
     *
     * @param collectAddress the value
     * @return this builder
     */
    public Builder collectAddress(@Nullable CollectAddress collectAddress) {
      this.collectAddress = collectAddress;
      return this;
    }

    /**
     * Sets {@code collectPhone}: whether the payer's phone is asked for.
     *
     * @param collectPhone the value
     * @return this builder
     */
    public Builder collectPhone(boolean collectPhone) {
      this.collectPhone = collectPhone;
      return this;
    }

    /**
     * Sets {@code afterCompletionType}: what the payer sees after paying.
     *
     * @param afterCompletionType the value
     * @return this builder
     */
    public Builder afterCompletionType(@Nullable AfterCompletionType afterCompletionType) {
      this.afterCompletionType = afterCompletionType;
      return this;
    }

    /**
     * Sets {@code afterCompletionUrl}: redirect target for {@code REDIRECT}.
     *
     * @param afterCompletionUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder afterCompletionUrl(@Nullable String afterCompletionUrl) {
      this.afterCompletionUrl = afterCompletionUrl;
      return this;
    }

    /**
     * Sets {@code afterCompletionMessage}: message for {@code MESSAGE}.
     *
     * @param afterCompletionMessage the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder afterCompletionMessage(@Nullable String afterCompletionMessage) {
      this.afterCompletionMessage = afterCompletionMessage;
      return this;
    }

    /**
     * Sets {@code expiresAt}: until when the link can be opened, ISO 8601.
     *
     * @param expiresAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      this.expiresAt = expiresAt;
      return this;
    }

    /**
     * Sets {@code metadata}: free-form metadata.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the link was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the link last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Sets {@code lineItems}: line items, where the API loads them.
     *
     * @param lineItems the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lineItems(@Nullable List<PaymentLinkLineItem> lineItems) {
      this.lineItems = lineItems;
      return this;
    }

    /**
     * Sets {@code customFields}: custom fields, where the API loads them.
     *
     * @param customFields the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customFields(@Nullable List<PaymentLinkCustomField> customFields) {
      this.customFields = customFields;
      return this;
    }

    /**
     * Builds the {@link PaymentLink}.
     *
     * @return a new {@link PaymentLink}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentLink build() {
      return new PaymentLink(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(name, "name"),
          Models.required(status, "status"),
          Models.required(currency, "currency"),
          Models.required(amountMode, "amountMode"),
          fixedAmount,
          customerInputMin,
          customerInputMax,
          customerInputPreset,
          Models.required(collectAddress, "collectAddress"),
          Models.required(collectPhone, "collectPhone"),
          Models.required(afterCompletionType, "afterCompletionType"),
          afterCompletionUrl,
          afterCompletionMessage,
          expiresAt,
          metadata,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          lineItems,
          customFields);
    }
  }
}
