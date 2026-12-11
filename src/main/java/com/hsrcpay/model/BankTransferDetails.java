package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Fields of a bank transfer method.
 *
 * @param rail Transfer rail.
 * @param bankName Name of the bank.
 * @param accountHolderMasked Masked name of the account holder.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record BankTransferDetails(
    @JsonProperty(value = "rail", required = true) BankTransferRail rail,
    @JsonProperty("bank_name") @Nullable String bankName,
    @JsonProperty("account_holder_masked") @Nullable String accountHolderMasked) {

  /**
   * Starts a {@link BankTransferDetails}.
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
    builder.rail = rail;
    builder.bankName = bankName;
    builder.accountHolderMasked = accountHolderMasked;
    return builder;
  }

  /** Builder of {@link BankTransferDetails}. */
  public static final class Builder {
    private @Nullable BankTransferRail rail;
    private @Nullable String bankName;
    private @Nullable String accountHolderMasked;

    private Builder() {}

    /**
     * Sets {@code rail}: transfer rail.
     *
     * @param rail the value
     * @return this builder
     */
    public Builder rail(@Nullable BankTransferRail rail) {
      this.rail = rail;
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
     * Builds the {@link BankTransferDetails}.
     *
     * @return a new {@link BankTransferDetails}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public BankTransferDetails build() {
      return new BankTransferDetails(Models.required(rail, "rail"), bankName, accountHolderMasked);
    }
  }
}
