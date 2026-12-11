package com.hsrcpay.oauth;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;

/**
 * Tokens of an installation, returned by {@link OAuth#exchangeCode} and {@link OAuth#refresh}. Its
 * {@code toString} hides both tokens.
 *
 * @param object always {@code installation_token}
 * @param accessToken bearer credential for {@link com.hsrcpay.HsrcpayClient#withAccessToken}
 * @param tokenType always {@code Bearer}
 * @param expiresIn seconds until the access token expires
 * @param refreshToken single-use token for {@link OAuth#refresh}; store it, the next refresh
 *     returns a new one
 * @param installationId the installation id
 * @param accounts the accounts the installation can act on
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record InstallationToken(
    @JsonProperty("object") String object,
    @JsonProperty(value = "access_token", required = true) String accessToken,
    @JsonProperty("token_type") String tokenType,
    @JsonProperty(value = "expires_in", required = true) long expiresIn,
    @JsonProperty(value = "refresh_token", required = true) String refreshToken,
    @JsonProperty(value = "installation_id", required = true) String installationId,
    @JsonProperty("accounts") List<InstallationAccount> accounts) {
  /** Copies the accounts, so the value is immutable. */
  public InstallationToken {
    accounts = Models.list(accounts);
  }

  /** Masks both tokens, so the value is safe to log. */
  @Override
  public String toString() {
    return "InstallationToken[accessToken="
        + Models.mask(accessToken)
        + ", tokenType="
        + tokenType
        + ", expiresIn="
        + expiresIn
        + ", refreshToken="
        + Models.mask(refreshToken)
        + ", installationId="
        + installationId
        + ", accounts="
        + accounts
        + "]";
  }
}
