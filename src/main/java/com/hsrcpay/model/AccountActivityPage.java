package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * One cursor page of the activity feed.
 *
 * @param entries The events, newest first.
 * @param nextCursor Pass as {@code starting_after} to read on. {@code null} means there are no more
 *     events.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AccountActivityPage(
    @JsonProperty("entries") List<AccountActivityEvent> entries,
    @JsonProperty("next_cursor") @Nullable String nextCursor) {

  /** Copies collections so the record stays immutable. */
  public AccountActivityPage {
    entries = Models.list(entries);
  }

  /**
   * Starts a {@link AccountActivityPage}.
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
    builder.nextCursor = nextCursor;
    return builder;
  }

  /** Builder of {@link AccountActivityPage}. */
  public static final class Builder {
    private @Nullable List<AccountActivityEvent> entries;
    private @Nullable String nextCursor;

    private Builder() {}

    /**
     * Sets {@code entries}: the events, newest first.
     *
     * @param entries the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder entries(@Nullable List<AccountActivityEvent> entries) {
      this.entries = entries;
      return this;
    }

    /**
     * Sets {@code nextCursor}: pass as {@code starting_after} to read on. {@code null} means there
     * are no more events.
     *
     * @param nextCursor the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder nextCursor(@Nullable String nextCursor) {
      this.nextCursor = nextCursor;
      return this;
    }

    /**
     * Builds the {@link AccountActivityPage}.
     *
     * @return a new {@link AccountActivityPage}
     */
    public AccountActivityPage build() {
      return new AccountActivityPage(entries, nextCursor);
    }
  }
}
