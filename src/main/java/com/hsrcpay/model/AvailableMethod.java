package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * One payment method a payment can be paid with.
 *
 * @param methodKey Method key, for example {@code card:visa} or {@code wallet:cash_app_pay}.
 * @param kind Kind of the method.
 * @param label Display name, for example {@code Cash App Pay}.
 * @param customerActions What the customer may have to do.
 * @param customerCountries Customer countries (ISO 3166-1 alpha-2) the method is limited to; {@code
 *     null} for any country.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AvailableMethod(
    @JsonProperty(value = "method_key", required = true) String methodKey,
    @JsonProperty(value = "kind", required = true) MethodKind kind,
    @JsonProperty(value = "label", required = true) String label,
    @JsonProperty("customer_actions") List<CustomerAction> customerActions,
    @JsonProperty("customer_countries") List<String> customerCountries) {

  /** Copies collections so the record stays immutable. */
  public AvailableMethod {
    customerActions = Models.list(customerActions);
    customerCountries = Models.list(customerCountries);
  }

  /**
   * Starts a {@link AvailableMethod}.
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
    builder.methodKey = methodKey;
    builder.kind = kind;
    builder.label = label;
    builder.customerActions = customerActions;
    builder.customerCountries = customerCountries;
    return builder;
  }

  /** Builder of {@link AvailableMethod}. */
  public static final class Builder {
    private @Nullable String methodKey;
    private @Nullable MethodKind kind;
    private @Nullable String label;
    private @Nullable List<CustomerAction> customerActions;
    private @Nullable List<String> customerCountries;

    private Builder() {}

    /**
     * Sets {@code methodKey}: method key, for example {@code card:visa} or {@code
     * wallet:cash_app_pay}.
     *
     * @param methodKey the value
     * @return this builder
     */
    public Builder methodKey(@Nullable String methodKey) {
      this.methodKey = methodKey;
      return this;
    }

    /**
     * Sets {@code kind}: kind of the method.
     *
     * @param kind the value
     * @return this builder
     */
    public Builder kind(@Nullable MethodKind kind) {
      this.kind = kind;
      return this;
    }

    /**
     * Sets {@code label}: display name, for example {@code Cash App Pay}.
     *
     * @param label the value
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
      return this;
    }

    /**
     * Sets {@code customerActions}: what the customer may have to do.
     *
     * @param customerActions the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerActions(@Nullable List<CustomerAction> customerActions) {
      this.customerActions = customerActions;
      return this;
    }

    /**
     * Sets {@code customerCountries}: customer countries (ISO 3166-1 alpha-2) the method is limited
     * to; {@code null} for any country.
     *
     * @param customerCountries the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerCountries(@Nullable List<String> customerCountries) {
      this.customerCountries = customerCountries;
      return this;
    }

    /**
     * Builds the {@link AvailableMethod}.
     *
     * @return a new {@link AvailableMethod}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public AvailableMethod build() {
      return new AvailableMethod(
          Models.required(methodKey, "methodKey"),
          Models.required(kind, "kind"),
          Models.required(label, "label"),
          customerActions,
          customerCountries);
    }
  }
}
