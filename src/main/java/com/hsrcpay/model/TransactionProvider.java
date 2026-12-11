package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A payment provider used by a transaction.
 *
 * @param identifier Provider identifier, for example {@code stripe}.
 * @param name Display name.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransactionProvider(
    @JsonProperty(value = "identifier", required = true) String identifier,
    @JsonProperty(value = "name", required = true) String name) {

  /**
   * Starts a {@link TransactionProvider}.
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
    builder.identifier = identifier;
    builder.name = name;
    return builder;
  }

  /** Builder of {@link TransactionProvider}. */
  public static final class Builder {
    private @Nullable String identifier;
    private @Nullable String name;

    private Builder() {}

    /**
     * Sets {@code identifier}: provider identifier, for example {@code stripe}.
     *
     * @param identifier the value
     * @return this builder
     */
    public Builder identifier(@Nullable String identifier) {
      this.identifier = identifier;
      return this;
    }

    /**
     * Sets {@code name}: display name.
     *
     * @param name the value
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      this.name = name;
      return this;
    }

    /**
     * Builds the {@link TransactionProvider}.
     *
     * @return a new {@link TransactionProvider}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public TransactionProvider build() {
      return new TransactionProvider(
          Models.required(identifier, "identifier"), Models.required(name, "name"));
    }
  }
}
