package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * How invoices are collected unless a subscription or invoice overrides it.
 *
 * @param defaultBehavior Default collection behavior.
 * @param daysUntilDue Due date of emailed invoices, in days after finalization.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CollectionSettings(
    @JsonProperty(value = "default_behavior", required = true) CollectionBehavior defaultBehavior,
    @JsonProperty(value = "days_until_due", required = true) int daysUntilDue) {

  /**
   * Starts a {@link CollectionSettings}.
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
    builder.defaultBehavior = defaultBehavior;
    builder.daysUntilDue = daysUntilDue;
    return builder;
  }

  /** Builder of {@link CollectionSettings}. */
  public static final class Builder {
    private @Nullable CollectionBehavior defaultBehavior;
    private @Nullable Integer daysUntilDue;

    private Builder() {}

    /**
     * Sets {@code defaultBehavior}: default collection behavior.
     *
     * @param defaultBehavior the value
     * @return this builder
     */
    public Builder defaultBehavior(@Nullable CollectionBehavior defaultBehavior) {
      this.defaultBehavior = defaultBehavior;
      return this;
    }

    /**
     * Sets {@code daysUntilDue}: due date of emailed invoices, in days after finalization.
     *
     * @param daysUntilDue the value
     * @return this builder
     */
    public Builder daysUntilDue(int daysUntilDue) {
      this.daysUntilDue = daysUntilDue;
      return this;
    }

    /**
     * Builds the {@link CollectionSettings}.
     *
     * @return a new {@link CollectionSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CollectionSettings build() {
      return new CollectionSettings(
          Models.required(defaultBehavior, "defaultBehavior"),
          Models.required(daysUntilDue, "daysUntilDue"));
    }
  }
}
