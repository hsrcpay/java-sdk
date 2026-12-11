package com.hsrcpay.param;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.Params;
import com.hsrcpay.model.PaymentProviderConfigStatus;
import com.hsrcpay.model.ProviderCredentials;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * Parameters of {@code paymentProviderConfigs().update(...)}. Fields left unset keep their value.
 */
public final class UpdatePaymentProviderConfig extends Params {
  private UpdatePaymentProviderConfig(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdatePaymentProviderConfig} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdatePaymentProviderConfig}
   */
  public static UpdatePaymentProviderConfig empty() {
    return builder().build();
  }

  /** Builder of {@link UpdatePaymentProviderConfig}. */
  public static final class Builder extends Params.Builder<Builder, UpdatePaymentProviderConfig> {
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
     * Sets {@code status}: whether the config takes payments.
     *
     * @param status the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder status(@Nullable PaymentProviderConfigStatus status) {
      return set("status", status);
    }

    /**
     * Sets {@code credentials}: credential fields to change; fields left out keep their stored
     * value. A masked value is refused.
     *
     * @param credentials the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder credentials(@Nullable ProviderCredentials credentials) {
      return set("credentials", credentials);
    }

    /**
     * Sets {@code options}: option fields to change; fields left out keep their stored value.
     *
     * @param options the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder options(@Nullable Map<String, JsonNode> options) {
      return set("options", options);
    }

    /**
     * Sets {@code allowed_capabilities}: the new list of allowed methods.
     *
     * @param allowedCapabilities the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder allowedCapabilities(@Nullable List<JsonNode> allowedCapabilities) {
      return set("allowed_capabilities", allowedCapabilities);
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
    public UpdatePaymentProviderConfig build() {
      return new UpdatePaymentProviderConfig(this);
    }
  }
}
