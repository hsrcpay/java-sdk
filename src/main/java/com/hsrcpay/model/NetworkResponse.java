package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * Response fields of the card network, as reported by the provider.
 *
 * @param providerReference The provider's reference.
 * @param authCode Authorization code.
 * @param rrn Retrieval reference number.
 * @param stan System trace audit number.
 * @param hostResponseCode Host response code.
 * @param responseCode Response code.
 * @param responseMessage Response message.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record NetworkResponse(
    @JsonProperty("provider_reference") @Nullable String providerReference,
    @JsonProperty("auth_code") @Nullable String authCode,
    @JsonProperty("rrn") @Nullable String rrn,
    @JsonProperty("stan") @Nullable String stan,
    @JsonProperty("host_response_code") @Nullable String hostResponseCode,
    @JsonProperty("response_code") @Nullable String responseCode,
    @JsonProperty("response_message") @Nullable String responseMessage) {

  /**
   * Starts a {@link NetworkResponse}.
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
    builder.providerReference = providerReference;
    builder.authCode = authCode;
    builder.rrn = rrn;
    builder.stan = stan;
    builder.hostResponseCode = hostResponseCode;
    builder.responseCode = responseCode;
    builder.responseMessage = responseMessage;
    return builder;
  }

  /** Builder of {@link NetworkResponse}. */
  public static final class Builder {
    private @Nullable String providerReference;
    private @Nullable String authCode;
    private @Nullable String rrn;
    private @Nullable String stan;
    private @Nullable String hostResponseCode;
    private @Nullable String responseCode;
    private @Nullable String responseMessage;

    private Builder() {}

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
     * Sets {@code authCode}: authorization code.
     *
     * @param authCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder authCode(@Nullable String authCode) {
      this.authCode = authCode;
      return this;
    }

    /**
     * Sets {@code rrn}: retrieval reference number.
     *
     * @param rrn the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder rrn(@Nullable String rrn) {
      this.rrn = rrn;
      return this;
    }

    /**
     * Sets {@code stan}: system trace audit number.
     *
     * @param stan the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder stan(@Nullable String stan) {
      this.stan = stan;
      return this;
    }

    /**
     * Sets {@code hostResponseCode}: host response code.
     *
     * @param hostResponseCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder hostResponseCode(@Nullable String hostResponseCode) {
      this.hostResponseCode = hostResponseCode;
      return this;
    }

    /**
     * Sets {@code responseCode}: response code.
     *
     * @param responseCode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder responseCode(@Nullable String responseCode) {
      this.responseCode = responseCode;
      return this;
    }

    /**
     * Sets {@code responseMessage}: response message.
     *
     * @param responseMessage the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder responseMessage(@Nullable String responseMessage) {
      this.responseMessage = responseMessage;
      return this;
    }

    /**
     * Builds the {@link NetworkResponse}.
     *
     * @return a new {@link NetworkResponse}
     */
    public NetworkResponse build() {
      return new NetworkResponse(
          providerReference, authCode, rrn, stan, hostResponseCode, responseCode, responseMessage);
    }
  }
}
