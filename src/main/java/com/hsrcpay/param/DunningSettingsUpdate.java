package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.DunningEndAction;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Changes of the {@code dunning} section. */
public final class DunningSettingsUpdate extends Params {
  private DunningSettingsUpdate(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link DunningSettingsUpdate} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link DunningSettingsUpdate}
   */
  public static DunningSettingsUpdate empty() {
    return builder().build();
  }

  /** Builder of {@link DunningSettingsUpdate}. */
  public static final class Builder extends Params.Builder<Builder, DunningSettingsUpdate> {
    private Builder() {}

    /**
     * Sets {@code retry_schedule_days}: days to wait before each retry (up to 8 entries, each 1 to
     * 60); the length is the retry count.
     *
     * @param retryScheduleDays the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder retryScheduleDays(@Nullable List<Integer> retryScheduleDays) {
      return set("retry_schedule_days", retryScheduleDays);
    }

    /**
     * Sets {@code end_action}: what happens when every retry failed.
     *
     * @param endAction the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder endAction(@Nullable DunningEndAction endAction) {
      return set("end_action", endAction);
    }

    /**
     * Sets {@code retry_hard_declines}: whether hard declines are retried with the same card.
     *
     * @param retryHardDeclines the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder retryHardDeclines(@Nullable Boolean retryHardDeclines) {
      return set("retry_hard_declines", retryHardDeclines);
    }

    /**
     * Sets {@code continue_renewals_while_past_due}: whether renewal invoices are still created
     * while a subscription is past due.
     *
     * @param continueRenewalsWhilePastDue the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder continueRenewalsWhilePastDue(@Nullable Boolean continueRenewalsWhilePastDue) {
      return set("continue_renewals_while_past_due", continueRenewalsWhilePastDue);
    }

    @Override
    public DunningSettingsUpdate build() {
      return new DunningSettingsUpdate(this);
    }
  }
}
