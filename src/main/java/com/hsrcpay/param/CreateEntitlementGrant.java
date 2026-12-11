package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.EntitlementValue;
import com.hsrcpay.model.GrantMode;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code customers().entitlements().grants().create(...)}. */
public final class CreateEntitlementGrant extends Params {
  private CreateEntitlementGrant(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateEntitlementGrant} from its required fields.
   *
   * @param featureId Feature to grant.
   * @param value The value to grant. Its kind must match the feature's type.
   * @return a builder
   */
  public static Builder builder(String featureId, EntitlementValue value) {
    return new Builder(featureId, value);
  }

  /** Builder of {@link CreateEntitlementGrant}. */
  public static final class Builder extends Params.Builder<Builder, CreateEntitlementGrant> {
    private Builder(String featureId, EntitlementValue value) {
      set("feature_id", required(featureId, "featureId"));
      set("value", required(value, "value"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account of the customer. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code mode}: how the grant combines with subscription entitlements. Defaults to {@code
     * add}.
     *
     * @param mode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder mode(@Nullable GrantMode mode) {
      return set("mode", mode);
    }

    /**
     * Sets {@code reason}: why the grant is made.
     *
     * @param reason the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder reason(@Nullable String reason) {
      return set("reason", reason);
    }

    /**
     * Sets {@code starts_at}: when the grant starts, ISO 8601. Defaults to now.
     *
     * @param startsAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder startsAt(@Nullable String startsAt) {
      return set("starts_at", startsAt);
    }

    /**
     * Sets {@code expires_at}: when the grant ends, ISO 8601; must be after {@code starts_at}.
     * Defaults to open-ended.
     *
     * @param expiresAt the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expiresAt(@Nullable String expiresAt) {
      return set("expires_at", expiresAt);
    }

    @Override
    public CreateEntitlementGrant build() {
      return new CreateEntitlementGrant(this);
    }
  }
}
