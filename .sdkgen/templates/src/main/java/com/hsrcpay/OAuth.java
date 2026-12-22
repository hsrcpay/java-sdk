{{ header }}

package com.hsrcpay;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;

/**
 * OAuth for plugins and platform connectors that are installed on merchant accounts: authorization
 * code with PKCE (S256), token refresh and revocation.
 *
 * <pre>{@code
 * OAuth oauth = OAuth.builder("hsrcpay_myplugin").clientSecret(secret).build();
 * Pkce pkce = Pkce.generate();
 * URI consent = oauth.authorizeUrl(redirectUri, pkce.challenge(), state);
 * // the merchant approves; your redirect URI receives ?code=...&state=...
 * InstallationToken token = oauth.exchangeCode(code, pkce.verifier(), redirectUri);
 * HsrcpayClient client = HsrcpayClient.withAccessToken(token.accessToken()).build();
 * }</pre>
 *
 * <p>The token endpoints authenticate the client by PKCE, plus the client secret for confidential
 * clients; no API key is sent. The instance is thread-safe.
 */
public final class OAuth {
  /** Dashboard origin of the consent page unless {@link Builder#dashboardUrl} says otherwise. */
  public static final String DEFAULT_DASHBOARD_URL = "https://dashboard.hsrcpay.com";

  private final HttpTransport transport;
  private final String clientId;
  private final String clientSecret;
  private final String dashboardUrl;

  private OAuth(
      HttpTransport transport, String clientId, String clientSecret, String dashboardUrl) {
    this.transport = transport;
    this.clientId = clientId;
    this.clientSecret = clientSecret;
    this.dashboardUrl = dashboardUrl;
  }

  /**
   * Starts an OAuth client.
   *
   * @param clientId the client id, such as {@code hsrcpay_shopify}
   * @return the builder
   */
  public static Builder builder(String clientId) {
    return new Builder(clientId);
  }

  /**
   * The client id.
   *
   * @return the client id
   */
  public String clientId() {
    return clientId;
  }

  /**
   * The consent page URL to send the merchant to.
   *
   * @param redirectUri a redirect URI registered for the client
   * @param codeChallenge the S256 challenge, see {@link Pkce#challenge}
   * @param state an unguessable value you check on the redirect
   * @return the URL
   */
  public URI authorizeUrl(String redirectUri, String codeChallenge, String state) {
    return authorizeUrl(redirectUri, codeChallenge, state, null);
  }

  /**
   * The consent page URL for a hosted platform store.
   *
   * @param redirectUri a redirect URI registered for the client
   * @param codeChallenge the S256 challenge, see {@link Pkce#challenge}
   * @param state an unguessable value you check on the redirect
   * @param shop the store domain on the platform, or {@code null}
   * @return the URL
   * @throws ValidationException when a required argument is empty
   */
  public URI authorizeUrl(
      String redirectUri, String codeChallenge, String state, String shop) {
    StringJoiner query = new StringJoiner("&");
    query.add("client_id=" + encode(clientId));
    query.add("redirect_uri=" + encode(required(redirectUri, "redirectUri")));
    query.add("code_challenge=" + encode(required(codeChallenge, "codeChallenge")));
    query.add("code_challenge_method=S256");
    query.add("state=" + encode(required(state, "state")));
    if (shop != null && !shop.isBlank()) {
      query.add("shop=" + encode(shop.strip()));
    }
    return URI.create(dashboardUrl + "/oauth/authorize?" + query);
  }

  /**
   * Exchanges the code from the redirect for tokens ({@code POST /v1/oauth/token}, grant {@code
   * authorization_code}).
   *
   * @param code the {@code code} query parameter of the redirect
   * @param codeVerifier the verifier of the challenge in the authorize URL
   * @param redirectUri the same redirect URI as in the authorize URL
   * @return the tokens
   */
  public InstallationToken exchangeCode(
      String code, String codeVerifier, String redirectUri) {
    Map<String, Object> body = clientBody("authorization_code");
    body.put("code", code);
    body.put("code_verifier", codeVerifier);
    body.put("redirect_uri", redirectUri);
    return token(body);
  }

  /**
   * Trades a refresh token for new tokens ({@code POST /v1/oauth/token}, grant {@code
   * refresh_token}). The old refresh token stops working; store the new one.
   *
   * @param refreshToken the refresh token
   * @return the tokens
   */
  public InstallationToken refresh(String refreshToken) {
    Map<String, Object> body = clientBody("refresh_token");
    body.put("refresh_token", refreshToken);
    return token(body);
  }

