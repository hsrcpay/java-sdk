package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Time zone an account can be set to (IANA name). */
public final class AccountTimezone extends ApiEnum {
  /** Europe/Istanbul. */
  public static final AccountTimezone EUROPE_ISTANBUL = new AccountTimezone("Europe/Istanbul");

  /** Europe/London. */
  public static final AccountTimezone EUROPE_LONDON = new AccountTimezone("Europe/London");

  /** Europe/Berlin. */
  public static final AccountTimezone EUROPE_BERLIN = new AccountTimezone("Europe/Berlin");

  /** Europe/Paris. */
  public static final AccountTimezone EUROPE_PARIS = new AccountTimezone("Europe/Paris");

  /** Europe/Moscow. */
  public static final AccountTimezone EUROPE_MOSCOW = new AccountTimezone("Europe/Moscow");

  /** America/New_York. */
  public static final AccountTimezone AMERICA_NEW_YORK = new AccountTimezone("America/New_York");

  /** America/Chicago. */
  public static final AccountTimezone AMERICA_CHICAGO = new AccountTimezone("America/Chicago");

  /** America/Denver. */
  public static final AccountTimezone AMERICA_DENVER = new AccountTimezone("America/Denver");

  /** America/Los_Angeles. */
  public static final AccountTimezone AMERICA_LOS_ANGELES =
      new AccountTimezone("America/Los_Angeles");

  /** America/Sao_Paulo. */
  public static final AccountTimezone AMERICA_SAO_PAULO = new AccountTimezone("America/Sao_Paulo");

  /** Asia/Tokyo. */
  public static final AccountTimezone ASIA_TOKYO = new AccountTimezone("Asia/Tokyo");

  /** Asia/Shanghai. */
  public static final AccountTimezone ASIA_SHANGHAI = new AccountTimezone("Asia/Shanghai");

  /** Asia/Singapore. */
  public static final AccountTimezone ASIA_SINGAPORE = new AccountTimezone("Asia/Singapore");

  /** Asia/Dubai. */
  public static final AccountTimezone ASIA_DUBAI = new AccountTimezone("Asia/Dubai");

  /** Asia/Kolkata. */
  public static final AccountTimezone ASIA_KOLKATA = new AccountTimezone("Asia/Kolkata");

  /** Asia/Bangkok. */
  public static final AccountTimezone ASIA_BANGKOK = new AccountTimezone("Asia/Bangkok");

  /** Australia/Sydney. */
  public static final AccountTimezone AUSTRALIA_SYDNEY = new AccountTimezone("Australia/Sydney");

  /** Australia/Melbourne. */
  public static final AccountTimezone AUSTRALIA_MELBOURNE =
      new AccountTimezone("Australia/Melbourne");

  /** Africa/Johannesburg. */
  public static final AccountTimezone AFRICA_JOHANNESBURG =
      new AccountTimezone("Africa/Johannesburg");

  /** Africa/Cairo. */
  public static final AccountTimezone AFRICA_CAIRO = new AccountTimezone("Africa/Cairo");

  /** Pacific/Auckland. */
  public static final AccountTimezone PACIFIC_AUCKLAND = new AccountTimezone("Pacific/Auckland");

  /** Pacific/Honolulu. */
  public static final AccountTimezone PACIFIC_HONOLULU = new AccountTimezone("Pacific/Honolulu");

  /** UTC. */
  public static final AccountTimezone UTC = new AccountTimezone("UTC");

  private static final List<AccountTimezone> KNOWN =
      List.of(
          EUROPE_ISTANBUL,
          EUROPE_LONDON,
          EUROPE_BERLIN,
          EUROPE_PARIS,
          EUROPE_MOSCOW,
          AMERICA_NEW_YORK,
          AMERICA_CHICAGO,
          AMERICA_DENVER,
          AMERICA_LOS_ANGELES,
          AMERICA_SAO_PAULO,
          ASIA_TOKYO,
          ASIA_SHANGHAI,
          ASIA_SINGAPORE,
          ASIA_DUBAI,
          ASIA_KOLKATA,
          ASIA_BANGKOK,
          AUSTRALIA_SYDNEY,
          AUSTRALIA_MELBOURNE,
          AFRICA_JOHANNESBURG,
          AFRICA_CAIRO,
          PACIFIC_AUCKLAND,
          PACIFIC_HONOLULU,
          UTC);

  private AccountTimezone(String value) {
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
  public static AccountTimezone of(String value) {
    for (AccountTimezone known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new AccountTimezone(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<AccountTimezone> values() {
    return KNOWN;
  }
}
