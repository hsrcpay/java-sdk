package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A payment and everything its charge attempts used.
 *
 * @param payment The payment.
 * @param paymentMethods Payment methods used by the attempts.
 * @param paymentProviderConfigs Provider configs used by the attempts.
 * @param paymentProviders Providers used by the attempts.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Transaction(
    @JsonProperty(value = "payment", required = true) Payment payment,
    @JsonProperty("payment_methods") List<JsonNode> paymentMethods,
    @JsonProperty("payment_provider_configs")
        List<TransactionProviderConfig> paymentProviderConfigs,
    @JsonProperty("payment_providers") List<TransactionProvider> paymentProviders) {

  /** Copies collections so the record stays immutable. */
  public Transaction {
    paymentMethods = Models.list(paymentMethods);
    paymentProviderConfigs = Models.list(paymentProviderConfigs);
    paymentProviders = Models.list(paymentProviders);
  }

  /**
   * Starts a {@link Transaction}.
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
    builder.payment = payment;
    builder.paymentMethods = paymentMethods;
    builder.paymentProviderConfigs = paymentProviderConfigs;
    builder.paymentProviders = paymentProviders;
    return builder;
  }

  /** Builder of {@link Transaction}. */
  public static final class Builder {
    private @Nullable Payment payment;
    private @Nullable List<JsonNode> paymentMethods;
    private @Nullable List<TransactionProviderConfig> paymentProviderConfigs;
    private @Nullable List<TransactionProvider> paymentProviders;

    private Builder() {}

    /**
     * Sets {@code payment}: the payment.
     *
     * @param payment the value
     * @return this builder
     */
    public Builder payment(@Nullable Payment payment) {
      this.payment = payment;
      return this;
    }

    /**
     * Sets {@code paymentMethods}: payment methods used by the attempts.
     *
     * @param paymentMethods the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentMethods(@Nullable List<JsonNode> paymentMethods) {
      this.paymentMethods = paymentMethods;
      return this;
    }

    /**
     * Sets {@code paymentProviderConfigs}: provider configs used by the attempts.
     *
     * @param paymentProviderConfigs the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentProviderConfigs(
        @Nullable List<TransactionProviderConfig> paymentProviderConfigs) {
      this.paymentProviderConfigs = paymentProviderConfigs;
      return this;
    }

    /**
     * Sets {@code paymentProviders}: providers used by the attempts.
     *
     * @param paymentProviders the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentProviders(@Nullable List<TransactionProvider> paymentProviders) {
      this.paymentProviders = paymentProviders;
      return this;
    }

    /**
     * Builds the {@link Transaction}.
     *
     * @return a new {@link Transaction}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public Transaction build() {
      return new Transaction(
          Models.required(payment, "payment"),
          paymentMethods,
          paymentProviderConfigs,
          paymentProviders);
    }
  }
}
