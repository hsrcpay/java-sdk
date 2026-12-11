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
 * A hosted checkout session. Amounts are in minor units.
 *
 * @param id Session id.
 * @param accountId Owning account.
 * @param paymentLinkId The payment link the session was opened from.
 * @param businessLogoUrl Logo shown on the hosted page.
 * @param businessName Business name shown on the hosted page.
 * @param status Lifecycle of the session.
 * @param currency Currency of the amounts.
 * @param token Public token of the hosted checkout; the payer's page uses it with a publishable
 *     key.
 * @param amountMode Where the amount comes from.
 * @param fixedAmount Amount of a {@code FIXED} session.
 * @param customerInputMin Lowest amount the payer may enter.
 * @param customerInputMax Highest amount the payer may enter.
 * @param customerInputPreset Amount suggested to the payer.
 * @param customerEnteredAmount Amount the payer entered.
 * @param finalAmount Amount to be paid.
 * @param collectAddress Which addresses are asked for.
 * @param collectName Whether the payer's name is asked for.
 * @param collectPhone Whether the payer's phone is asked for.
 * @param afterCompletionType What the payer sees after paying.
 * @param afterCompletionUrl Redirect target for {@code REDIRECT}.
 * @param afterCompletionMessage Message for {@code MESSAGE}.
 * @param customFieldsSchema Custom fields the hosted page asks for.
 * @param customFieldsValues Values the payer entered, by field key (texts, numbers or booleans).
 * @param payerName Payer name.
 * @param payerEmail Payer email.
 * @param payerPhone Payer phone.
 * @param payerIpAddress Payer IP address.
 * @param payerUserAgent Payer browser user agent.
 * @param payerLocale Payer locale.
 * @param billingAddress Billing address the payer gave.
 * @param shippingAddress Shipping address the payer gave.
 * @param customerId The customer of the session.
 * @param paymentId The payment created by {@code prepare}.
 * @param expiresAt When the session expires, ISO 8601.
 * @param completedAt When the session completed, ISO 8601.
 * @param cancelledAt When the session was cancelled, ISO 8601.
 * @param createdAt When the session was created, ISO 8601.
 * @param updatedAt When the session last changed, ISO 8601.
 * @param metadata Free-form metadata.
 * @param lineItems Line items, where the API loads them.
 * @param sandboxMode Whether the session lives in the sandbox.
 * @param paymentMethodTypes Hosted checkout reads only: method kinds the account can take for this
 *     session, in the order card, wallet, bank_debit, bank_transfer, crypto. Absent when the lookup
 *     failed.
 * @param paymentMethods Hosted checkout reads only: the payment methods available, each once.
 * @param payment Hosted checkout reads only: the current payment of the session; null before {@code
 *     prepare}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CheckoutSession(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty("payment_link_id") @Nullable String paymentLinkId,
    @JsonProperty("business_logo_url") @Nullable String businessLogoUrl,
    @JsonProperty("business_name") @Nullable String businessName,
    @JsonProperty(value = "status", required = true) CheckoutSessionStatus status,
    @JsonProperty(value = "currency", required = true) Currency currency,
    @JsonProperty(value = "token", required = true) String token,
    @JsonProperty(value = "amount_mode", required = true) AmountMode amountMode,
    @JsonProperty("fixed_amount") @Nullable Long fixedAmount,
    @JsonProperty("customer_input_min") @Nullable Long customerInputMin,
    @JsonProperty("customer_input_max") @Nullable Long customerInputMax,
    @JsonProperty("customer_input_preset") @Nullable Long customerInputPreset,
    @JsonProperty("customer_entered_amount") @Nullable Long customerEnteredAmount,
    @JsonProperty("final_amount") @Nullable Long finalAmount,
    @JsonProperty(value = "collect_address", required = true) CollectAddress collectAddress,
    @JsonProperty(value = "collect_name", required = true) boolean collectName,
    @JsonProperty(value = "collect_phone", required = true) boolean collectPhone,
    @JsonProperty(value = "after_completion_type", required = true)
        AfterCompletionType afterCompletionType,
    @JsonProperty("after_completion_url") @Nullable String afterCompletionUrl,
    @JsonProperty("after_completion_message") @Nullable String afterCompletionMessage,
    @JsonProperty("custom_fields_schema") List<CustomFieldSnapshot> customFieldsSchema,
    @JsonProperty("custom_fields_values") Map<String, JsonNode> customFieldsValues,
    @JsonProperty("payer_name") @Nullable String payerName,
    @JsonProperty("payer_email") @Nullable String payerEmail,
    @JsonProperty("payer_phone") @Nullable String payerPhone,
    @JsonProperty("payer_ip_address") @Nullable String payerIpAddress,
    @JsonProperty("payer_user_agent") @Nullable String payerUserAgent,
    @JsonProperty("payer_locale") @Nullable String payerLocale,
    @JsonProperty("billing_address") Map<String, JsonNode> billingAddress,
    @JsonProperty("shipping_address") Map<String, JsonNode> shippingAddress,
    @JsonProperty("customer_id") @Nullable String customerId,
    @JsonProperty("payment_id") @Nullable String paymentId,
    @JsonProperty("expires_at") @Nullable String expiresAt,
    @JsonProperty("completed_at") @Nullable String completedAt,
    @JsonProperty("cancelled_at") @Nullable String cancelledAt,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt,
    @JsonProperty("metadata") Map<String, Object> metadata,
    @JsonProperty("line_items") List<CheckoutSessionLineItem> lineItems,
    @JsonProperty("sandbox_mode") @Nullable Boolean sandboxMode,
    @JsonProperty("payment_method_types") List<String> paymentMethodTypes,
    @JsonProperty("payment_methods") List<AvailableMethod> paymentMethods,
    @JsonProperty("payment") @Nullable CheckoutSessionPayment payment) {

  /** Copies collections so the record stays immutable. */
  public CheckoutSession {
    customFieldsSchema = Models.list(customFieldsSchema);
    customFieldsValues = Models.map(customFieldsValues);
    billingAddress = Models.map(billingAddress);
    shippingAddress = Models.map(shippingAddress);
    metadata = Models.map(metadata);
    lineItems = Models.list(lineItems);
    paymentMethodTypes = Models.list(paymentMethodTypes);
    paymentMethods = Models.list(paymentMethods);
  }

  /**
   * Starts a {@link CheckoutSession}.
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
    builder.paymentLinkId = paymentLinkId;
    builder.businessLogoUrl = businessLogoUrl;
    builder.businessName = businessName;
    builder.status = status;
    builder.currency = currency;
    builder.token = token;
    builder.amountMode = amountMode;
    builder.fixedAmount = fixedAmount;
    builder.customerInputMin = customerInputMin;
    builder.customerInputMax = customerInputMax;
    builder.customerInputPreset = customerInputPreset;
    builder.customerEnteredAmount = customerEnteredAmount;
    builder.finalAmount = finalAmount;
    builder.collectAddress = collectAddress;
    builder.collectName = collectName;
    builder.collectPhone = collectPhone;
    builder.afterCompletionType = afterCompletionType;
    builder.afterCompletionUrl = afterCompletionUrl;
    builder.afterCompletionMessage = afterCompletionMessage;
    builder.customFieldsSchema = customFieldsSchema;
    builder.customFieldsValues = customFieldsValues;
    builder.payerName = payerName;
    builder.payerEmail = payerEmail;
    builder.payerPhone = payerPhone;
    builder.payerIpAddress = payerIpAddress;
    builder.payerUserAgent = payerUserAgent;
    builder.payerLocale = payerLocale;
    builder.billingAddress = billingAddress;
    builder.shippingAddress = shippingAddress;
    builder.customerId = customerId;
    builder.paymentId = paymentId;
    builder.expiresAt = expiresAt;
    builder.completedAt = completedAt;
    builder.cancelledAt = cancelledAt;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    builder.metadata = metadata;
    builder.lineItems = lineItems;
    builder.sandboxMode = sandboxMode;
    builder.paymentMethodTypes = paymentMethodTypes;
    builder.paymentMethods = paymentMethods;
    builder.payment = payment;
    return builder;
  }

  /** Builder of {@link CheckoutSession}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String paymentLinkId;
    private @Nullable String businessLogoUrl;
    private @Nullable String businessName;
    private @Nullable CheckoutSessionStatus status;
    private @Nullable Currency currency;
    private @Nullable String token;
    private @Nullable AmountMode amountMode;
    private @Nullable Long fixedAmount;
    private @Nullable Long customerInputMin;
    private @Nullable Long customerInputMax;
    private @Nullable Long customerInputPreset;
    private @Nullable Long customerEnteredAmount;
    private @Nullable Long finalAmount;
    private @Nullable CollectAddress collectAddress;
    private @Nullable Boolean collectName;
    private @Nullable Boolean collectPhone;
    private @Nullable AfterCompletionType afterCompletionType;
    private @Nullable String afterCompletionUrl;
    private @Nullable String afterCompletionMessage;
    private @Nullable List<CustomFieldSnapshot> customFieldsSchema;
    private @Nullable Map<String, JsonNode> customFieldsValues;
    private @Nullable String payerName;
    private @Nullable String payerEmail;
    private @Nullable String payerPhone;
    private @Nullable String payerIpAddress;
    private @Nullable String payerUserAgent;
    private @Nullable String payerLocale;
    private @Nullable Map<String, JsonNode> billingAddress;
    private @Nullable Map<String, JsonNode> shippingAddress;
    private @Nullable String customerId;
    private @Nullable String paymentId;
    private @Nullable String expiresAt;
    private @Nullable String completedAt;
    private @Nullable String cancelledAt;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;
    private @Nullable Map<String, Object> metadata;
    private @Nullable List<CheckoutSessionLineItem> lineItems;
    private @Nullable Boolean sandboxMode;
    private @Nullable List<String> paymentMethodTypes;
    private @Nullable List<AvailableMethod> paymentMethods;
    private @Nullable CheckoutSessionPayment payment;

    private Builder() {}

    /**
     * Sets {@code id}: session id.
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
     * Sets {@code paymentLinkId}: the payment link the session was opened from.
     *
     * @param paymentLinkId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentLinkId(@Nullable String paymentLinkId) {
      this.paymentLinkId = paymentLinkId;
      return this;
    }

    /**
     * Sets {@code businessLogoUrl}: logo shown on the hosted page.
     *
     * @param businessLogoUrl the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder businessLogoUrl(@Nullable String businessLogoUrl) {
      this.businessLogoUrl = businessLogoUrl;
      return this;
    }

    /**
     * Sets {@code businessName}: business name shown on the hosted page.
     *
     * @param businessName the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder businessName(@Nullable String businessName) {
      this.businessName = businessName;
      return this;
    }

    /**
     * Sets {@code status}: lifecycle of the session.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable CheckoutSessionStatus status) {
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
     * Sets {@code token}: public token of the hosted checkout; the payer's page uses it with a
     * publishable key.
     *
     * @param token the value
     * @return this builder
     */
    public Builder token(@Nullable String token) {
      this.token = token;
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
     * Sets {@code fixedAmount}: amount of a {@code FIXED} session.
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
     * Sets {@code customerEnteredAmount}: amount the payer entered.
     *
     * @param customerEnteredAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerEnteredAmount(@Nullable Long customerEnteredAmount) {
      this.customerEnteredAmount = customerEnteredAmount;
      return this;
    }

    /**
     * Sets {@code finalAmount}: amount to be paid.
     *
     * @param finalAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder finalAmount(@Nullable Long finalAmount) {
      this.finalAmount = finalAmount;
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
     * Sets {@code collectName}: whether the payer's name is asked for.
     *
     * @param collectName the value
     * @return this builder
     */
    public Builder collectName(boolean collectName) {
      this.collectName = collectName;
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
     * Sets {@code customFieldsSchema}: custom fields the hosted page asks for.
     *
     * @param customFieldsSchema the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customFieldsSchema(@Nullable List<CustomFieldSnapshot> customFieldsSchema) {
      this.customFieldsSchema = customFieldsSchema;
      return this;
    }

    /**
     * Sets {@code customFieldsValues}: values the payer entered, by field key (texts, numbers or
     * booleans).
     *
     * @param customFieldsValues the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customFieldsValues(@Nullable Map<String, JsonNode> customFieldsValues) {
      this.customFieldsValues = customFieldsValues;
      return this;
    }

    /**
     * Sets {@code payerName}: payer name.
     *
     * @param payerName the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerName(@Nullable String payerName) {
      this.payerName = payerName;
      return this;
    }

    /**
     * Sets {@code payerEmail}: payer email.
     *
     * @param payerEmail the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerEmail(@Nullable String payerEmail) {
      this.payerEmail = payerEmail;
      return this;
    }

    /**
     * Sets {@code payerPhone}: payer phone.
     *
     * @param payerPhone the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerPhone(@Nullable String payerPhone) {
      this.payerPhone = payerPhone;
      return this;
    }

    /**
     * Sets {@code payerIpAddress}: payer IP address.
     *
     * @param payerIpAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerIpAddress(@Nullable String payerIpAddress) {
      this.payerIpAddress = payerIpAddress;
      return this;
    }

    /**
     * Sets {@code payerUserAgent}: payer browser user agent.
     *
     * @param payerUserAgent the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerUserAgent(@Nullable String payerUserAgent) {
      this.payerUserAgent = payerUserAgent;
      return this;
    }

    /**
     * Sets {@code payerLocale}: payer locale.
     *
     * @param payerLocale the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payerLocale(@Nullable String payerLocale) {
      this.payerLocale = payerLocale;
      return this;
    }

    /**
     * Sets {@code billingAddress}: billing address the payer gave.
     *
     * @param billingAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder billingAddress(@Nullable Map<String, JsonNode> billingAddress) {
      this.billingAddress = billingAddress;
      return this;
    }

    /**
     * Sets {@code shippingAddress}: shipping address the payer gave.
     *
     * @param shippingAddress the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder shippingAddress(@Nullable Map<String, JsonNode> shippingAddress) {
      this.shippingAddress = shippingAddress;
      return this;
    }

    /**
     * Sets {@code customerId}: the customer of the session.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code paymentId}: the payment created by {@code prepare}.
     *
     * @param paymentId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentId(@Nullable String paymentId) {
      this.paymentId = paymentId;
      return this;
    }

    /**
     * Sets {@code expiresAt}: when the session expires, ISO 8601.
     *
     * @param expiresAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      this.expiresAt = expiresAt;
      return this;
    }

    /**
     * Sets {@code completedAt}: when the session completed, ISO 8601.
     *
     * @param completedAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder completedAt(@Nullable String completedAt) {
      this.completedAt = completedAt;
      return this;
    }

    /**
     * Sets {@code cancelledAt}: when the session was cancelled, ISO 8601.
     *
     * @param cancelledAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cancelledAt(@Nullable String cancelledAt) {
      this.cancelledAt = cancelledAt;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the session was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the session last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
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
     * Sets {@code lineItems}: line items, where the API loads them.
     *
     * @param lineItems the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lineItems(@Nullable List<CheckoutSessionLineItem> lineItems) {
      this.lineItems = lineItems;
      return this;
    }

    /**
     * Sets {@code sandboxMode}: whether the session lives in the sandbox.
     *
     * @param sandboxMode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder sandboxMode(@Nullable Boolean sandboxMode) {
      this.sandboxMode = sandboxMode;
      return this;
    }

    /**
     * Sets {@code paymentMethodTypes}: hosted checkout reads only: method kinds the account can
     * take for this session, in the order card, wallet, bank_debit, bank_transfer, crypto. Absent
     * when the lookup failed.
     *
     * @param paymentMethodTypes the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentMethodTypes(@Nullable List<String> paymentMethodTypes) {
      this.paymentMethodTypes = paymentMethodTypes;
      return this;
    }

    /**
     * Sets {@code paymentMethods}: hosted checkout reads only: the payment methods available, each
     * once.
     *
     * @param paymentMethods the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentMethods(@Nullable List<AvailableMethod> paymentMethods) {
      this.paymentMethods = paymentMethods;
      return this;
    }

    /**
     * Sets {@code payment}: hosted checkout reads only: the current payment of the session; null
     * before {@code prepare}.
     *
     * @param payment the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder payment(@Nullable CheckoutSessionPayment payment) {
      this.payment = payment;
      return this;
    }

    /**
     * Builds the {@link CheckoutSession}.
     *
     * @return a new {@link CheckoutSession}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CheckoutSession build() {
      return new CheckoutSession(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          paymentLinkId,
          businessLogoUrl,
          businessName,
          Models.required(status, "status"),
          Models.required(currency, "currency"),
          Models.required(token, "token"),
          Models.required(amountMode, "amountMode"),
          fixedAmount,
          customerInputMin,
          customerInputMax,
          customerInputPreset,
          customerEnteredAmount,
          finalAmount,
          Models.required(collectAddress, "collectAddress"),
          Models.required(collectName, "collectName"),
          Models.required(collectPhone, "collectPhone"),
          Models.required(afterCompletionType, "afterCompletionType"),
          afterCompletionUrl,
          afterCompletionMessage,
          customFieldsSchema,
          customFieldsValues,
          payerName,
          payerEmail,
          payerPhone,
          payerIpAddress,
          payerUserAgent,
          payerLocale,
          billingAddress,
          shippingAddress,
          customerId,
          paymentId,
          expiresAt,
          completedAt,
          cancelledAt,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"),
          metadata,
          lineItems,
          sandboxMode,
          paymentMethodTypes,
          paymentMethods,
          payment);
    }
  }
}
