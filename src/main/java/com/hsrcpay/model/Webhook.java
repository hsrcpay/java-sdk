package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A webhook endpoint of an account.
 *
 * @param id Webhook id.
 * @param accountId Account the webhook belongs to.
 * @param endpoint HTTPS URL that receives the signed deliveries.
 * @param enabledEvents Event types delivered to the endpoint.
 * @param secret The signing secret, masked: only its first and last few characters are shown. Read
 *     the raw value with {@code webhooks().secret(...)}.
 * @param createdAt When the webhook was created, ISO 8601.
 * @param updatedAt When the webhook last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Webhook(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "endpoint", required = true) String endpoint,
    @JsonProperty("enabled_events") List<String> enabledEvents,
    @JsonProperty(value = "secret", required = true) String secret,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /** Copies collections so the record stays immutable. */
  public Webhook {
    enabledEvents = Models.list(enabledEvents);
  }

  /**
   * Starts a {@link Webhook}.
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
    builder.endpoint = endpoint;
    builder.enabledEvents = enabledEvents;
    builder.secret = secret;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Webhook}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String endpoint;
    private @Nullable List<String> enabledEvents;
    private @Nullable String secret;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: webhook id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the webhook belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code endpoint}: HTTPS URL that receives the signed deliveries.
     *
     * @param endpoint the value
     * @return this builder
     */
    public Builder endpoint(@Nullable String endpoint) {
      this.endpoint = endpoint;
      return this;
    }

    /**
     * Sets {@code enabledEvents}: event types delivered to the endpoint.
     *
     * @param enabledEvents the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder enabledEvents(@Nullable List<String> enabledEvents) {
      this.enabledEvents = enabledEvents;
      return this;
    }

    /**
     * Sets {@code secret}: the signing secret, masked: only its first and last few characters are
     * shown. Read the raw value with {@code webhooks().secret(...)}.
     *
     * @param secret the value
     * @return this builder
     */
    public Builder secret(@Nullable String secret) {
      this.secret = secret;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the webhook was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the webhook last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Webhook}.
     *
     * @return a new {@link Webhook}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Webhook build() {
      return new Webhook(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(endpoint, "endpoint"),
          enabledEvents,
          Models.required(secret, "secret"),
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
