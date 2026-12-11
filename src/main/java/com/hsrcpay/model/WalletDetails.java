package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * Fields of a wallet method.
 *
 * @param brand Wallet brand.
 * @param maskedHandle Masked handle, for example a masked cashtag.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WalletDetails(
    @JsonProperty(value = "brand", required = true) WalletBrand brand,
    @JsonProperty("masked_handle") @Nullable String maskedHandle) {

  /**
   * Starts a {@link WalletDetails}.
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
    builder.brand = brand;
    builder.maskedHandle = maskedHandle;
    return builder;
  }

  /** Builder of {@link WalletDetails}. */
  public static final class Builder {
    private @Nullable WalletBrand brand;
    private @Nullable String maskedHandle;

    private Builder() {}

    /**
     * Sets {@code brand}: wallet brand.
     *
     * @param brand the value
     * @return this builder
     */
    public Builder brand(@Nullable WalletBrand brand) {
      this.brand = brand;
      return this;
    }

    /**
     * Sets {@code maskedHandle}: masked handle, for example a masked cashtag.
     *
     * @param maskedHandle the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder maskedHandle(@Nullable String maskedHandle) {
      this.maskedHandle = maskedHandle;
      return this;
    }

    /**
     * Builds the {@link WalletDetails}.
     *
     * @return a new {@link WalletDetails}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public WalletDetails build() {
      return new WalletDetails(Models.required(brand, "brand"), maskedHandle);
    }
  }
}
