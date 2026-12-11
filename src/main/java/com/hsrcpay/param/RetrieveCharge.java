package com.hsrcpay.param;

import com.hsrcpay.Params;
import org.jspecify.annotations.Nullable;

/** Options of {@code charges().retrieveWith(...)}. */
public final class RetrieveCharge extends Params {
  private RetrieveCharge(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link RetrieveCharge} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link RetrieveCharge}
   */
  public static RetrieveCharge empty() {
    return builder().build();
  }

  /** Builder of {@link RetrieveCharge}. */
  public static final class Builder extends Params.Builder<Builder, RetrieveCharge> {
    private Builder() {}

    /**
     * Sets {@code include_attempt_details}: embed {@code attempt_details}: the authorizations,
     * captures and 3D Secure challenges of the attempt.
     *
     * @param includeAttemptDetails the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder includeAttemptDetails(@Nullable Boolean includeAttemptDetails) {
      return set("include_attempt_details", includeAttemptDetails);
    }

    @Override
    public RetrieveCharge build() {
      return new RetrieveCharge(this);
    }
  }
}
