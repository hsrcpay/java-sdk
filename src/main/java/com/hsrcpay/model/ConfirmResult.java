package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * What a confirm did. A declined card is a successful call with {@code ok} {@code false}.
 *
 * @param ok {@code true} when the attempt succeeded, needs a customer step, is still processing or
 *     awaits review; {@code false} when it was declined or failed.
 * @param results Outcome of each provider attempt, as the provider adapter reported it.
 * @param latestResult Outcome of the last provider attempt, as the provider adapter reported it.
 * @param paymentNextAction What the customer does next, when the payment needs a customer step.
 * @param latestAttempt Outcome of the last attempt of this confirm: decline class and codes, and
 *     whether another confirm is worthwhile.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ConfirmResult(
    @JsonProperty(value = "ok", required = true) boolean ok,
    @JsonProperty("results") List<JsonNode> results,
    @JsonProperty("latestResult") @Nullable JsonNode latestResult,
    @JsonProperty("paymentNextAction") @Nullable NextAction paymentNextAction,
    @JsonProperty("latest_attempt") @Nullable ChargeAttempt latestAttempt) {

  /** Copies collections so the record stays immutable. */
  public ConfirmResult {
    results = Models.list(results);
  }

  /**
   * Starts a {@link ConfirmResult}.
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
    builder.ok = ok;
    builder.results = results;
    builder.latestResult = latestResult;
    builder.paymentNextAction = paymentNextAction;
    builder.latestAttempt = latestAttempt;
    return builder;
  }

  /** Builder of {@link ConfirmResult}. */
  public static final class Builder {
    private @Nullable Boolean ok;
    private @Nullable List<JsonNode> results;
    private @Nullable JsonNode latestResult;
    private @Nullable NextAction paymentNextAction;
    private @Nullable ChargeAttempt latestAttempt;

    private Builder() {}

    /**
     * Sets {@code ok}: {@code true} when the attempt succeeded, needs a customer step, is still
     * processing or awaits review; {@code false} when it was declined or failed.
     *
     * @param ok the value
     * @return this builder
     */
    public Builder ok(boolean ok) {
      this.ok = ok;
      return this;
    }

    /**
     * Sets {@code results}: outcome of each provider attempt, as the provider adapter reported it.
     *
     * @param results the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder results(@Nullable List<JsonNode> results) {
      this.results = results;
      return this;
    }

    /**
     * Sets {@code latestResult}: outcome of the last provider attempt, as the provider adapter
     * reported it.
     *
     * @param latestResult the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder latestResult(@Nullable JsonNode latestResult) {
      this.latestResult = latestResult;
      return this;
    }

    /**
     * Sets {@code paymentNextAction}: what the customer does next, when the payment needs a
     * customer step.
     *
     * @param paymentNextAction the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder paymentNextAction(@Nullable NextAction paymentNextAction) {
      this.paymentNextAction = paymentNextAction;
      return this;
    }

    /**
     * Sets {@code latestAttempt}: outcome of the last attempt of this confirm: decline class and
     * codes, and whether another confirm is worthwhile.
     *
     * @param latestAttempt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder latestAttempt(@Nullable ChargeAttempt latestAttempt) {
      this.latestAttempt = latestAttempt;
      return this;
    }

    /**
     * Builds the {@link ConfirmResult}.
     *
     * @return a new {@link ConfirmResult}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ConfirmResult build() {
      return new ConfirmResult(
          Models.required(ok, "ok"), results, latestResult, paymentNextAction, latestAttempt);
    }
  }
}
