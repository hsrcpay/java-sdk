package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A wallet method to create. Sent with {@code kind: "wallet"}.
 *
 * <p>{@code toString} masks the handle and the cashtag: they identify the customer's wallet
 * account.
 *
 * @param brand Wallet brand.
 * @param accountId Account to create the method in. Defaults to the account of the API key.
 * @param customerId Customer that owns the method.
 * @param metadata Your key-value data.
 * @param handle The customer's account at the wallet in the brand's own form (cashtag, Papara
 *     number, account email). Stored masked only.
 * @param cashtag Cash App's name for its handle. Stored masked only.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreateWalletPaymentMethod(
    @JsonProperty(value = "brand", required = true) WalletBrand brand,
    @JsonProperty("account_id") @Nullable String accountId,
    @JsonProperty("customer_id") @Nullable String customerId,
    @JsonProperty("metadata") @Nullable Map<String, Object> metadata,
    @JsonProperty("handle") @Nullable String handle,
    @JsonProperty("cashtag") @Nullable String cashtag) {

  /** Copies collections so the record stays immutable. */
  public CreateWalletPaymentMethod {
    metadata = metadata == null ? null : Models.map(metadata);
  }

  /** Masks the secret fields, so the value is safe to log. */
  @Override
  public String toString() {
    return "CreateWalletPaymentMethod["
        + "brand="
        + brand
        + ", "
        + "accountId="
        + accountId
        + ", "
        + "customerId="
        + customerId
        + ", "
        + "metadata="
        + metadata
        + ", "
        + "handle="
        + Models.mask(handle)
        + ", "
        + "cashtag="
        + Models.mask(cashtag)
        + "]";
  }

  /**
   * Starts a {@link CreateWalletPaymentMethod}.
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
    builder.accountId = accountId;
    builder.customerId = customerId;
    builder.metadata = metadata;
    builder.handle = handle;
    builder.cashtag = cashtag;
    return builder;
  }

  /** Builder of {@link CreateWalletPaymentMethod}. */
  public static final class Builder {
    private @Nullable WalletBrand brand;
    private @Nullable String accountId;
    private @Nullable String customerId;
    private @Nullable Map<String, Object> metadata;
    private @Nullable String handle;
    private @Nullable String cashtag;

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
     * Sets {@code accountId}: account to create the method in. Defaults to the account of the API
     * key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Sets {@code customerId}: customer that owns the method.
     *
     * @param customerId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerId(@Nullable String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      this.metadata = metadata;
      return this;
    }

    /**
     * Sets {@code handle}: the customer's account at the wallet in the brand's own form (cashtag,
     * Papara number, account email). Stored masked only.
     *
     * @param handle the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder handle(@Nullable String handle) {
      this.handle = handle;
      return this;
    }

    /**
     * Sets {@code cashtag}: cash App's name for its handle. Stored masked only.
     *
     * @param cashtag the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cashtag(@Nullable String cashtag) {
      this.cashtag = cashtag;
      return this;
    }

    /**
     * Builds the {@link CreateWalletPaymentMethod}.
     *
     * @return a new {@link CreateWalletPaymentMethod}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public CreateWalletPaymentMethod build() {
      return new CreateWalletPaymentMethod(
          Models.required(brand, "brand"), accountId, customerId, metadata, handle, cashtag);
    }
  }
}
