package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.CollectionBehavior;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code invoices().update(...)}. Only a draft can be updated. */
public final class UpdateInvoice extends Params {
  private UpdateInvoice(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateInvoice} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateInvoice}
   */
  public static UpdateInvoice empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateInvoice}. */
  public static final class Builder extends Params.Builder<Builder, UpdateInvoice> {
    private Builder() {}

    /**
     * Sets {@code description}: description shown on the invoice; {@code null} removes it.
     *
     * @param description the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      return setNullable("description", description);
    }

    /**
     * Sets {@code collection_behavior}: per-invoice collection behavior; {@code null} falls back to
     * the subscription, then the account settings.
     *
     * @param collectionBehavior the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder collectionBehavior(@Nullable CollectionBehavior collectionBehavior) {
      return setNullable("collection_behavior", collectionBehavior);
    }

    /**
     * Sets {@code metadata}: metadata of the invoice.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public UpdateInvoice build() {
      return new UpdateInvoice(this);
    }
  }
}
