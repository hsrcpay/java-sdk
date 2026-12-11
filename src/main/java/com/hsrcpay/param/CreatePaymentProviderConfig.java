package com.hsrcpay.param;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.Params;
import com.hsrcpay.model.PaymentProviderConfigStatus;
import com.hsrcpay.model.ProviderCredentials;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code paymentProviderConfigs().create(...)}. */
public final class CreatePaymentProviderConfig extends Params {
  private CreatePaymentProviderConfig(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreatePaymentProviderConfig} from its required fields.
   *
   * @param providerIdentifier Identifier of a provider in the catalog ({@code
   *     paymentProviders().list(...)}).
   * @param credentials Secrets of the provider, validated against its credentials schema.
   * @param allowedCapabilities The methods the merchant contract allows, a subset of the provider
   *     {@code capabilities}. There is no wildcard: to allow everything, send the provider's full
   *     list. {@code suggested_allowed_capabilities} of the catalog entry is a good start.
   * @return a builder
   */
  public static Builder builder(
      String providerIdentifier,
      ProviderCredentials credentials,
      List<JsonNode> allowedCapabilities) {
    return new Builder(providerIdentifier, credentials, allowedCapabilities);
  }

  /** Builder of {@link CreatePaymentProviderConfig}. */
  public static final class Builder extends Params.Builder<Builder, CreatePaymentProviderConfig> {
    private Builder(
        String providerIdentifier,
        ProviderCredentials credentials,
        List<JsonNode> allowedCapabilities) {
      set("provider_identifier", required(providerIdentifier, "providerIdentifier"));
      set("credentials", required(credentials, "credentials"));
      set("allowed_capabilities", required(allowedCapabilities, "allowedCapabilities"));
    }

    /**
     * Sets {@code name}: display name. Defaults to "unnamed provider config".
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
     * Sets {@code options}: non-secret provider settings, validated against its options schema.
     *
     * @param options the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder options(@Nullable Map<String, JsonNode> options) {
      return set("options", options);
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
    public CreatePaymentProviderConfig build() {
      return new CreatePaymentProviderConfig(this);
    }
  }
}
