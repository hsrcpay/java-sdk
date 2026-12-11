package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.AccountCountry;
import com.hsrcpay.model.AccountTimezone;
import com.hsrcpay.model.Currency;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code account().update(...)}. Fields left unset keep their value. */
public final class UpdateAccount extends Params {
  private UpdateAccount(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateAccount} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateAccount}
   */
  public static UpdateAccount empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateAccount}. */
  public static final class Builder extends Params.Builder<Builder, UpdateAccount> {
    private Builder() {}

    /**
     * Sets {@code name}: display name.
     *
     * @param name the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      return set("name", name);
    }

    /**
     * Sets {@code country}: country.
     *
     * @param country the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder country(@Nullable AccountCountry country) {
      return set("country", country);
    }

    /**
     * Sets {@code currency}: default currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    /**
     * Sets {@code timezone}: time zone.
     *
     * @param timezone the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder timezone(@Nullable AccountTimezone timezone) {
      return set("timezone", timezone);
    }

    /**
     * Sets {@code metadata}: merged into the stored metadata: keys you send overwrite, other keys
     * stay.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public UpdateAccount build() {
      return new UpdateAccount(this);
    }
  }
}
