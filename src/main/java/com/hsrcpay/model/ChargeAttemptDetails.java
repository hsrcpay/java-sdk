package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Provider records of one attempt.
 *
 * @param authorizations Authorizations.
 * @param captures Captures.
 * @param threeDsChallenges 3D Secure challenges.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ChargeAttemptDetails(
    @JsonProperty("authorizations") List<ChargeAuthorization> authorizations,
    @JsonProperty("captures") List<ChargeCapture> captures,
    @JsonProperty("three_ds_challenges") List<ThreeDsChallenge> threeDsChallenges) {

  /** Copies collections so the record stays immutable. */
  public ChargeAttemptDetails {
    authorizations = Models.list(authorizations);
    captures = Models.list(captures);
    threeDsChallenges = Models.list(threeDsChallenges);
  }

  /**
   * Starts a {@link ChargeAttemptDetails}.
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
    builder.authorizations = authorizations;
    builder.captures = captures;
    builder.threeDsChallenges = threeDsChallenges;
    return builder;
  }

  /** Builder of {@link ChargeAttemptDetails}. */
  public static final class Builder {
    private @Nullable List<ChargeAuthorization> authorizations;
    private @Nullable List<ChargeCapture> captures;
    private @Nullable List<ThreeDsChallenge> threeDsChallenges;

    private Builder() {}

    /**
     * Sets {@code authorizations}: authorizations.
     *
     * @param authorizations the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder authorizations(@Nullable List<ChargeAuthorization> authorizations) {
      this.authorizations = authorizations;
      return this;
    }

    /**
     * Sets {@code captures}: captures.
     *
     * @param captures the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder captures(@Nullable List<ChargeCapture> captures) {
      this.captures = captures;
      return this;
    }

    /**
     * Sets {@code threeDsChallenges}: 3D Secure challenges.
     *
     * @param threeDsChallenges the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder threeDsChallenges(@Nullable List<ThreeDsChallenge> threeDsChallenges) {
      this.threeDsChallenges = threeDsChallenges;
      return this;
    }

    /**
     * Builds the {@link ChargeAttemptDetails}.
     *
     * @return a new {@link ChargeAttemptDetails}
     */
    public ChargeAttemptDetails build() {
      return new ChargeAttemptDetails(authorizations, captures, threeDsChallenges);
    }
  }
}
