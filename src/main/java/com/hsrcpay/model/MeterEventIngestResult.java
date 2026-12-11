package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Result of one event of {@code meterEvents().ingest(...)}.
 *
 * @param index Position of the event in the request, starting at 0.
 * @param id Id of the stored event; {@code null} for an invalid event.
 * @param status What happened to the event.
 * @param error Why the event is invalid.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record MeterEventIngestResult(
    @JsonProperty(value = "index", required = true) int index,
    @JsonProperty("id") @Nullable String id,
    @JsonProperty(value = "status", required = true) MeterEventIngestStatus status,
    @JsonProperty("error") @Nullable MeterEventIngestError error) {

  /**
   * Starts a {@link MeterEventIngestResult}.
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
    builder.index = index;
    builder.id = id;
    builder.status = status;
    builder.error = error;
    return builder;
  }

  /** Builder of {@link MeterEventIngestResult}. */
  public static final class Builder {
    private @Nullable Integer index;
    private @Nullable String id;
    private @Nullable MeterEventIngestStatus status;
    private @Nullable MeterEventIngestError error;

    private Builder() {}

    /**
     * Sets {@code index}: position of the event in the request, starting at 0.
     *
     * @param index the value
     * @return this builder
     */
    public Builder index(int index) {
      this.index = index;
      return this;
    }

    /**
     * Sets {@code id}: id of the stored event; {@code null} for an invalid event.
     *
     * @param id the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code status}: what happened to the event.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable MeterEventIngestStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code error}: why the event is invalid.
     *
     * @param error the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder error(@Nullable MeterEventIngestError error) {
      this.error = error;
      return this;
    }

    /**
     * Builds the {@link MeterEventIngestResult}.
     *
     * @return a new {@link MeterEventIngestResult}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public MeterEventIngestResult build() {
      return new MeterEventIngestResult(
          Models.required(index, "index"), id, Models.required(status, "status"), error);
    }
  }
}
