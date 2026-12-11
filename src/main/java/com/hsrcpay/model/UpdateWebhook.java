package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code webhooks().update(...)}. Fields left unset keep their value.
 *
 * <p>Its {@code toString} output hides {@code secret}.
 *
 * @param endpoint New HTTPS URL of the endpoint.
 * @param enabledEvents New list of event types to deliver.
 * @param secret New signing secret. Deliveries after the change are signed with it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UpdateWebhook(
    @JsonProperty("endpoint") @Nullable String endpoint,
    @JsonProperty("enabled_events") @Nullable List<String> enabledEvents,
    @JsonProperty("secret") @Nullable String secret) {

  /** Copies collections so the record stays immutable. */
  public UpdateWebhook {
    enabledEvents = enabledEvents == null ? null : Models.list(enabledEvents);
  }

  /** Masks the secret fields, so the value is safe to log. */
  @Override
  public String toString() {
    return "UpdateWebhook["
        + "endpoint="
        + endpoint
        + ", "
        + "enabledEvents="
        + enabledEvents
        + ", "
        + "secret="
        + Models.mask(secret)
        + "]";
  }

  /**
   * Starts a {@link UpdateWebhook}.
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
    builder.endpoint = endpoint;
    builder.enabledEvents = enabledEvents;
    builder.secret = secret;
    return builder;
  }

  /** Builder of {@link UpdateWebhook}. */
  public static final class Builder {
    private @Nullable String endpoint;
    private @Nullable List<String> enabledEvents;
    private @Nullable String secret;

    private Builder() {}

    /**
     * Sets {@code endpoint}: new HTTPS URL of the endpoint.
     *
     * @param endpoint the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder endpoint(@Nullable String endpoint) {
      this.endpoint = endpoint;
      return this;
    }

    /**
     * Sets {@code enabledEvents}: new list of event types to deliver.
     *
     * @param enabledEvents the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder enabledEvents(@Nullable List<String> enabledEvents) {
      this.enabledEvents = enabledEvents;
      return this;
    }

    /**
     * Sets {@code secret}: new signing secret. Deliveries after the change are signed with it.
     *
     * @param secret the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder secret(@Nullable String secret) {
      this.secret = secret;
      return this;
    }

    /**
     * Builds the {@link UpdateWebhook}.
     *
     * @return a new {@link UpdateWebhook}
     */
    public UpdateWebhook build() {
      return new UpdateWebhook(endpoint, enabledEvents, secret);
    }
  }
}
