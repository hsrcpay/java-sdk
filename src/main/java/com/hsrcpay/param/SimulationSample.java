package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.SampleMethod;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** A sample payment for a simulation. */
public final class SimulationSample extends Params {
  private SimulationSample(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SimulationSample} from its required fields.
   *
   * @param amountMinor Amount in minor units.
   * @param currency Currency.
   * @param method The payment method.
   * @return a builder
   */
  public static Builder builder(long amountMinor, Currency currency, SampleMethod method) {
    return new Builder(amountMinor, currency, method);
  }

  /** Builder of {@link SimulationSample}. */
  public static final class Builder extends Params.Builder<Builder, SimulationSample> {
    private Builder(long amountMinor, Currency currency, SampleMethod method) {
      set("amount_minor", required(amountMinor, "amountMinor"));
      set("currency", required(currency, "currency"));
      set("method", required(method, "method"));
    }

    /**
     * Sets {@code customer_country}: customer country (ISO 3166-1 alpha-2).
     *
     * @param customerCountry the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder customerCountry(@Nullable String customerCountry) {
      return set("customer_country", customerCountry);
    }

    /**
     * Sets {@code installments}: number of installments.
     *
     * @param installments the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder installments(@Nullable Integer installments) {
      return set("installments", installments);
    }

    /**
     * Sets {@code preferences}: what the payment asks for.
     *
     * @param preferences the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder preferences(@Nullable SamplePreferences preferences) {
      return set("preferences", preferences);
    }

    /**
     * Sets {@code metadata}: metadata, matched by rule conditions.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, String> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code seed}: seed of the {@code weighted} strategy, so a simulation is reproducible.
     *
     * @param seed the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder seed(@Nullable Integer seed) {
      return set("seed", seed);
    }

    @Override
    public SimulationSample build() {
      return new SimulationSample(this);
    }
  }
}
