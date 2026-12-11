package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Retries after a failed payment.
 *
 * @param retryScheduleDays Days to wait before each retry; the length is the retry count.
 * @param endAction What happens when every retry failed.
 * @param retryHardDeclines Whether hard declines (lost, stolen, closed card) are retried with the
 *     same card.
 * @param continueRenewalsWhilePastDue Whether renewal invoices are still created while a
 *     subscription is past due.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DunningSettings(
    @JsonProperty("retry_schedule_days") List<Integer> retryScheduleDays,
    @JsonProperty(value = "end_action", required = true) DunningEndAction endAction,
    @JsonProperty("retry_hard_declines") boolean retryHardDeclines,
    @JsonProperty("continue_renewals_while_past_due") boolean continueRenewalsWhilePastDue) {

  /** Copies collections so the record stays immutable. */
  public DunningSettings {
    retryScheduleDays = Models.list(retryScheduleDays);
  }

  /**
   * Starts a {@link DunningSettings}.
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
    builder.retryScheduleDays = retryScheduleDays;
    builder.endAction = endAction;
    builder.retryHardDeclines = retryHardDeclines;
    builder.continueRenewalsWhilePastDue = continueRenewalsWhilePastDue;
    return builder;
  }

  /** Builder of {@link DunningSettings}. */
  public static final class Builder {
    private @Nullable List<Integer> retryScheduleDays;
    private @Nullable DunningEndAction endAction;
    private @Nullable Boolean retryHardDeclines;
    private @Nullable Boolean continueRenewalsWhilePastDue;

    private Builder() {}

    /**
     * Sets {@code retryScheduleDays}: days to wait before each retry; the length is the retry
     * count.
     *
     * @param retryScheduleDays the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder retryScheduleDays(@Nullable List<Integer> retryScheduleDays) {
      this.retryScheduleDays = retryScheduleDays;
      return this;
    }

    /**
     * Sets {@code endAction}: what happens when every retry failed.
     *
     * @param endAction the value
     * @return this builder
     */
    public Builder endAction(@Nullable DunningEndAction endAction) {
      this.endAction = endAction;
      return this;
    }

    /**
     * Sets {@code retryHardDeclines}: whether hard declines (lost, stolen, closed card) are retried
     * with the same card.
     *
     * @param retryHardDeclines the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder retryHardDeclines(@Nullable Boolean retryHardDeclines) {
      this.retryHardDeclines = retryHardDeclines;
      return this;
    }

    /**
     * Sets {@code continueRenewalsWhilePastDue}: whether renewal invoices are still created while a
     * subscription is past due.
     *
     * @param continueRenewalsWhilePastDue the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder continueRenewalsWhilePastDue(@Nullable Boolean continueRenewalsWhilePastDue) {
      this.continueRenewalsWhilePastDue = continueRenewalsWhilePastDue;
      return this;
    }

    /**
     * Builds the {@link DunningSettings}.
     *
     * @return a new {@link DunningSettings}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public DunningSettings build() {
      return new DunningSettings(
          retryScheduleDays,
          Models.required(endAction, "endAction"),
          retryHardDeclines == null ? false : retryHardDeclines,
          continueRenewalsWhilePastDue == null ? false : continueRenewalsWhilePastDue);
    }
  }
}
