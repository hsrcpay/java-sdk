package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * Records a timeline entry is about.
 *
 * @param chargeId Charge id.
 * @param attemptNo Attempt number.
 * @param routingPlanId Routing plan id.
 * @param ingestEventId Id of the ingested provider event.
 * @param providerIdentifier Provider, for example {@code stripe}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record TimelineRefs(
    @JsonProperty("charge_id") @Nullable String chargeId,
    @JsonProperty("attempt_no") @Nullable Integer attemptNo,
    @JsonProperty("routing_plan_id") @Nullable String routingPlanId,
    @JsonProperty("ingest_event_id") @Nullable String ingestEventId,
    @JsonProperty("provider_identifier") @Nullable String providerIdentifier) {

  /**
   * Starts a {@link TimelineRefs}.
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
    builder.chargeId = chargeId;
    builder.attemptNo = attemptNo;
    builder.routingPlanId = routingPlanId;
    builder.ingestEventId = ingestEventId;
    builder.providerIdentifier = providerIdentifier;
    return builder;
  }

  /** Builder of {@link TimelineRefs}. */
  public static final class Builder {
    private @Nullable String chargeId;
    private @Nullable Integer attemptNo;
    private @Nullable String routingPlanId;
    private @Nullable String ingestEventId;
    private @Nullable String providerIdentifier;

    private Builder() {}

    /**
     * Sets {@code chargeId}: charge id.
     *
     * @param chargeId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder chargeId(@Nullable String chargeId) {
      this.chargeId = chargeId;
      return this;
    }

    /**
     * Sets {@code attemptNo}: attempt number.
     *
     * @param attemptNo the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder attemptNo(@Nullable Integer attemptNo) {
      this.attemptNo = attemptNo;
      return this;
    }

    /**
     * Sets {@code routingPlanId}: routing plan id.
     *
     * @param routingPlanId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder routingPlanId(@Nullable String routingPlanId) {
      this.routingPlanId = routingPlanId;
      return this;
    }

    /**
     * Sets {@code ingestEventId}: id of the ingested provider event.
     *
     * @param ingestEventId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder ingestEventId(@Nullable String ingestEventId) {
      this.ingestEventId = ingestEventId;
      return this;
    }

    /**
     * Sets {@code providerIdentifier}: provider, for example {@code stripe}.
     *
     * @param providerIdentifier the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder providerIdentifier(@Nullable String providerIdentifier) {
      this.providerIdentifier = providerIdentifier;
      return this;
    }

    /**
     * Builds the {@link TimelineRefs}.
     *
     * @return a new {@link TimelineRefs}
     */
    public TimelineRefs build() {
      return new TimelineRefs(
          chargeId, attemptNo, routingPlanId, ingestEventId, providerIdentifier);
    }
  }
}
