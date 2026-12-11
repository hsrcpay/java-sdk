package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.AddressType;
import org.jspecify.annotations.Nullable;

/** An address given with {@code customers().create(...)}. */
public final class CustomerAddressInput extends Params {
  private CustomerAddressInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CustomerAddressInput} from its required fields.
   *
   * @param type What the address is used for.
   * @param country Country code.
   * @return a builder
   */
  public static Builder builder(AddressType type, String country) {
    return new Builder(type, country);
  }

  /** Builder of {@link CustomerAddressInput}. */
  public static final class Builder extends Params.Builder<Builder, CustomerAddressInput> {
    private Builder(AddressType type, String country) {
      set("type", required(type, "type"));
      set("country", required(country, "country"));
    }

    /**
     * Sets {@code id}: id to give the address.
     *
     * @param id the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      return set("id", id);
    }

    /**
     * Sets {@code is_default}: whether this is the default address of its type. Defaults to {@code
     * false}.
     *
     * @param isDefault the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder isDefault(@Nullable Boolean isDefault) {
      return set("is_default", isDefault);
    }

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
    public CustomerAddressInput build() {
      return new CustomerAddressInput(this);
    }
  }
}
