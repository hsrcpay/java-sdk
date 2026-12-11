package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The body of a webhook delivery.
 *
 * @param id Event id. Stable across retries: use it to ignore duplicates.
 * @param event Event type, for example {@code payment.succeeded}.
 * @param metadata The account and the resource the event is about.
 * @param createdAt When the event happened, ISO 8601.
 * @param sandboxMode Whether the event comes from the sandbox.
 * @param data The resource the event is about.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WebhookEvent(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "event", required = true) String event,
    @JsonProperty(value = "metadata", required = true) WebhookEventMetadata metadata,
    @JsonProperty(value = "createdAt", required = true) String createdAt,
    @JsonProperty("sandboxMode") boolean sandboxMode,
    @JsonProperty(value = "data", required = true) WebhookEventData data) {

  /**
   * Starts a {@link WebhookEvent}.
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
    builder.event = event;
    builder.metadata = metadata;
    builder.createdAt = createdAt;
    builder.sandboxMode = sandboxMode;
    builder.data = data;
    return builder;
  }

  /** Builder of {@link WebhookEvent}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String event;
    private @Nullable WebhookEventMetadata metadata;
    private @Nullable String createdAt;
    private @Nullable Boolean sandboxMode;
    private @Nullable WebhookEventData data;

    private Builder() {}

    /**
     * Sets {@code id}: event id. Stable across retries: use it to ignore duplicates.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code event}: event type, for example {@code payment.succeeded}.
     *
     * @param event the value
     * @return this builder
     */
    public Builder event(@Nullable String event) {
      this.event = event;
      return this;
    }

    /**
     * Sets {@code metadata}: the account and the resource the event is about.
     *
     * @param metadata the value
     * @return this builder
     */
    public Builder metadata(@Nullable WebhookEventMetadata metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the event happened, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code sandboxMode}: whether the event comes from the sandbox.
     *
     * @param sandboxMode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder sandboxMode(@Nullable Boolean sandboxMode) {
      this.sandboxMode = sandboxMode;
      return this;
    }

    /**
     * Sets {@code data}: the resource the event is about.
     *
     * @param data the value
     * @return this builder
     */
    public Builder data(@Nullable WebhookEventData data) {
      this.data = data;
      return this;
    }

    /**
     * Builds the {@link WebhookEvent}.
     *
     * @return a new {@link WebhookEvent}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public WebhookEvent build() {
      return new WebhookEvent(
          Models.required(id, "id"),
          Models.required(event, "event"),
          Models.required(metadata, "metadata"),
          Models.required(createdAt, "createdAt"),
          sandboxMode == null ? false : sandboxMode,
          Models.required(data, "data"));
    }
  }
}
