package com.hsrcpay.param;

import com.hsrcpay.Params;

/** Parameters of {@code checkoutSessions().search(...)}. Both fields are required. */
public final class SearchCheckoutSessions extends Params {
  private SearchCheckoutSessions(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SearchCheckoutSessions} from its required fields.
   *
   * @param q Text matched against the session id, token, payer email and payer name.
   * @param accountId Account to search.
   * @return a builder
   */
  public static Builder builder(String q, String accountId) {
    return new Builder(q, accountId);
  }

  /** Builder of {@link SearchCheckoutSessions}. */
  public static final class Builder extends Params.Builder<Builder, SearchCheckoutSessions> {
    private Builder(String q, String accountId) {
      set("q", required(q, "q"));
      set("account_id", required(accountId, "accountId"));
    }

    @Override
    public SearchCheckoutSessions build() {
      return new SearchCheckoutSessions(this);
    }
  }
}
