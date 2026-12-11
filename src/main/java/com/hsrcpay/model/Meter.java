package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A meter: turns usage events into usage per customer.
 *
 * @param id Meter id.
 * @param accountId Account the meter belongs to.
 * @param eventName Name of the events the meter counts. Unique per account; fixed.
 * @param displayName Name shown in the dashboard.
 * @param aggregation How values are aggregated; fixed.
 * @param valueKey Payload key that holds the value; fixed.
 * @param customerKey Payload key that holds the customer id; fixed.
 * @param status Status of the meter.
 * @param createdAt When the meter was created, ISO 8601.
 * @param updatedAt When the meter last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Meter(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty(value = "event_name", required = true) String eventName,
    @JsonProperty(value = "display_name", required = true) String displayName,
    @JsonProperty(value = "aggregation", required = true) MeterAggregation aggregation,
    @JsonProperty(value = "value_key", required = true) String valueKey,
    @JsonProperty(value = "customer_key", required = true) String customerKey,
    @JsonProperty(value = "status", required = true) MeterStatus status,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * Starts a {@link Meter}.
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
    builder.eventName = eventName;
    builder.displayName = displayName;
    builder.aggregation = aggregation;
    builder.valueKey = valueKey;
    builder.customerKey = customerKey;
    builder.status = status;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link Meter}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String accountId;
    private @Nullable String eventName;
    private @Nullable String displayName;
    private @Nullable MeterAggregation aggregation;
    private @Nullable String valueKey;
    private @Nullable String customerKey;
    private @Nullable MeterStatus status;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: meter id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code accountId}: account the meter belongs to.
     *
     * @param accountId the value
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code eventName}: name of the events the meter counts. Unique per account; fixed.
     *
     * @param eventName the value
     * @return this builder
     */
    public Builder eventName(@Nullable String eventName) {
      this.eventName = eventName;
      return this;
    }

    /**
     * Sets {@code displayName}: name shown in the dashboard.
     *
     * @param displayName the value
     * @return this builder
     */
    public Builder displayName(@Nullable String displayName) {
      this.displayName = displayName;
      return this;
    }

    /**
     * Sets {@code aggregation}: how values are aggregated; fixed.
     *
     * @param aggregation the value
     * @return this builder
     */
    public Builder aggregation(@Nullable MeterAggregation aggregation) {
      this.aggregation = aggregation;
      return this;
    }

    /**
     * Sets {@code valueKey}: payload key that holds the value; fixed.
     *
     * @param valueKey the value
     * @return this builder
     */
    public Builder valueKey(@Nullable String valueKey) {
      this.valueKey = valueKey;
      return this;
    }

    /**
     * Sets {@code customerKey}: payload key that holds the customer id; fixed.
     *
     * @param customerKey the value
     * @return this builder
     */
    public Builder customerKey(@Nullable String customerKey) {
      this.customerKey = customerKey;
      return this;
    }

    /**
     * Sets {@code status}: status of the meter.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable MeterStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the meter was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the meter last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link Meter}.
     *
     * @return a new {@link Meter}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Meter build() {
      return new Meter(
          Models.required(id, "id"),
          Models.required(accountId, "accountId"),
          Models.required(eventName, "eventName"),
          Models.required(displayName, "displayName"),
          Models.required(aggregation, "aggregation"),
          Models.required(valueKey, "valueKey"),
          Models.required(customerKey, "customerKey"),
          Models.required(status, "status"),
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
