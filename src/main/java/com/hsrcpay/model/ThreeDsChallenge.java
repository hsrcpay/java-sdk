package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A 3D Secure challenge of an attempt.
 *
 * @param id Record id.
 * @param paymentId Payment id.
 * @param chargeId Charge id.
 * @param status Status of the challenge.
 * @param errorCode Error code.
 * @param errorMessage Error message.
 * @param hsrcpayComment Note added by HSRCPay.
 * @param providerReference The provider's reference.
 * @param eci Electronic commerce indicator.
 * @param cavv Cardholder authentication verification value.
 * @param xid 3D Secure 1 transaction id.
 * @param mdStatus MD status.
 * @param transactionId Transaction id (the {@code xid}).
 * @param dsTransId Directory server transaction id.
 * @param acsTransId ACS transaction id.
 * @param threeDsVersion 3D Secure version.
 * @param transStatus Transaction status.
 * @param authenticationValue Authentication value.
 * @param liabilityShift Whether the liability shifted to the issuer.
 * @param enrolled Enrollment status.
 * @param createdAt When the record was created, ISO 8601.
 * @param updatedAt When the record last changed, ISO 8601.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ThreeDsChallenge(
    @JsonProperty(value = "id", required = true) String id,
    @JsonProperty(value = "payment_id", required = true) String paymentId,
    @JsonProperty(value = "charge_id", required = true) String chargeId,
    @JsonProperty(value = "status", required = true) ThreeDsChallengeStatus status,
    @JsonProperty("error_code") @Nullable String errorCode,
    @JsonProperty("error_message") @Nullable String errorMessage,
    @JsonProperty("hsrcpay_comment") @Nullable String hsrcpayComment,
    @JsonProperty("provider_reference") @Nullable String providerReference,
    @JsonProperty("eci") @Nullable String eci,
    @JsonProperty("cavv") @Nullable String cavv,
    @JsonProperty("xid") @Nullable String xid,
    @JsonProperty("md_status") @Nullable String mdStatus,
    @JsonProperty("transaction_id") @Nullable String transactionId,
    @JsonProperty("ds_trans_id") @Nullable String dsTransId,
    @JsonProperty("acs_trans_id") @Nullable String acsTransId,
    @JsonProperty("three_ds_version") @Nullable String threeDsVersion,
    @JsonProperty("trans_status") @Nullable String transStatus,
    @JsonProperty("authentication_value") @Nullable String authenticationValue,
    @JsonProperty("liability_shift") @Nullable Boolean liabilityShift,
    @JsonProperty("enrolled") @Nullable String enrolled,
    @JsonProperty(value = "created_at", required = true) String createdAt,
    @JsonProperty(value = "updated_at", required = true) String updatedAt) {

  /**
   * 3D Secure fields. The API sends them at the top level of this object.
   *
   * @return the threeDs fields as one value
   */
  public ThreeDsData threeDs() {
    return new ThreeDsData(
        eci,
        cavv,
        xid,
        mdStatus,
        transactionId,
        dsTransId,
        acsTransId,
        threeDsVersion,
        transStatus,
        authenticationValue,
        liabilityShift,
        enrolled);
  }

  /**
   * Starts a {@link ThreeDsChallenge}.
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
    builder.id = id;
    builder.paymentId = paymentId;
    builder.chargeId = chargeId;
    builder.status = status;
    builder.errorCode = errorCode;
    builder.errorMessage = errorMessage;
    builder.hsrcpayComment = hsrcpayComment;
    builder.providerReference = providerReference;
    builder.eci = eci;
    builder.cavv = cavv;
    builder.xid = xid;
    builder.mdStatus = mdStatus;
    builder.transactionId = transactionId;
    builder.dsTransId = dsTransId;
    builder.acsTransId = acsTransId;
    builder.threeDsVersion = threeDsVersion;
    builder.transStatus = transStatus;
    builder.authenticationValue = authenticationValue;
    builder.liabilityShift = liabilityShift;
    builder.enrolled = enrolled;
    builder.createdAt = createdAt;
    builder.updatedAt = updatedAt;
    return builder;
  }

  /** Builder of {@link ThreeDsChallenge}. */
  public static final class Builder {
    private @Nullable String id;
    private @Nullable String paymentId;
    private @Nullable String chargeId;
    private @Nullable ThreeDsChallengeStatus status;
    private @Nullable String errorCode;
    private @Nullable String errorMessage;
    private @Nullable String hsrcpayComment;
    private @Nullable String providerReference;
    private @Nullable String eci;
    private @Nullable String cavv;
    private @Nullable String xid;
    private @Nullable String mdStatus;
    private @Nullable String transactionId;
    private @Nullable String dsTransId;
    private @Nullable String acsTransId;
    private @Nullable String threeDsVersion;
    private @Nullable String transStatus;
    private @Nullable String authenticationValue;
    private @Nullable Boolean liabilityShift;
    private @Nullable String enrolled;
    private @Nullable String createdAt;
    private @Nullable String updatedAt;

    private Builder() {}

    /**
     * Sets {@code id}: record id.
     *
     * @param id the value
     * @return this builder
     */
    public Builder id(@Nullable String id) {
      this.id = id;
      return this;
    }

    /**
     * Sets {@code paymentId}: payment id.
     *
     * @param paymentId the value
     * @return this builder
     */
    public Builder paymentId(@Nullable String paymentId) {
      this.paymentId = paymentId;
      return this;
    }

    /**
     * Sets {@code chargeId}: charge id.
     *
     * @param chargeId the value
     * @return this builder
     */
    public Builder chargeId(@Nullable String chargeId) {
      this.chargeId = chargeId;
      return this;
    }

    /**
     * Sets {@code status}: status of the challenge.
     *
     * @param status the value
     * @return this builder
     */
    public Builder status(@Nullable ThreeDsChallengeStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Sets {@code errorCode}: error code.
     *
     * @param errorCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder errorCode(@Nullable String errorCode) {
      this.errorCode = errorCode;
      return this;
    }

    /**
     * Sets {@code errorMessage}: error message.
     *
     * @param errorMessage the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder errorMessage(@Nullable String errorMessage) {
      this.errorMessage = errorMessage;
      return this;
    }

    /**
     * Sets {@code hsrcpayComment}: note added by HSRCPay.
     *
     * @param hsrcpayComment the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder hsrcpayComment(@Nullable String hsrcpayComment) {
      this.hsrcpayComment = hsrcpayComment;
      return this;
    }

    /**
     * Sets {@code providerReference}: the provider's reference.
     *
     * @param providerReference the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder providerReference(@Nullable String providerReference) {
      this.providerReference = providerReference;
      return this;
    }

    /**
     * Sets {@code eci}: electronic commerce indicator.
     *
     * @param eci the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder eci(@Nullable String eci) {
      this.eci = eci;
      return this;
    }

    /**
     * Sets {@code cavv}: cardholder authentication verification value.
     *
     * @param cavv the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder cavv(@Nullable String cavv) {
      this.cavv = cavv;
      return this;
    }

    /**
     * Sets {@code xid}: 3D Secure 1 transaction id.
     *
     * @param xid the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder xid(@Nullable String xid) {
      this.xid = xid;
      return this;
    }

    /**
     * Sets {@code mdStatus}: MD status.
     *
     * @param mdStatus the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder mdStatus(@Nullable String mdStatus) {
      this.mdStatus = mdStatus;
      return this;
    }

    /**
     * Sets {@code transactionId}: transaction id (the {@code xid}).
     *
     * @param transactionId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder transactionId(@Nullable String transactionId) {
      this.transactionId = transactionId;
      return this;
    }

    /**
     * Sets {@code dsTransId}: directory server transaction id.
     *
     * @param dsTransId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder dsTransId(@Nullable String dsTransId) {
      this.dsTransId = dsTransId;
      return this;
    }

    /**
     * Sets {@code acsTransId}: ACS transaction id.
     *
     * @param acsTransId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder acsTransId(@Nullable String acsTransId) {
      this.acsTransId = acsTransId;
      return this;
    }

    /**
     * Sets {@code threeDsVersion}: 3D Secure version.
     *
     * @param threeDsVersion the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder threeDsVersion(@Nullable String threeDsVersion) {
      this.threeDsVersion = threeDsVersion;
      return this;
    }

    /**
     * Sets {@code transStatus}: transaction status.
     *
     * @param transStatus the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder transStatus(@Nullable String transStatus) {
      this.transStatus = transStatus;
      return this;
    }

    /**
     * Sets {@code authenticationValue}: authentication value.
     *
     * @param authenticationValue the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder authenticationValue(@Nullable String authenticationValue) {
      this.authenticationValue = authenticationValue;
      return this;
    }

    /**
     * Sets {@code liabilityShift}: whether the liability shifted to the issuer.
     *
     * @param liabilityShift the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder liabilityShift(@Nullable Boolean liabilityShift) {
      this.liabilityShift = liabilityShift;
      return this;
    }

    /**
     * Sets {@code enrolled}: enrollment status.
     *
     * @param enrolled the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder enrolled(@Nullable String enrolled) {
      this.enrolled = enrolled;
      return this;
    }

    /**
     * Sets {@code createdAt}: when the record was created, ISO 8601.
     *
     * @param createdAt the value
     * @return this builder
     */
    public Builder createdAt(@Nullable String createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    /**
     * Sets {@code updatedAt}: when the record last changed, ISO 8601.
     *
     * @param updatedAt the value
     * @return this builder
     */
    public Builder updatedAt(@Nullable String updatedAt) {
      this.updatedAt = updatedAt;
      return this;
    }

    /**
     * Builds the {@link ThreeDsChallenge}.
     *
     * @return a new {@link ThreeDsChallenge}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ThreeDsChallenge build() {
      return new ThreeDsChallenge(
          Models.required(id, "id"),
          Models.required(paymentId, "paymentId"),
          Models.required(chargeId, "chargeId"),
          Models.required(status, "status"),
          errorCode,
          errorMessage,
          hsrcpayComment,
          providerReference,
          eci,
          cavv,
          xid,
          mdStatus,
          transactionId,
          dsTransId,
          acsTransId,
          threeDsVersion,
          transStatus,
          authenticationValue,
          liabilityShift,
          enrolled,
          Models.required(createdAt, "createdAt"),
          Models.required(updatedAt, "updatedAt"));
    }
  }
}
