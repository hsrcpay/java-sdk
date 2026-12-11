package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.InvoiceLineType;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code invoices().lines().update(...)}. */
public final class UpdateInvoiceLine extends Params {
  private UpdateInvoiceLine(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateInvoiceLine} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateInvoiceLine}
   */
  public static UpdateInvoiceLine empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateInvoiceLine}. */
  public static final class Builder extends Params.Builder<Builder, UpdateInvoiceLine> {
    private Builder() {}

    /**
     * Sets {@code type}: type of the line.
     *
     * @param type the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder type(@Nullable InvoiceLineType type) {
      return set("type", type);
    }

    /**
     * Sets {@code description}: description of the line.
     *
     * @param description the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      return set("description", description);
    }

    /**
     * Sets {@code quantity}: whole units.
     *
     * @param quantity the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder quantity(@Nullable Long quantity) {
      return setNullable("quantity", quantity);
    }

    /**
     * Sets {@code unit_amount}: price of one unit in minor units; {@code null} removes it.
     *
     * @param unitAmount the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder unitAmount(@Nullable Long unitAmount) {
      return setNullable("unit_amount", unitAmount);
    }

    /**
     * Sets {@code amount}: amount of the line in minor units.
     *
     * @param amount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder amount(@Nullable Long amount) {
      return set("amount", amount);
    }

    /**
     * Sets {@code currency}: currency of the amounts.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    /**
     * Sets {@code subscription_id}: the subscription the line belongs to; {@code null} removes it.
     *
     * @param subscriptionId the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder subscriptionId(@Nullable String subscriptionId) {
      return setNullable("subscription_id", subscriptionId);
    }

    /**
     * Sets {@code subscription_item_id}: the subscription item the line belongs to; {@code null}
     * removes it.
     *
     * @param subscriptionItemId the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder subscriptionItemId(@Nullable String subscriptionItemId) {
      return setNullable("subscription_item_id", subscriptionItemId);
    }

    /**
     * Sets {@code price_id}: the price the line bills; {@code null} removes it.
     *
     * @param priceId the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      return setNullable("price_id", priceId);
    }

    /**
     * Sets {@code metadata}: metadata of the line.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public UpdateInvoiceLine build() {
      return new UpdateInvoiceLine(this);
    }
  }
}
