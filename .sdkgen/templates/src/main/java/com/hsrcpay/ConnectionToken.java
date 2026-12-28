{{ header }}

package com.hsrcpay;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Tokens of a connection, returned by {@link OAuth#exchangeCode} and {@link OAuth#refresh}. Its
 * {@code toString} hides both tokens.
 *
 * @param object always {@code connection_token}
 * @param accessToken bearer credential for {@link HsrcpayClient#withAccessToken}
 * @param tokenType always {@code Bearer}
 * @param expiresIn seconds until the access token expires
 * @param refreshToken single-use token for {@link OAuth#refresh}; store it, the next refresh
 *     returns a new one
 * @param connectionId the connection id
 * @param accounts the accounts the connection can act on
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ConnectionToken(
    @JsonProperty("object") String object,
    @JsonProperty(value = "access_token", required = true) String accessToken,
    @JsonProperty("token_type") String tokenType,
    @JsonProperty(value = "expires_in", required = true) long expiresIn,
    @JsonProperty(value = "refresh_token", required = true) String refreshToken,
    @JsonProperty(value = "connection_id", required = true) String connectionId,
    @JsonProperty("accounts") List<ConnectionAccount> accounts) {
  /** Copies the accounts, so the value is immutable. */
  public ConnectionToken {
    accounts = accounts == null ? List.of() : List.copyOf(accounts);
  }

  /** Masks both tokens, so the value is safe to log. */
  @Override
  public String toString() {
    return "ConnectionToken[accessToken=***, tokenType="
        + tokenType
        + ", expiresIn="
        + expiresIn
        + ", refreshToken=***, connectionId="
        + connectionId
        + ", accounts="
        + accounts
        + "]";
  }
}
