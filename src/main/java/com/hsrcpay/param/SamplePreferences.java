package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CaptureMethod;
import com.hsrcpay.model.CardAuthentication;
import com.hsrcpay.model.Channel;
import com.hsrcpay.model.MethodKind;
import com.hsrcpay.model.Reuse;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Preferences of a sample payment. */
public final class SamplePreferences extends Params {
  private SamplePreferences(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SamplePreferences} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link SamplePreferences}
   */
  public static SamplePreferences empty() {
    return builder().build();
  }

  /** Builder of {@link SamplePreferences}. */
  public static final class Builder extends Params.Builder<Builder, SamplePreferences> {
    private Builder() {}

    /**
     * Sets {@code method_kinds}: allowed method kinds.
     *
     * @param methodKinds the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKinds(@Nullable List<MethodKind> methodKinds) {
      return set("method_kinds", methodKinds);
    }

    /**
     * Sets {@code capture}: capture (default {@code automatic}).
     *
     * @param capture the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder capture(@Nullable CaptureMethod capture) {
      return set("capture", capture);
    }

    /**
     * Sets {@code card_authentication}: card authentication (default {@code automatic}).
     *
     * @param cardAuthentication the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cardAuthentication(@Nullable CardAuthentication cardAuthentication) {
      return set("card_authentication", cardAuthentication);
    }

    /**
     * Sets {@code reuse}: who initiates a payment with a saved method.
     *
     * @param reuse the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reuse(@Nullable Reuse reuse) {
      return set("reuse", reuse);
    }

    /**
     * Sets {@code channel}: where the customer pays.
     *
     * @param channel the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder channel(@Nullable Channel channel) {
      return set("channel", channel);
    }

    /**
     * Sets {@code config_ids}: pinned provider configs.
     *
     * @param configIds the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder configIds(@Nullable List<String> configIds) {
      return set("config_ids", configIds);
    }

    @Override
    public SamplePreferences build() {
      return new SamplePreferences(this);
    }
  }
}