  /**
   * Revokes an access or refresh token ({@code POST /v1/oauth/revoke}).
   *
   * @param token the token to revoke
   */
  public void revoke(String token) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("client_id", clientId);
    if (clientSecret != null) {
      body.put("client_secret", clientSecret);
    }
    body.put("token", token);
    transport.none(request("/v1/oauth/revoke", body), null);
  }

  private InstallationToken token(Map<String, Object> body) {
    return transport.data(
        request("/v1/oauth/token", body), null, HttpTransport.type(InstallationToken.class));
  }

  /** Codes and refresh tokens work once, so a call is never repeated. */
  private static Request request(String path, Map<String, Object> body) {
    return Request.to("POST", path).body(body, null, "oauth arguments").noRetry().build();
  }

  private Map<String, Object> clientBody(String grantType) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("grant_type", grantType);
    body.put("client_id", clientId);
    if (clientSecret != null) {
      body.put("client_secret", clientSecret);
    }
    return body;
  }

  private static String required(String value, String name) {
    if (value == null || value.isBlank()) {
      throw new ValidationException("oauth arguments", List.of(name + " is required"));
    }
    return value.strip();
  }

  private static String origin(String url, String name) {
    String value = required(url, name);
    if (!value.startsWith("https://") && !value.startsWith("http://")) {
      throw new ValidationException("oauth arguments", List.of(name + " must be an http(s) URL"));
    }
    return value.endsWith("/") ? value.substring(0, value.length() - 1) : value;
  }

  private static String encode(String value) {
    return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
  }

  @Override
  public String toString() {
    return "OAuth[clientId="
        + clientId
        + ", clientSecret="
        + (clientSecret == null ? "null" : "***")
        + "]";
  }

  /** Settings of an {@link OAuth} client. */
  public static final class Builder {
    private final String clientId;
    private String clientSecret;
    private String baseUrl = "https://api.hsrcpay.com";
    private String dashboardUrl = DEFAULT_DASHBOARD_URL;
    private Duration timeout = Duration.ofSeconds(30);
    private HttpClient httpClient;

    private Builder(String clientId) {
      this.clientId = clientId;
    }

    /**
     * The client secret of a confidential client. Keep it on your server.
     *
     * @param clientSecret the secret, or {@code null} for a public client
     * @return this builder
     */
    public Builder clientSecret(String clientSecret) {
      this.clientSecret = clientSecret;
      return this;
    }

    /**
     * API origin. Default: {@code https://api.hsrcpay.com}.
     *
     * @param baseUrl an absolute http(s) URL
     * @return this builder
     */
    public Builder baseUrl(String baseUrl) {
      this.baseUrl = Objects.requireNonNull(baseUrl, "baseUrl");
      return this;
    }

    /**
     * Dashboard origin of the consent page. Default: {@code https://dashboard.hsrcpay.com}.
     *
     * @param dashboardUrl an absolute http(s) URL
     * @return this builder
     */
    public Builder dashboardUrl(String dashboardUrl) {
      this.dashboardUrl = Objects.requireNonNull(dashboardUrl, "dashboardUrl");
      return this;
    }

    /**
     * Timeout of each attempt. Default: 30 seconds.
     *
     * @param timeout a positive duration
     * @return this builder
     */
    public Builder timeout(Duration timeout) {
      this.timeout = Objects.requireNonNull(timeout, "timeout");
      return this;
    }

    /**
     * The {@link HttpClient} to send with.
     *
     * @param httpClient the HTTP client
     * @return this builder
     */
    public Builder httpClient(HttpClient httpClient) {
      this.httpClient = Objects.requireNonNull(httpClient, "httpClient");
      return this;
    }

    /**
     * Checks the settings and builds the client.
     *
     * @return the client
     * @throws ValidationException when the client id or a setting is invalid
     */
    public OAuth build() {
      String id = required(clientId, "clientId");
      String secret = clientSecret == null ? null : required(clientSecret, "clientSecret");
      HttpTransport transport =
          new HttpTransport(
              "",
              new HttpTransport.Settings(
                  origin(baseUrl, "baseUrl"), timeout, 0, null, null, Map.of(), httpClient));
      return new OAuth(transport, id, secret, origin(dashboardUrl, "dashboardUrl"));
    }
  }
}
