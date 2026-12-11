package com.hsrcpay.param;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.Params;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code account().settings().update(...)}. */
public final class UpdateAccountSettings extends Params {
  private UpdateAccountSettings(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateAccountSettings} from its required fields.
   *
   * @param changes Setting key to new value. {@code Value.Null} resets the key to its default. All
   *     or nothing.
   * @return a builder
   */
  public static Builder builder(Map<String, JsonNode> changes) {
    return new Builder(changes);
  }

  /** Builder of {@link UpdateAccountSettings}. */
  public static final class Builder extends Params.Builder<Builder, UpdateAccountSettings> {
    private Builder(Map<String, JsonNode> changes) {
      set("changes", required(changes, "changes"));
    }

    /**
     * Sets {@code expected}: setting key to the {@code updated_at} you last read ({@code null} when
     * it was not overridden). A mismatch fails with 409 {@code setting_conflict}.
     *
     * @param expected the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expected(@Nullable Map<String, String> expected) {
      return set("expected", expected);
    }

    @Override
    public UpdateAccountSettings build() {
      return new UpdateAccountSettings(this);
    }
  }
}
