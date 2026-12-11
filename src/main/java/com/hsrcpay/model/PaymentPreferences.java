package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * What a payment asks for. Every field is optional.
 *
 * <p>On {@code create} it sets the payment's preferences; on {@code confirm} it overrides them for
 * that confirm, and the fields left out keep the payment's value. Also read back on {@code
 * Payment.preferences()}.
 *
 * @param methodKinds Allowed method kinds; unset means every kind the account can use.
 * @param capture {@code automatic} (default) captures on success, {@code manual} only authorizes.
 *     Installments need {@code automatic}.
 * @param card Card options.
 * @param reuse Who initiates a payment with a saved method.
 * @param channel Where the customer pays; picks a redirect or a QR code for wallets.
 * @param configIds Pins these provider configs, in order; the routing policy is skipped.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentPreferences(
    @JsonProperty("methodKinds") @Nullable List<MethodKind> methodKinds,
    @JsonProperty("capture") @Nullable CaptureMethod capture,
    @JsonProperty("card") @Nullable CardPreferences card,
    @JsonProperty("reuse") @Nullable Reuse reuse,
    @JsonProperty("channel") @Nullable Channel channel,
    @JsonProperty("configIds") @Nullable List<String> configIds) {

  /** Copies collections so the record stays immutable. */
  public PaymentPreferences {
    methodKinds = methodKinds == null ? null : Models.list(methodKinds);
    configIds = configIds == null ? null : Models.list(configIds);
  }

  /**
   * Starts a {@link PaymentPreferences}.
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
    builder.methodKinds = methodKinds;
    builder.capture = capture;
    builder.card = card;
    builder.reuse = reuse;
    builder.channel = channel;
    builder.configIds = configIds;
    return builder;
  }

  /** Builder of {@link PaymentPreferences}. */
  public static final class Builder {
    private @Nullable List<MethodKind> methodKinds;
    private @Nullable CaptureMethod capture;
    private @Nullable CardPreferences card;
    private @Nullable Reuse reuse;
    private @Nullable Channel channel;
    private @Nullable List<String> configIds;

    private Builder() {}

    /**
     * Sets {@code methodKinds}: allowed method kinds; unset means every kind the account can use.
     *
     * @param methodKinds the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKinds(@Nullable List<MethodKind> methodKinds) {
      this.methodKinds = methodKinds;
      return this;
    }

    /**
     * Sets {@code capture}: {@code automatic} (default) captures on success, {@code manual} only
     * authorizes. Installments need {@code automatic}.
     *
     * @param capture the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder capture(@Nullable CaptureMethod capture) {
      this.capture = capture;
      return this;
    }

    /**
     * Sets {@code card}: card options.
     *
     * @param card the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder card(@Nullable CardPreferences card) {
      this.card = card;
      return this;
    }

    /**
     * Sets {@code reuse}: who initiates a payment with a saved method.
     *
     * @param reuse the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reuse(@Nullable Reuse reuse) {
      this.reuse = reuse;
      return this;
    }

    /**
     * Sets {@code channel}: where the customer pays; picks a redirect or a QR code for wallets.
     *
     * @param channel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder channel(@Nullable Channel channel) {
      this.channel = channel;
      return this;
    }

    /**
     * Sets {@code configIds}: pins these provider configs, in order; the routing policy is skipped.
     *
     * @param configIds the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder configIds(@Nullable List<String> configIds) {
      this.configIds = configIds;
      return this;
    }

    /**
     * Builds the {@link PaymentPreferences}.
     *
     * @return a new {@link PaymentPreferences}
     */
    public PaymentPreferences build() {
      return new PaymentPreferences(methodKinds, capture, card, reuse, channel, configIds);
    }
  }
}
