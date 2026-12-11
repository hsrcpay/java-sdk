package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.AddressType;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code customers().addresses().create(...)}. */
public final class CreateCustomerAddress extends Params {
  private CreateCustomerAddress(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateCustomerAddress} from its required fields.
   *
   * @param type What the address is used for.
   * @param isDefault Whether this is the default address of its type.
   * @param country Country code.
   * @return a builder
   */
  public static Builder builder(AddressType type, boolean isDefault, String country) {
    return new Builder(type, isDefault, country);
  }

  /** Builder of {@link CreateCustomerAddress}. */
  public static final class Builder extends Params.Builder<Builder, CreateCustomerAddress> {
    private Builder(AddressType type, boolean isDefault, String country) {
      set("type", required(type, "type"));
      set("is_default", required(isDefault, "isDefault"));
      set("country", required(country, "country"));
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
    public CreateCustomerAddress build() {
      return new CreateCustomerAddress(this);
    }
  }
}
