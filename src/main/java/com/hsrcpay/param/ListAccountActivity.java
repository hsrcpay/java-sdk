package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.ActivityActorType;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Filters of {@code account().activity().list(...)}. */
public final class ListAccountActivity extends Params {
  private ListAccountActivity(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListAccountActivity} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListAccountActivity}
   */
  public static ListAccountActivity empty() {
    return builder().build();
  }

  /** Builder of {@link ListAccountActivity}. */
  public static final class Builder extends Params.Builder<Builder, ListAccountActivity> {
    private Builder() {}

    /**
     * Sets {@code actor_type} (sent in the query string): any of these actor types matches. Sent
     * comma-separated.
     *
     * @param actorType the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder actorType(@Nullable List<ActivityActorType> actorType) {
      return setQuery("actor_type", actorType);
    }

    /**
     * Sets {@code action}: exact action name, for example {@code payment_link.create}.
     *
     * @param action the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder action(@Nullable String action) {
      return set("action", action);
    }

    /**
     * Sets {@code resource_type}: only events of this resource type.
     *
     * @param resourceType the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder resourceType(@Nullable String resourceType) {
      return set("resource_type", resourceType);
    }

    /**
     * Sets {@code resource_id}: only events of this resource.
     *
     * @param resourceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder resourceId(@Nullable String resourceId) {
      return set("resource_id", resourceId);
    }

    /**
     * Sets {@code from}: from this moment, ISO 8601 with an offset, for example {@code
     * 2026-01-01T00:00:00Z}.
     *
     * @param from the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder from(@Nullable String from) {
      return set("from", from);
    }

    /**
     * Sets {@code to}: up to this moment, ISO 8601 with an offset.
     *
     * @param to the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder to(@Nullable String to) {
      return set("to", to);
    }

    /**
     * Sets {@code starting_after}: cursor: the {@code next_cursor} of the previous page.
     *
     * @param startingAfter the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder startingAfter(@Nullable String startingAfter) {
      return set("starting_after", startingAfter);
    }

    /**
     * Sets {@code limit}: number of events, 1 to 100. The API default is 50.
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    /**
     * Sets {@code actor_id}: only events of this actor, for example an API key id.
     *
     * @param actorId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder actorId(@Nullable String actorId) {
      return set("actor_id", actorId);
    }

    @Override
    public ListAccountActivity build() {
      return new ListAccountActivity(this);
    }
  }
}
