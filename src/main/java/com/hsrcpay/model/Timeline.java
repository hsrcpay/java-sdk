package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * One page of the timeline of a payment.
 *
 * @param entries Entries, oldest first.
 * @param hasMore Whether more entries follow; pass the last entry id as {@code starting_after} to
 *     read them.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Timeline(
    @JsonProperty(value = "entries", required = true) List<TimelineEntry> entries,
    @JsonProperty(value = "has_more", required = true) boolean hasMore) {

  /** Copies collections so the record stays immutable. */
  public Timeline {
    entries = Models.list(entries);
  }

  /**
   * Starts a {@link Timeline}.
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
    builder.entries = entries;
    builder.hasMore = hasMore;
    return builder;
  }

  /** Builder of {@link Timeline}. */
  public static final class Builder {
    private @Nullable List<TimelineEntry> entries;
    private @Nullable Boolean hasMore;

    private Builder() {}

    /**
     * Sets {@code entries}: entries, oldest first.
     *
     * @param entries the value
     * @return this builder
     */
    public Builder entries(@Nullable List<TimelineEntry> entries) {
      this.entries = entries;
      return this;
    }

    /**
     * Sets {@code hasMore}: whether more entries follow; pass the last entry id as {@code
     * starting_after} to read them.
     *
     * @param hasMore the value
     * @return this builder
     */
    public Builder hasMore(boolean hasMore) {
      this.hasMore = hasMore;
      return this;
    }

    /**
     * Builds the {@link Timeline}.
     *
     * @return a new {@link Timeline}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Timeline build() {
      return new Timeline(Models.required(entries, "entries"), Models.required(hasMore, "hasMore"));
    }
  }
}
