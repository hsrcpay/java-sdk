package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code customers().update(...)}. Fields left unset keep their value. */
public final class UpdateCustomer extends Params {
  private UpdateCustomer(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateCustomer} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateCustomer}
   */
  public static UpdateCustomer empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateCustomer}. */
  public static final class Builder extends Params.Builder<Builder, UpdateCustomer> {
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
     * Sets {@code email}: email address.
     *
     * @param email the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder email(@Nullable String email) {
      return set("email", email);
    }

    /**
     * Sets {@code phone}: phone number.
     *
     * @param phone the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder phone(@Nullable String phone) {
      return set("phone", phone);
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
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public UpdateCustomer build() {
      return new UpdateCustomer(this);
    }
  }
}
