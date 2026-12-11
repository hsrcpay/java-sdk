package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Filters of {@code account().settings().audit(...)}. */
public final class ListSettingsAudit extends Params {
  private ListSettingsAudit(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListSettingsAudit} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListSettingsAudit}
   */
  public static ListSettingsAudit empty() {
    return builder().build();
  }

  /** Builder of {@link ListSettingsAudit}. */
  public static final class Builder extends Params.Builder<Builder, ListSettingsAudit> {
    private Builder() {}

    /**
     * Sets {@code key}: only entries of this setting key.
     *
     * @param key the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder key(@Nullable String key) {
      return set("key", key);
    }

    /**
     * Sets {@code limit}: number of entries, 1 to 100.
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    /**
     * Sets {@code starting_after}: cursor: the {@code id} of the last entry of the previous call.
     *
     * @param startingAfter the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder startingAfter(@Nullable String startingAfter) {
      return set("starting_after", startingAfter);
    }

    @Override
    public ListSettingsAudit build() {
      return new ListSettingsAudit(this);
    }
  }
}
