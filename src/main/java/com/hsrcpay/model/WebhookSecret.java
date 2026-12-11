package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The raw signing secret of a webhook. Its {@code toString} output hides the secret.
 *
 * @param webhookId Webhook id.
 * @param secret The raw signing secret. Pass it to {@code Webhook.constructEvent} and {@code
 *     Webhook.verifySignature}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WebhookSecret(
    @JsonProperty(value = "webhook_id", required = true) String webhookId,
    @JsonProperty(value = "secret", required = true) String secret) {

  /** Masks the secret fields, so the value is safe to log. */
  @Override
  public String toString() {
    return "WebhookSecret["
        + "webhookId="
        + webhookId
        + ", "
        + "secret="
        + Models.mask(secret)
        + "]";
  }

  /**
   * Starts a {@link WebhookSecret}.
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
    builder.webhookId = webhookId;
    builder.secret = secret;
    return builder;
  }

  /** Builder of {@link WebhookSecret}. */
  public static final class Builder {
    private @Nullable String webhookId;
    private @Nullable String secret;

    private Builder() {}

    /**
     * Sets {@code webhookId}: webhook id.
     *
     * @param webhookId the value
     * @return this builder
     */
    public Builder webhookId(@Nullable String webhookId) {
      this.webhookId = webhookId;
      return this;
    }

    /**
     * Sets {@code secret}: the raw signing secret. Pass it to {@code Webhook.constructEvent} and
     * {@code Webhook.verifySignature}.
     *
     * @param secret the value
     * @return this builder
     */
    public Builder secret(@Nullable String secret) {
      this.secret = secret;
      return this;
    }

    /**
     * Builds the {@link WebhookSecret}.
     *
     * @return a new {@link WebhookSecret}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public WebhookSecret build() {
      return new WebhookSecret(
          Models.required(webhookId, "webhookId"), Models.required(secret, "secret"));
    }
  }
}
