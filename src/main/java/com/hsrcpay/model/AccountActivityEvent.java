package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * One event of the activity feed.
 *
 * @param id Event id.
 * @param occurredAt When it happened, ISO 8601.
 * @param action Action name, for example {@code payment_link.create}.
 * @param category Category of the event.
 * @param outcome Outcome of the action.
 * @param severity Severity of the event.
 * @param description What happened, in plain words.
 * @param actor Who did it.
 * @param resource The resource acted on.
 * @param target A second resource the action pointed at.
 * @param permission Permission the action needed.
 * @param reason Why the action was refused or taken.
 * @param changes Field changes of the action.
 * @param requestId Request that caused the event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AccountActivityEvent(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "occurred_at", required = true) String occurredAt,
    @JsonProperty(value = "action", required = true) String action,
    @JsonProperty(value = "category", required = true) ActivityCategory category,
    @JsonProperty(value = "outcome", required = true) ActivityOutcome outcome,
    @JsonProperty(value = "severity", required = true) ActivitySeverity severity,
    @JsonProperty(value = "description", required = true) String description,
    @JsonProperty("actor") @Nullable ActivityActor actor,
    @JsonProperty("resource") @Nullable ActivityResource resource,
    @JsonProperty("target") @Nullable ActivityTarget target,
    @JsonProperty("permission") @Nullable String permission,
    @JsonProperty("reason") @Nullable String reason,
    @JsonProperty("changes") List<ActivityChange> changes,
    @JsonProperty("request_id") @Nullable String requestId) {

  /** Copies collections so the record stays immutable. */
  public AccountActivityEvent {
    changes = Models.list(changes);
  }

  /**
   * Starts a {@link AccountActivityEvent}.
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
    builder.occurredAt = occurredAt;
    builder.action = action;
    builder.category = category;
    builder.outcome = outcome;
    builder.severity = severity;
    builder.description = description;
    builder.actor = actor;
    builder.resource = resource;
    builder.target = target;
    builder.permission = permission;
    builder.reason = reason;
    builder.changes = changes;
    builder.requestId = requestId;
    return builder;
  }

  /** Builder of {@link AccountActivityEvent}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String occurredAt;
    private @Nullable String action;
    private @Nullable ActivityCategory category;
    private @Nullable ActivityOutcome outcome;
    private @Nullable ActivitySeverity severity;
    private @Nullable String description;
    private @Nullable ActivityActor actor;
    private @Nullable ActivityResource resource;
    private @Nullable ActivityTarget target;
    private @Nullable String permission;
    private @Nullable String reason;
    private @Nullable List<ActivityChange> changes;
    private @Nullable String requestId;

    private Builder() {}

    /**
     * Sets {@code id}: event id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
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
     * Sets {@code action}: action name, for example {@code payment_link.create}.
     *
     * @param action the value
     * @return this builder
     */
    public Builder action(@Nullable String action) {
      this.action = action;
      return this;
    }

    /**
     * Sets {@code category}: category of the event.
     *
     * @param category the value
     * @return this builder
     */
    public Builder category(@Nullable ActivityCategory category) {
      this.category = category;
      return this;
    }

    /**
     * Sets {@code outcome}: outcome of the action.
     *
     * @param outcome the value
     * @return this builder
     */
    public Builder outcome(@Nullable ActivityOutcome outcome) {
      this.outcome = outcome;
      return this;
    }

    /**
     * Sets {@code severity}: severity of the event.
     *
     * @param severity the value
     * @return this builder
     */
    public Builder severity(@Nullable ActivitySeverity severity) {
      this.severity = severity;
      return this;
    }

    /**
     * Sets {@code description}: what happened, in plain words.
     *
     * @param description the value
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets {@code actor}: who did it.
     *
     * @param actor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder actor(@Nullable ActivityActor actor) {
      this.actor = actor;
      return this;
    }

    /**
     * Sets {@code resource}: the resource acted on.
     *
     * @param resource the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder resource(@Nullable ActivityResource resource) {
      this.resource = resource;
      return this;
    }

    /**
     * Sets {@code target}: a second resource the action pointed at.
     *
     * @param target the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder target(@Nullable ActivityTarget target) {
      this.target = target;
      return this;
    }

    /**
     * Sets {@code permission}: permission the action needed.
     *
     * @param permission the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder permission(@Nullable String permission) {
      this.permission = permission;
      return this;
    }

    /**
     * Sets {@code reason}: why the action was refused or taken.
     *
     * @param reason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reason(@Nullable String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Sets {@code changes}: field changes of the action.
     *
     * @param changes the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder changes(@Nullable List<ActivityChange> changes) {
      this.changes = changes;
      return this;
    }

    /**
     * Sets {@code requestId}: request that caused the event.
     *
     * @param requestId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder requestId(@Nullable String requestId) {
      this.requestId = requestId;
      return this;
    }

    /**
     * Builds the {@link AccountActivityEvent}.
     *
     * @return a new {@link AccountActivityEvent}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public AccountActivityEvent build() {
      return new AccountActivityEvent(
          Models.required(id, "id"),
          Models.required(occurredAt, "occurredAt"),
          Models.required(action, "action"),
          Models.required(category, "category"),
          Models.required(outcome, "outcome"),
          Models.required(severity, "severity"),
          Models.required(description, "description"),
          actor,
          resource,
          target,
          permission,
          reason,
          changes,
          requestId);
    }
  }
}
