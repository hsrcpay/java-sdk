package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * English text of a timeline entry.
 *
 * @param title Title.
 * @param description Description.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record TimelineText(
    @JsonProperty(value = "title", required = true) String title,
    @JsonProperty(value = "description", required = true) String description) {

  /**
   * Starts a {@link TimelineText}.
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
    builder.title = title;
    builder.description = description;
    return builder;
  }

  /** Builder of {@link TimelineText}. */
  public static final class Builder {
    private @Nullable String title;
    private @Nullable String description;

    private Builder() {}

    /**
     * Sets {@code title}: title.
     *
     * @param title the value
     * @return this builder
     */
    public Builder title(@Nullable String title) {
      this.title = title;
      return this;
    }

    /**
     * Sets {@code description}: description.
     *
     * @param description the value
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      this.description = description;
      return this;
    }

    /**
     * Builds the {@link TimelineText}.
     *
     * @return a new {@link TimelineText}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public TimelineText build() {
      return new TimelineText(
          Models.required(title, "title"), Models.required(description, "description"));
    }
  }
}
