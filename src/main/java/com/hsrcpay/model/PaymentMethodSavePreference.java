package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * Result of the last attempt to save a method for the customer.
 *
 * @param requested Whether saving was asked for.
 * @param affected Whether the method was saved.
 * @param planned Whether saving is planned for later.
 * @param failed Whether saving failed.
 * @param error Why saving failed.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentMethodSavePreference(
    @JsonProperty("requested") @Nullable Boolean requested,
    @JsonProperty("affected") @Nullable Boolean affected,
    @JsonProperty("planned") @Nullable Boolean planned,
    @JsonProperty("failed") @Nullable Boolean failed,
    @JsonProperty("error") @Nullable String error) {

  /**
   * Starts a {@link PaymentMethodSavePreference}.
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
    builder.requested = requested;
    builder.affected = affected;
    builder.planned = planned;
    builder.failed = failed;
    builder.error = error;
    return builder;
  }

  /** Builder of {@link PaymentMethodSavePreference}. */
  public static final class Builder {
    private @Nullable Boolean requested;
    private @Nullable Boolean affected;
    private @Nullable Boolean planned;
    private @Nullable Boolean failed;
    private @Nullable String error;

    private Builder() {}

    /**
     * Sets {@code requested}: whether saving was asked for.
     *
     * @param requested the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder requested(@Nullable Boolean requested) {
      this.requested = requested;
      return this;
    }

    /**
     * Sets {@code affected}: whether the method was saved.
     *
     * @param affected the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder affected(@Nullable Boolean affected) {
      this.affected = affected;
      return this;
    }

    /**
     * Sets {@code planned}: whether saving is planned for later.
     *
     * @param planned the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder planned(@Nullable Boolean planned) {
      this.planned = planned;
      return this;
    }

    /**
     * Sets {@code failed}: whether saving failed.
     *
     * @param failed the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder failed(@Nullable Boolean failed) {
      this.failed = failed;
      return this;
    }

    /**
     * Sets {@code error}: why saving failed.
     *
     * @param error the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder error(@Nullable String error) {
      this.error = error;
      return this;
    }

    /**
     * Builds the {@link PaymentMethodSavePreference}.
     *
     * @return a new {@link PaymentMethodSavePreference}
     */
    public PaymentMethodSavePreference build() {
      return new PaymentMethodSavePreference(requested, affected, planned, failed, error);
    }
  }
}
