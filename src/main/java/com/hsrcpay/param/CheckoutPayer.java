package com.hsrcpay.param;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.Params;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** What the payer entered on the hosted page. */
public final class CheckoutPayer extends Params {
  private CheckoutPayer(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CheckoutPayer} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link CheckoutPayer}
   */
  public static CheckoutPayer empty() {
    return builder().build();
  }

  /** Builder of {@link CheckoutPayer}. */
  public static final class Builder extends Params.Builder<Builder, CheckoutPayer> {
    private Builder() {}

    /**
     * Sets {@code name}: name.
     *
     * @param name the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      return set("name", name);
    }

    /**
     * Sets {@code email}: email.
     *
     * @param email the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder email(@Nullable String email) {
      return set("email", email);
    }

    /**
     * Sets {@code phone}: phone.
     *
     * @param phone the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder phone(@Nullable String phone) {
      return set("phone", phone);
    }

    /**
     * Sets {@code locale}: locale, such as {@code tr-TR}.
     *
     * @param locale the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder locale(@Nullable String locale) {
      return set("locale", locale);
    }

    /**
     * Sets {@code billing_address}: billing address; {@code null} sends null.
     *
     * @param billingAddress the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder billingAddress(@Nullable Map<String, JsonNode> billingAddress) {
      return setNullable("billing_address", billingAddress);
    }

    /**
     * Sets {@code shipping_address}: shipping address; {@code null} sends null.
     *
     * @param shippingAddress the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder shippingAddress(@Nullable Map<String, JsonNode> shippingAddress) {
      return setNullable("shipping_address", shippingAddress);
    }

    /**
     * Sets {@code custom_fields_values}: custom field values by key.
     *
     * @param customFieldsValues the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customFieldsValues(@Nullable Map<String, JsonNode> customFieldsValues) {
      return set("custom_fields_values", customFieldsValues);
    }

    @Override
    public CheckoutPayer build() {
      return new CheckoutPayer(this);
    }
  }
}
