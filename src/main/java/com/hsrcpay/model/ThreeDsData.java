package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * 3D Secure fields, as reported by the provider.
 *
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
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ThreeDsData(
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
    @JsonProperty("enrolled") @Nullable String enrolled) {

  /**
   * Starts a {@link ThreeDsData}.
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
    return builder;
  }

  /** Builder of {@link ThreeDsData}. */
  public static final class Builder {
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

    private Builder() {}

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
     * Builds the {@link ThreeDsData}.
     *
     * @return a new {@link ThreeDsData}
     */
    public ThreeDsData build() {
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
  }
}
