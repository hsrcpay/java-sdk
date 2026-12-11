package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * The account and the resource an event is about.
 *
 * @param accountId Account the event belongs to.
 * @param subjectId Id of the resource, for example a payment id.
 * @param subjectType Type of the resource, for example {@code payment}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WebhookEventMetadata(
    @JsonProperty(value = "accountId", required = true) String accountId,
    @JsonProperty(value = "subjectId", required = true) String subjectId,
    @JsonProperty(value = "subjectType", required = true) String subjectType) {

  /**
   * Starts a {@link WebhookEventMetadata}.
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
    builder.accountId = accountId;
    builder.subjectId = subjectId;
    builder.subjectType = subjectType;
    return builder;
  }

  /** Builder of {@link WebhookEventMetadata}. */
  public static final class Builder {
    private @Nullable String accountId;
    private @Nullable String subjectId;
    private @Nullable String subjectType;

    private Builder() {}

    /**
     * Sets {@code accountId}: account the event belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code subjectId}: id of the resource, for example a payment id.
     *
     * @param subjectId the value
     * @return this builder
     */
    public Builder subjectId(@Nullable String subjectId) {
      this.subjectId = subjectId;
      return this;
    }

    /**
     * Sets {@code subjectType}: type of the resource, for example {@code payment}.
     *
     * @param subjectType the value
     * @return this builder
     */
    public Builder subjectType(@Nullable String subjectType) {
      this.subjectType = subjectType;
      return this;
    }

    /**
     * Builds the {@link WebhookEventMetadata}.
     *
     * @return a new {@link WebhookEventMetadata}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public WebhookEventMetadata build() {
      return new WebhookEventMetadata(
          Models.required(accountId, "accountId"),
          Models.required(subjectId, "subjectId"),
          Models.required(subjectType, "subjectType"));
    }
  }
}
