package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code payments().timeline(...)}. */
public final class ListTimeline extends Params {
  private ListTimeline(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListTimeline} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListTimeline}
   */
  public static ListTimeline empty() {
    return builder().build();
  }

  /** Builder of {@link ListTimeline}. */
  public static final class Builder extends Params.Builder<Builder, ListTimeline> {
    private Builder() {}

    /**
     * Sets {@code limit}: entries per page, 1 to 100 (default 50).
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    /**
     * Sets {@code starting_after}: entry id the page starts after (the cursor).
     *
     * @param startingAfter the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder startingAfter(@Nullable String startingAfter) {
      return set("starting_after", startingAfter);
    }

    @Override
    public ListTimeline build() {
      return new ListTimeline(this);
    }
  }
}
