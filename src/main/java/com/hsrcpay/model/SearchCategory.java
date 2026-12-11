package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** What a search looks through. */
public final class SearchCategory extends ApiEnum {
  /** Customers. */
  public static final SearchCategory CUSTOMER = new SearchCategory("customer");

  /** The account itself. */
  public static final SearchCategory ACCOUNT = new SearchCategory("account");

  /** Payment providers of the catalog. */
  public static final SearchCategory PAYMENT_PROVIDER = new SearchCategory("payment_provider");

  /** Routing plans. */
  public static final SearchCategory ROUTING_PLAN = new SearchCategory("routing_plan");

  /** Members of the account. Not open to API keys. */
  public static final SearchCategory ACCOUNT_MEMBERSHIP = new SearchCategory("account_membership");

  /** API keys of the account. Not open to API keys. */
  public static final SearchCategory API_KEY = new SearchCategory("api_key");

  private static final List<SearchCategory> KNOWN =
      List.of(CUSTOMER, ACCOUNT, PAYMENT_PROVIDER, ROUTING_PLAN, ACCOUNT_MEMBERSHIP, API_KEY);

  private SearchCategory(String value) {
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
  public static SearchCategory of(String value) {
    for (SearchCategory known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new SearchCategory(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<SearchCategory> values() {
    return KNOWN;
  }
}
