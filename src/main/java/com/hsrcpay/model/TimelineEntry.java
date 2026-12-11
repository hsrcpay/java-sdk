package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * One event in the timeline of a payment.
 *
 * @param id Entry id, usable as the {@code starting_after} cursor.
 * @param type Stable event type, for example {@code fallback.non_secure_started}.
 * @param reasonCode Stable reason code.
 * @param severity Severity of the entry.
 * @param actor Who caused the entry.
 * @param params Values for the message.
 * @param occurredAt When it happened, ISO 8601.
 * @param refs Records the entry is about.
 * @param defaultText Ready-to-show English text.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record TimelineEntry(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "type", required = true) String type,
    @JsonProperty("reason_code") @Nullable String reasonCode,
    @JsonProperty(value = "severity", required = true) TimelineSeverity severity,
    @JsonProperty(value = "actor", required = true) TimelineActor actor,
    @JsonProperty("params") Map<String, Object> params,
    @JsonProperty(value = "occurred_at", required = true) String occurredAt,
    @JsonProperty(value = "refs", required = true) TimelineRefs refs,
    @JsonProperty(value = "default_text", required = true) TimelineText defaultText) {

  /** Copies collections so the record stays immutable. */
  public TimelineEntry {
    params = Models.map(params);
  }

  /**
   * Starts a {@link TimelineEntry}.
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
    builder.type = type;
    builder.reasonCode = reasonCode;
    builder.severity = severity;
    builder.actor = actor;
    builder.params = params;
    builder.occurredAt = occurredAt;
    builder.refs = refs;
    builder.defaultText = defaultText;
    return builder;
  }

  /** Builder of {@link TimelineEntry}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String type;
    private @Nullable String reasonCode;
    private @Nullable TimelineSeverity severity;
    private @Nullable TimelineActor actor;
    private @Nullable Map<String, Object> params;
    private @Nullable String occurredAt;
    private @Nullable TimelineRefs refs;
    private @Nullable TimelineText defaultText;

    private Builder() {}

    /**
     * Sets {@code id}: entry id, usable as the {@code starting_after} cursor.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code type}: stable event type, for example {@code fallback.non_secure_started}.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable String type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code reasonCode}: stable reason code.
     *
     * @param reasonCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reasonCode(@Nullable String reasonCode) {
      this.reasonCode = reasonCode;
      return this;
    }

    /**
     * Sets {@code severity}: severity of the entry.
     *
     * @param severity the value
     * @return this builder
     */
    public Builder severity(@Nullable TimelineSeverity severity) {
      this.severity = severity;
      return this;
    }

    /**
     * Sets {@code actor}: who caused the entry.
     *
     * @param actor the value
     * @return this builder
     */
    public Builder actor(@Nullable TimelineActor actor) {
      this.actor = actor;
      return this;
    }

    /**
     * Sets {@code params}: values for the message.
     *
     * @param params the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder params(@Nullable Map<String, Object> params) {
      this.params = params;
      return this;
    }

    /**
     * Sets {@code occurredAt}: when it happened, ISO 8601.
     *
     * @param occurredAt the value
     * @return this builder
     */
    public Builder occurredAt(@Nullable String occurredAt) {
      this.occurredAt = occurredAt;
      return this;
    }

    /**
     * Sets {@code refs}: records the entry is about.
     *
     * @param refs the value
     * @return this builder
     */
    public Builder refs(@Nullable TimelineRefs refs) {
      this.refs = refs;
      return this;
    }

    /**
     * Sets {@code defaultText}: ready-to-show English text.
     *
     * @param defaultText the value
     * @return this builder
     */
    public Builder defaultText(@Nullable TimelineText defaultText) {
      this.defaultText = defaultText;
      return this;
    }

    /**
     * Builds the {@link TimelineEntry}.
     *
     * @return a new {@link TimelineEntry}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public TimelineEntry build() {
      return new TimelineEntry(
          Models.required(id, "id"),
          Models.required(type, "type"),
          reasonCode,
          Models.required(severity, "severity"),
          Models.required(actor, "actor"),
          params,
          Models.required(occurredAt, "occurredAt"),
          Models.required(refs, "refs"),
          Models.required(defaultText, "defaultText"));
    }
  }
}
