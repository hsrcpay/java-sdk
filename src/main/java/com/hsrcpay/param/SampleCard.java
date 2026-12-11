package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CardFunding;
import com.hsrcpay.model.CardNetwork;
import com.hsrcpay.model.CardTokenSource;
import com.hsrcpay.model.ThreeDsEnrollment;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Facts of a sample card. */
public final class SampleCard extends Params {
  private SampleCard(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SampleCard} from its required fields.
   *
   * @param brand Card network.
   * @return a builder
   */
  public static Builder builder(CardNetwork brand) {
    return new Builder(brand);
  }

  /** Builder of {@link SampleCard}. */
  public static final class Builder extends Params.Builder<Builder, SampleCard> {
    private Builder(CardNetwork brand) {
      set("brand", required(brand, "brand"));
    }

    /**
     * Sets {@code acceptance_networks}: other networks that can process the card (co-badge).
     *
     * @param acceptanceNetworks the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder acceptanceNetworks(@Nullable List<CardNetwork> acceptanceNetworks) {
      return set("acceptance_networks", acceptanceNetworks);
    }

    /**
     * Sets {@code funding}: funding (default {@code credit}).
     *
     * @param funding the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder funding(@Nullable CardFunding funding) {
      return set("funding", funding);
    }

    /**
     * Sets {@code country}: issuer country (ISO 3166-1 alpha-2).
     *
     * @param country the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder country(@Nullable String country) {
      return set("country", country);
    }

    /**
     * Sets {@code issuer}: issuer.
     *
     * @param issuer the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder issuer(@Nullable String issuer) {
      return set("issuer", issuer);
    }

    /**
     * Sets {@code bin}: BIN, up to 19 digits.
     *
     * @param bin the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder bin(@Nullable String bin) {
      return set("bin", bin);
    }

    /**
     * Sets {@code three_ds}: 3D Secure enrollment (default {@code unknown}).
     *
     * @param threeDs the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder threeDs(@Nullable ThreeDsEnrollment threeDs) {
      return set("three_ds", threeDs);
    }

    /**
     * Sets {@code issuer_requires_three_ds}: whether the issuer requires 3D Secure.
     *
     * @param issuerRequiresThreeDs the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder issuerRequiresThreeDs(@Nullable Boolean issuerRequiresThreeDs) {
      return set("issuer_requires_three_ds", issuerRequiresThreeDs);
    }

    /**
     * Sets {@code token_source}: where the token comes from (default {@code none}).
     *
     * @param tokenSource the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder tokenSource(@Nullable CardTokenSource tokenSource) {
      return set("token_source", tokenSource);
    }

    /**
     * Sets {@code platform_holds_card_data}: whether the platform holds the card data.
     *
     * @param platformHoldsCardData the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder platformHoldsCardData(@Nullable Boolean platformHoldsCardData) {
      return set("platform_holds_card_data", platformHoldsCardData);
    }

    @Override
    public SampleCard build() {
      return new SampleCard(this);
    }
  }
}
