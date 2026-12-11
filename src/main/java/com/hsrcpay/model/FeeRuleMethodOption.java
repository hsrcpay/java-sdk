package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * One method a fee rule can match.
 *
 * @param methodKey Method key, for example {@code card:visa}.
 * @param label Readable name.
 * @param kind Kind of the method.
 * @param supportsInstallments Whether the method offers installments.
 * @param installmentCounts Installment counts the method offers.
 * @param cardOriginApplicable Whether {@code card_origin} applies to the method.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record FeeRuleMethodOption(
    @JsonProperty(value = "method_key", required = true) String methodKey,
    @JsonProperty(value = "label", required = true) String label,
    @JsonProperty(value = "kind", required = true) MethodKind kind,
    @JsonProperty("supports_installments") boolean supportsInstallments,
    @JsonProperty("installment_counts") List<Integer> installmentCounts,
    @JsonProperty("card_origin_applicable") boolean cardOriginApplicable) {

  /** Copies collections so the record stays immutable. */
  public FeeRuleMethodOption {
    installmentCounts = Models.list(installmentCounts);
  }

  /**
   * Starts a {@link FeeRuleMethodOption}.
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
    builder.label = label;
    builder.kind = kind;
    builder.supportsInstallments = supportsInstallments;
    builder.installmentCounts = installmentCounts;
    builder.cardOriginApplicable = cardOriginApplicable;
    return builder;
  }

  /** Builder of {@link FeeRuleMethodOption}. */
  public static final class Builder {
    private @Nullable String methodKey;
    private @Nullable String label;
    private @Nullable MethodKind kind;
    private @Nullable Boolean supportsInstallments;
    private @Nullable List<Integer> installmentCounts;
    private @Nullable Boolean cardOriginApplicable;

    private Builder() {}

    /**
     * Sets {@code methodKey}: method key, for example {@code card:visa}.
     *
     * @param methodKey the value
     * @return this builder
     */
    public Builder methodKey(@Nullable String methodKey) {
      this.methodKey = methodKey;
      return this;
    }

    /**
     * Sets {@code label}: readable name.
     *
     * @param label the value
     * @return this builder
     */
    public Builder label(@Nullable String label) {
      this.label = label;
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
     * Sets {@code supportsInstallments}: whether the method offers installments.
     *
     * @param supportsInstallments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder supportsInstallments(@Nullable Boolean supportsInstallments) {
      this.supportsInstallments = supportsInstallments;
      return this;
    }

    /**
     * Sets {@code installmentCounts}: installment counts the method offers.
     *
     * @param installmentCounts the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installmentCounts(@Nullable List<Integer> installmentCounts) {
      this.installmentCounts = installmentCounts;
      return this;
    }

    /**
     * Sets {@code cardOriginApplicable}: whether {@code card_origin} applies to the method.
     *
     * @param cardOriginApplicable the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cardOriginApplicable(@Nullable Boolean cardOriginApplicable) {
      this.cardOriginApplicable = cardOriginApplicable;
      return this;
    }

    /**
     * Builds the {@link FeeRuleMethodOption}.
     *
     * @return a new {@link FeeRuleMethodOption}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public FeeRuleMethodOption build() {
      return new FeeRuleMethodOption(
          Models.required(methodKey, "methodKey"),
          Models.required(label, "label"),
          Models.required(kind, "kind"),
          supportsInstallments == null ? false : supportsInstallments,
          installmentCounts,
          cardOriginApplicable == null ? false : cardOriginApplicable);
    }
  }
}
