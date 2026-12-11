package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Changes of the {@code invoice} section. */
public final class InvoiceSettingsUpdate extends Params {
  private InvoiceSettingsUpdate(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link InvoiceSettingsUpdate} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link InvoiceSettingsUpdate}
   */
  public static InvoiceSettingsUpdate empty() {
    return builder().build();
  }

  /** Builder of {@link InvoiceSettingsUpdate}. */
  public static final class Builder extends Params.Builder<Builder, InvoiceSettingsUpdate> {
    private Builder() {}

    /**
     * Sets {@code number_prefix}: 1 to 12 characters: an uppercase letter or digit, then uppercase
     * letters, digits or {@code -}.
     *
     * @param numberPrefix the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder numberPrefix(@Nullable String numberPrefix) {
      return set("number_prefix", numberPrefix);
    }

    @Override
    public InvoiceSettingsUpdate build() {
      return new InvoiceSettingsUpdate(this);
    }
  }
}
