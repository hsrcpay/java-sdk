package com.hsrcpay.oauth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.HsrcpayApiException;
import com.hsrcpay.HsrcpayValidationException;
import com.hsrcpay.internal.Json;
import com.hsrcpay.testing.MockServer;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OAuthTest {
  private static final String TOKEN =
      "{\"success\":true,\"data\":{\"object\":\"installation_token\",\"access_token\":\"eyJ.a.b\","
          + "\"token_type\":\"Bearer\",\"expires_in\":900,\"refresh_token\":\"rt_secret\","
          + "\"installation_id\":\"inst_1\",\"accounts\":[{\"account_id\":\"acc_1\","
          + "\"permissions\":{\"payments\":[\"read\",\"write\"]}}]}}";

  private MockServer server;
  private OAuth oauth;

  @BeforeEach
  void start() {
    server = new MockServer();
    oauth =
        OAuth.builder("hsrcpay_shopify")
            .clientSecret("cs_secret")
            .baseUrl(server.url())
            .dashboardUrl("https://dashboard.example.com/")
            .build();
  }

  @AfterEach
  void stop() {
    server.close();
  }

  private JsonNode body() throws Exception {
    return Json.MAPPER.readTree(server.only().body());
  }

  @Test
  void pkceMatchesTheRfcExample() {
    // RFC 7636, appendix B
    assertEquals(
        "E9Melhoa2OwvFrEMTJguCHaoeK1t8URWbuGJSstw-cM",
        Pkce.challengeOf("dBjftJeZ4CVP-mB92K27uhbUJU1p1r_wW1gFWFOEjXk"));
    Pkce pkce = Pkce.generate(new Random(7));
    assertEquals(43, pkce.verifier().length());
    assertEquals(Pkce.challengeOf(pkce.verifier()), pkce.challenge());
    assertEquals(pkce, Pkce.generate(new Random(7)), "the random source decides the pair");
    assertFalse(pkce.toString().contains(pkce.verifier()));
  }

  @Test
  void buildsTheAuthorizeUrl() {
    URI url =
        oauth.authorizeUrl("https://app.example/cb?x=1", "chal", "st 1", "shop.myshopify.com");
    assertEquals(
        "https://dashboard.example.com/oauth/authorize?client_id=hsrcpay_shopify&redirect_uri="
            + "https%3A%2F%2Fapp.example%2Fcb%3Fx%3D1&code_challenge=chal"
            + "&code_challenge_method=S256&state=st%201&shop=shop.myshopify.com",
        url.toString());
    assertFalse(oauth.authorizeUrl("https://a/cb", "c", "s").toString().contains("shop="));
    assertThrows(
        HsrcpayValidationException.class, () -> oauth.authorizeUrl("https://a/cb", "c", " "));
  }

  @Test
  void exchangesACodeWithoutABearerToken() throws Exception {
    server.reply(200, TOKEN);
    InstallationToken token =
        oauth.exchangeCode("code_1", "verifier_1", "https://app.example/cb").execute();

    assertEquals("eyJ.a.b", token.accessToken());
    assertEquals(900, token.expiresIn());
    assertEquals("inst_1", token.installationId());
    assertEquals(
        Map.of("payments", List.of("read", "write")), token.accounts().get(0).permissions());
    assertFalse(token.toString().contains("eyJ.a.b"));
    assertFalse(token.toString().contains("rt_secret"));

    MockServer.Recorded request = server.only();
    assertEquals("POST", request.method());
    assertEquals("/v1/oauth/token", request.path());
    assertNull(request.header("Authorization"));
    assertEquals(
        Json.MAPPER.readTree(
            "{\"grant_type\":\"authorization_code\",\"client_id\":\"hsrcpay_shopify\","
                + "\"client_secret\":\"cs_secret\",\"code\":\"code_1\",\"code_verifier\":"
                + "\"verifier_1\",\"redirect_uri\":\"https://app.example/cb\"}"),
        body());
  }

  @Test
  void refreshesAToken() throws Exception {
    server.reply(200, TOKEN);
    OAuth publicClient = OAuth.builder("hsrcpay_app").baseUrl(server.url()).build();
    publicClient.refresh("rt_1").execute();
    assertEquals(
        Json.MAPPER.readTree(
            "{\"grant_type\":\"refresh_token\",\"client_id\":\"hsrcpay_app\","
                + "\"refresh_token\":\"rt_1\"}"),
        body());
  }

  @Test
  void revokesAToken() throws Exception {
    server.reply(200, "{\"success\":true,\"data\":{\"success\":true}}");
    oauth.revoke("rt_1").execute();
    assertEquals("/v1/oauth/revoke", server.only().path());
    assertEquals(
        Json.MAPPER.readTree(
            "{\"client_id\":\"hsrcpay_shopify\",\"client_secret\":\"cs_secret\",\"token\":\"rt_1\"}"),
        body());
  }

  @Test
  void tokenCallsAreNotRetried() {
    server.reply(503, "{}").reply(200, TOKEN);
    assertThrows(HsrcpayApiException.class, () -> oauth.refresh("rt_1").execute());
    assertEquals(1, server.requests().size());
  }

  @Test
  void checksTheSettings() {
    assertThrows(HsrcpayValidationException.class, () -> OAuth.builder(" ").build());
    assertThrows(
        HsrcpayValidationException.class,
        () -> OAuth.builder("hsrcpay_x").dashboardUrl("dashboard").build());
    assertFalse(oauth.toString().contains("cs_secret"));
    assertTrue(oauth.toString().contains("hsrcpay_shopify"));
  }
}
