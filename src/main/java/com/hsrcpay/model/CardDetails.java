package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Fields of a card method.
 *
 * @param brand Printed brand. {@code null} while a provider-hosted card page has not reported it.
 * @param acceptanceNetworks Every network that can process the card, printed brand first.
 * @param funding How the card is funded.
 * @param issuer Issuing bank.
 * @param iin First digits of the card number (issuer identification number).
 * @param expMonth Expiry month, 1 to 12.
 * @param expYear Expiry year.
 * @param holderNameMasked Masked name of the card holder.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CardDetails(
    @JsonProperty("brand") @Nullable CardNetwork brand,
    @JsonProperty("acceptance_networks") List<CardNetwork> acceptanceNetworks,
    @JsonProperty("funding") @Nullable CardFunding funding,
    @JsonProperty("issuer") @Nullable String issuer,
    @JsonProperty("iin") @Nullable Long iin,
    @JsonProperty("exp_month") @Nullable Long expMonth,
    @JsonProperty("exp_year") @Nullable Long expYear,
    @JsonProperty("holder_name_masked") @Nullable String holderNameMasked) {

  /** Copies collections so the record stays immutable. */
  public CardDetails {
    acceptanceNetworks = Models.list(acceptanceNetworks);
  }

  /**
   * Starts a {@link CardDetails}.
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
    builder.brand = brand;
    builder.acceptanceNetworks = acceptanceNetworks;
    builder.funding = funding;
    builder.issuer = issuer;
    builder.iin = iin;
    builder.expMonth = expMonth;
    builder.expYear = expYear;
    builder.holderNameMasked = holderNameMasked;
    return builder;
  }

  /** Builder of {@link CardDetails}. */
  public static final class Builder {
    private @Nullable CardNetwork brand;
    private @Nullable List<CardNetwork> acceptanceNetworks;
    private @Nullable CardFunding funding;
    private @Nullable String issuer;
    private @Nullable Long iin;
    private @Nullable Long expMonth;
    private @Nullable Long expYear;
    private @Nullable String holderNameMasked;

    private Builder() {}

    /**
     * Sets {@code brand}: printed brand. {@code null} while a provider-hosted card page has not
     * reported it.
     *
     * @param brand the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder brand(@Nullable CardNetwork brand) {
      this.brand = brand;
      return this;
    }

    /**
     * Sets {@code acceptanceNetworks}: every network that can process the card, printed brand
     * first.
     *
     * @param acceptanceNetworks the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder acceptanceNetworks(@Nullable List<CardNetwork> acceptanceNetworks) {
      this.acceptanceNetworks = acceptanceNetworks;
      return this;
    }

    /**
     * Sets {@code funding}: how the card is funded.
     *
     * @param funding the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder funding(@Nullable CardFunding funding) {
      this.funding = funding;
      return this;
    }

    /**
     * Sets {@code issuer}: issuing bank.
     *
     * @param issuer the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder issuer(@Nullable String issuer) {
      this.issuer = issuer;
      return this;
    }

    /**
     * Sets {@code iin}: first digits of the card number (issuer identification number).
     *
     * @param iin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder iin(@Nullable Long iin) {
      this.iin = iin;
      return this;
    }

    /**
     * Sets {@code expMonth}: expiry month, 1 to 12.
     *
     * @param expMonth the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expMonth(@Nullable Long expMonth) {
      this.expMonth = expMonth;
      return this;
    }

    /**
     * Sets {@code expYear}: expiry year.
     *
     * @param expYear the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder expYear(@Nullable Long expYear) {
      this.expYear = expYear;
      return this;
    }

    /**
     * Sets {@code holderNameMasked}: masked name of the card holder.
     *
     * @param holderNameMasked the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder holderNameMasked(@Nullable String holderNameMasked) {
      this.holderNameMasked = holderNameMasked;
      return this;
    }

    /**
     * Builds the {@link CardDetails}.
     *
     * @return a new {@link CardDetails}
     */
    public CardDetails build() {
      return new CardDetails(
          brand, acceptanceNetworks, funding, issuer, iin, expMonth, expYear, holderNameMasked);
    }
  }
}
