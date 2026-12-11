package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.SearchCategory;

/** Parameters of {@code search().query(...)}. */
public final class SearchParams extends Params {
  private SearchParams(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link SearchParams} from its required fields.
   *
   * @param accountId Account whose resources are searched. The API requires it, even with a secret
   *     key.
   * @param category What to search. Required with a secret key; see the module documentation.
   * @return a builder
   */
  public static Builder builder(String accountId, SearchCategory category) {
    return new Builder(accountId, category);
  }

  /** Builder of {@link SearchParams}. */
  public static final class Builder extends Params.Builder<Builder, SearchParams> {
    private Builder(String accountId, SearchCategory category) {
      set("account_id", required(accountId, "accountId"));
      set("category", required(category, "category"));
    }

    @Override
    public SearchParams build() {
      return new SearchParams(this);
    }
  }
}
