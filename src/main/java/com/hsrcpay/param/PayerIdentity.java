package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Fraud and 3D Secure context of a confirm. */
public final class PayerIdentity extends Params {
  private PayerIdentity(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link PayerIdentity} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link PayerIdentity}
   */
  public static PayerIdentity empty() {
    return builder().build();
  }

  /** Builder of {@link PayerIdentity}. */
  public static final class Builder extends Params.Builder<Builder, PayerIdentity> {
    private Builder() {}

    /**
     * Sets {@code ip_address}: the payer's IP address.
     *
     * @param ipAddress the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder ipAddress(@Nullable String ipAddress) {
      return setNullable("ip_address", ipAddress);
    }

    /**
     * Sets {@code user_agent}: the payer's user agent.
     *
     * @param userAgent the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder userAgent(@Nullable String userAgent) {
      return setNullable("user_agent", userAgent);
    }

    /**
     * Sets {@code ip_address_details}: enrichment data of the IP address, at most 100 keys.
     *
     * @param ipAddressDetails the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder ipAddressDetails(@Nullable Map<String, Object> ipAddressDetails) {
      return setNullable("ip_address_details", ipAddressDetails);
    }

    @Override
    public PayerIdentity build() {
      return new PayerIdentity(this);
    }
  }
}
