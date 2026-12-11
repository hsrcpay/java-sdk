package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code customers().addresses().update(...)}. Fields left unset keep their value.
 */
public final class UpdateCustomerAddress extends Params {
  private UpdateCustomerAddress(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateCustomerAddress} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateCustomerAddress}
   */
  public static UpdateCustomerAddress empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateCustomerAddress}. */
  public static final class Builder extends Params.Builder<Builder, UpdateCustomerAddress> {
    private Builder() {}

    /**
     * Sets {@code label}: your label for the address.
     *
     * @param label the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      return set("label", label);
    }

    /**
     * Sets {@code country}: country code.
     *
     * @param country the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder country(@Nullable String country) {
      return set("country", country);
    }

    /**
     * Sets {@code city}: city.
     *
     * @param city the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder city(@Nullable String city) {
      return set("city", city);
    }

    /**
     * Sets {@code state}: state or province.
     *
     * @param state the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder state(@Nullable String state) {
      return set("state", state);
    }

    /**
     * Sets {@code line1}: first address line.
     *
     * @param line1 the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder line1(@Nullable String line1) {
      return set("line1", line1);
    }

    /**
     * Sets {@code line2}: second address line.
     *
     * @param line2 the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder line2(@Nullable String line2) {
      return set("line2", line2);
    }

    /**
     * Sets {@code zip}: postal code.
     *
     * @param zip the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder zip(@Nullable String zip) {
      return set("zip", zip);
    }

    @Override
    public UpdateCustomerAddress build() {
      return new UpdateCustomerAddress(this);
    }
  }
}
