package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.InvoiceLineType;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A line given by hand: in {@code CreateInvoice.lines()} and in {@code
 * invoices().lines().add(...)}.
 */
public final class NewInvoiceLine extends Params {
  private NewInvoiceLine(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link NewInvoiceLine} from its required fields.
   *
   * @param type Type of the line: {@code custom}, {@code discount} or {@code tax}. Other types are
   *     refused with {@code system_line_type_not_allowed}.
   * @param description Description of the line.
   * @param amount Amount of the line in minor units; negative for a discount.
   * @param currency Currency of the amounts.
   * @return a builder
   */
  public static Builder builder(
      InvoiceLineType type, String description, long amount, Currency currency) {
    return new Builder(type, description, amount, currency);
  }

  /** Builder of {@link NewInvoiceLine}. */
  public static final class Builder extends Params.Builder<Builder, NewInvoiceLine> {
    private Builder(InvoiceLineType type, String description, long amount, Currency currency) {
      set("type", required(type, "type"));
      set("description", required(description, "description"));
      set("amount", required(amount, "amount"));
      set("currency", required(currency, "currency"));
    }

    /**
     * Sets {@code quantity}: whole units. Defaults to 1.
     *
     * @param quantity the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder quantity(@Nullable Long quantity) {
      return set("quantity", quantity);
    }

    /**
     * Sets {@code unit_amount}: price of one unit in minor units.
     *
     * @param unitAmount the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder unitAmount(@Nullable Long unitAmount) {
      return set("unit_amount", unitAmount);
    }

    /**
     * Sets {@code subscription_id}: the subscription the line belongs to.
     *
     * @param subscriptionId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionId(@Nullable String subscriptionId) {
      return set("subscription_id", subscriptionId);
    }

    /**
     * Sets {@code subscription_item_id}: the subscription item the line belongs to.
     *
     * @param subscriptionItemId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder subscriptionItemId(@Nullable String subscriptionItemId) {
      return set("subscription_item_id", subscriptionItemId);
    }

    /**
     * Sets {@code price_id}: the price the line bills.
     *
     * @param priceId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder priceId(@Nullable String priceId) {
      return set("price_id", priceId);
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
    public NewInvoiceLine build() {
      return new NewInvoiceLine(this);
    }
  }
}
