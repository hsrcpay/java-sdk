package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What happens when every dunning retry failed. */
public final class DunningEndAction extends ApiEnum {
  /** Cancel the subscription and mark the open invoice uncollectible. */
  public static final DunningEndAction CANCEL = new DunningEndAction("cancel");

  /**
   * Keep the subscription but suspend it ({@code unpaid}): no new invoices until the open one is
   * paid.
   */
  public static final DunningEndAction MARK_UNPAID = new DunningEndAction("mark_unpaid");

  /** Stop retrying and leave the subscription {@code past_due}. */
  public static final DunningEndAction KEEP_PAST_DUE = new DunningEndAction("keep_past_due");

  private static final List<DunningEndAction> KNOWN = List.of(CANCEL, MARK_UNPAID, KEEP_PAST_DUE);

  private DunningEndAction(String value) {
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
  public static DunningEndAction of(String value) {
    for (DunningEndAction known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new DunningEndAction(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<DunningEndAction> values() {
    return KNOWN;
  }
}
