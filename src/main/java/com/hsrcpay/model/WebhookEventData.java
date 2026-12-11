package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The payload of an event.
 *
 * @param object The resource as it was when the event happened. Its {@code object} field names the
 *     type ({@code payment}, {@code charge}, {@code checkout_session}, {@code refund}, {@code
 *     payment_method}). Amounts in it are decimal strings of minor units.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WebhookEventData(@JsonProperty(value = "object", required = true) JsonNode object) {

  /**
   * Starts a {@link WebhookEventData}.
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
    builder.object = object;
    return builder;
  }

  /** Builder of {@link WebhookEventData}. */
  public static final class Builder {
    private @Nullable JsonNode object;

    private Builder() {}

    /**
     * Sets {@code object}: the resource as it was when the event happened. Its {@code object} field
     * names the type ({@code payment}, {@code charge}, {@code checkout_session}, {@code refund},
     * {@code payment_method}). Amounts in it are decimal strings of minor units.
     *
     * @param object the value
     * @return this builder
     */
    public Builder object(@Nullable JsonNode object) {
      this.object = object;
      return this;
    }

    /**
     * Builds the {@link WebhookEventData}.
     *
     * @return a new {@link WebhookEventData}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public WebhookEventData build() {
      return new WebhookEventData(Models.required(object, "object"));
    }
  }
}
