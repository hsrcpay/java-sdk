package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A custom field the hosted checkout of a link asks for.
 *
 * @param id Field id.
 * @param paymentLinkId The payment link.
 * @param key Key of the value.
 * @param label Label shown to the payer.
 * @param type Input type.
 * @param required Whether the payer must fill it in.
 * @param placeholder Placeholder text.
 * @param displayOrder Position in the form.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentLinkCustomField(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "payment_link_id", required = true) String paymentLinkId,
    @JsonProperty(value = "key", required = true) String key,
    @JsonProperty(value = "label", required = true) String label,
    @JsonProperty(value = "type", required = true) CustomFieldType type,
    @JsonProperty(value = "required", required = true) boolean required,
    @JsonProperty("placeholder") @Nullable String placeholder,
    @JsonProperty("display_order") long displayOrder) {

  /**
   * Starts a {@link PaymentLinkCustomField}.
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
    builder.paymentLinkId = paymentLinkId;
    builder.key = key;
    builder.label = label;
    builder.type = type;
    builder.required = required;
    builder.placeholder = placeholder;
    builder.displayOrder = displayOrder;
    return builder;
  }

  /** Builder of {@link PaymentLinkCustomField}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String paymentLinkId;
    private @Nullable String key;
    private @Nullable String label;
    private @Nullable CustomFieldType type;
    private @Nullable Boolean required;
    private @Nullable String placeholder;
    private @Nullable Long displayOrder;

    private Builder() {}

    /**
     * Sets {@code id}: field id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code paymentLinkId}: the payment link.
     *
     * @param paymentLinkId the value
     * @return this builder
     */
    public Builder paymentLinkId(@Nullable String paymentLinkId) {
      this.paymentLinkId = paymentLinkId;
      return this;
    }

    /**
     * Sets {@code key}: key of the value.
     *
     * @param key the value
     * @return this builder
     */
    public Builder key(@Nullable String key) {
      this.key = key;
      return this;
    }

    /**
     * Sets {@code label}: label shown to the payer.
     *
     * @param label the value
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    /**
     * Sets {@code type}: input type.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable CustomFieldType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code required}: whether the payer must fill it in.
     *
     * @param required the value
     * @return this builder
     */
    public Builder required(boolean required) {
      this.required = required;
      return this;
    }

    /**
     * Sets {@code placeholder}: placeholder text.
     *
     * @param placeholder the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder placeholder(@Nullable String placeholder) {
      this.placeholder = placeholder;
      return this;
    }

    /**
     * Sets {@code displayOrder}: position in the form.
     *
     * @param displayOrder the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder displayOrder(@Nullable Long displayOrder) {
      this.displayOrder = displayOrder;
      return this;
    }

    /**
     * Builds the {@link PaymentLinkCustomField}.
     *
     * @return a new {@link PaymentLinkCustomField}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentLinkCustomField build() {
      return new PaymentLinkCustomField(
          Models.required(id, "id"),
          Models.required(paymentLinkId, "paymentLinkId"),
          Models.required(key, "key"),
          Models.required(label, "label"),
          Models.required(type, "type"),
          Models.required(required, "required"),
          placeholder,
          displayOrder == null ? 0L : displayOrder);
    }
  }
}
