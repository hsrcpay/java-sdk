package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * An inclusive range of BIN prefixes (digit strings).
 *
 * @param from First prefix.
 * @param to Last prefix.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record BinRange(
    @JsonProperty(value = "from", required = true) String from,
    @JsonProperty(value = "to", required = true) String to) {

  /**
   * Starts a {@link BinRange}.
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
    builder.from = from;
    builder.to = to;
    return builder;
  }

  /** Builder of {@link BinRange}. */
  public static final class Builder {
    private @Nullable String from;
    private @Nullable String to;

    private Builder() {}

    /**
     * Sets {@code from}: first prefix.
     *
     * @param from the value
     * @return this builder
     */
    public Builder from(@Nullable String from) {
      this.from = from;
      return this;
    }

    /**
     * Sets {@code to}: last prefix.
     *
     * @param to the value
     * @return this builder
     */
    public Builder to(@Nullable String to) {
      this.to = to;
      return this;
    }

    /**
     * Builds the {@link BinRange}.
     *
     * @return a new {@link BinRange}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public BinRange build() {
      return new BinRange(Models.required(from, "from"), Models.required(to, "to"));
    }
  }
}
