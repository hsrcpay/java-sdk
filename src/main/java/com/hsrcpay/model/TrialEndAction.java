package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What happens when a trial ends without a saved payment method. */
public final class TrialEndAction extends ApiEnum {
  /** Cancel the subscription. */
  public static final TrialEndAction CANCEL = new TrialEndAction("cancel");

  /** Convert to a paid period and send the first invoice for payment. */
  public static final TrialEndAction CREATE_INVOICE = new TrialEndAction("create_invoice");

  private static final List<TrialEndAction> KNOWN = List.of(CANCEL, CREATE_INVOICE);

  private TrialEndAction(String value) {
    super(value);
  }

  /**
   * The constant for {@code value}, or a new instance that keeps a value this version of the SDK
   * does not know yet.
   *
   * @param value the value as the API spells it
   * @return the matching constant, or an unknown value
   */
  @JsonCreator
  public static TrialEndAction of(String value) {
    for (TrialEndAction known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new TrialEndAction(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<TrialEndAction> values() {
    return KNOWN;
  }
}
