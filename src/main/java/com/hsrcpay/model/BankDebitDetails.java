package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Fields of a bank debit method.
 *
 * @param scheme Debit scheme.
 * @param bankName Name of the bank.
 * @param accountHolderMasked Masked name of the account holder.
 * @param mandateReference Mandate reference at the provider, when the scheme uses one.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record BankDebitDetails(
    @JsonProperty(value = "scheme", required = true) BankDebitScheme scheme,
    @JsonProperty("bank_name") @Nullable String bankName,
    @JsonProperty("account_holder_masked") @Nullable String accountHolderMasked,
    @JsonProperty("mandate_reference") @Nullable String mandateReference) {

  /**
   * Starts a {@link BankDebitDetails}.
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
    builder.scheme = scheme;
    builder.bankName = bankName;
    builder.accountHolderMasked = accountHolderMasked;
    builder.mandateReference = mandateReference;
    return builder;
  }

  /** Builder of {@link BankDebitDetails}. */
  public static final class Builder {
    private @Nullable BankDebitScheme scheme;
    private @Nullable String bankName;
    private @Nullable String accountHolderMasked;
    private @Nullable String mandateReference;

    private Builder() {}

    /**
     * Sets {@code scheme}: debit scheme.
     *
     * @param scheme the value
     * @return this builder
     */
    public Builder scheme(@Nullable BankDebitScheme scheme) {
      this.scheme = scheme;
      return this;
    }

    /**
     * Sets {@code bankName}: name of the bank.
     *
     * @param bankName the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder bankName(@Nullable String bankName) {
      this.bankName = bankName;
      return this;
    }

    /**
     * Sets {@code accountHolderMasked}: masked name of the account holder.
     *
     * @param accountHolderMasked the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountHolderMasked(@Nullable String accountHolderMasked) {
      this.accountHolderMasked = accountHolderMasked;
      return this;
    }

    /**
     * Sets {@code mandateReference}: mandate reference at the provider, when the scheme uses one.
     *
     * @param mandateReference the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder mandateReference(@Nullable String mandateReference) {
      this.mandateReference = mandateReference;
      return this;
    }

    /**
     * Builds the {@link BankDebitDetails}.
     *
     * @return a new {@link BankDebitDetails}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public BankDebitDetails build() {
      return new BankDebitDetails(
          Models.required(scheme, "scheme"), bankName, accountHolderMasked, mandateReference);
    }
  }
}
