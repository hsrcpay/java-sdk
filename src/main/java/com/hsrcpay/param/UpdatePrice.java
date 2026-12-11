package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.TaxBehavior;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code products().prices().update(...)}. Only bookkeeping fields can change. */
public final class UpdatePrice extends Params {
  private UpdatePrice(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdatePrice} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdatePrice}
   */
  public static UpdatePrice empty() {
    return builder().build();
  }

  /** Builder of {@link UpdatePrice}. */
  public static final class Builder extends Params.Builder<Builder, UpdatePrice> {
    private Builder() {}

    /**
     * Sets {@code lookup_key}: unique per account.
     *
     * @param lookupKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder lookupKey(@Nullable String lookupKey) {
      return set("lookup_key", lookupKey);
    }

    /**
     * Sets {@code name}: internal nickname.
     *
     * @param name the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder name(@Nullable String name) {
      return set("name", name);
    }

    /**
     * Sets {@code description}: description; {@code null} clears it.
     *
     * @param description the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder description(@Nullable String description) {
      return setNullable("description", description);
    }

    /**
     * Sets {@code tax_behavior}: can only be set once, while it is {@code unspecified}.
     *
     * @param taxBehavior the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder taxBehavior(@Nullable TaxBehavior taxBehavior) {
      return set("tax_behavior", taxBehavior);
    }

    /**
     * Sets {@code meter_id}: fixed after creation: only the stored value is accepted, anything else
     * is refused with {@code immutable_field}.
     *
     * @param meterId the value; {@code null} sends an explicit {@code null}
     * @return this builder
     */
    public Builder meterId(@Nullable String meterId) {
      return setNullable("meter_id", meterId);
    }

    /**
     * Sets {@code metadata}: flat scalar values only: up to 50 keys.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    @Override
    public UpdatePrice build() {
      return new UpdatePrice(this);
    }
  }
}
