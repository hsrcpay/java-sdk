package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.TransformQuantityRound;

/** Package pricing: the quantity is divided before billing. */
public final class TransformQuantityInput extends Params {
  private TransformQuantityInput(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link TransformQuantityInput} from its required fields.
   *
   * @param divideBy Units per package.
   * @param round How a fractional number of packages is rounded.
   * @return a builder
   */
  public static Builder builder(long divideBy, TransformQuantityRound round) {
    return new Builder(divideBy, round);
  }

  /** Builder of {@link TransformQuantityInput}. */
  public static final class Builder extends Params.Builder<Builder, TransformQuantityInput> {
    private Builder(long divideBy, TransformQuantityRound round) {
      set("divide_by", required(divideBy, "divideBy"));
      set("round", required(round, "round"));
    }

    @Override
    public TransformQuantityInput build() {
      return new TransformQuantityInput(this);
    }
  }
}
