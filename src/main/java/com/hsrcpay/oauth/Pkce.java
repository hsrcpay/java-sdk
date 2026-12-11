package com.hsrcpay.oauth;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Objects;
import java.util.Random;

/**
 * A PKCE pair (RFC 7636): keep {@link #verifier} on your server and send {@link #challenge} in the
 * authorize URL.
 *
 * <pre>{@code
 * Pkce pkce = Pkce.generate();
 * URI url = oauth.authorizeUrl(redirectUri, pkce.challenge(), state);
 * // later, on the redirect:
 * InstallationToken token = oauth.exchangeCode(code, pkce.verifier(), redirectUri).execute();
 * }</pre>
 *
 * @param verifier the code verifier, 43 URL-safe characters
 * @param challenge the S256 code challenge of the verifier
 */
public record Pkce(String verifier, String challenge) {
  private static final int VERIFIER_BYTES = 32;
  private static final SecureRandom RANDOM = new SecureRandom();

  /** Rejects missing values. */
  public Pkce {
    Objects.requireNonNull(verifier, "verifier");
    Objects.requireNonNull(challenge, "challenge");
  }

  /**
   * A new pair from a {@link SecureRandom}.
   *
   * @return the pair
   */
  public static Pkce generate() {
    return generate(RANDOM);
  }

  /**
   * A new pair from {@code random}. Use a {@link SecureRandom} outside tests.
   *
   * @param random the source of the verifier bytes
   * @return the pair
   */
  public static Pkce generate(Random random) {
    byte[] bytes = new byte[VERIFIER_BYTES];
    random.nextBytes(bytes);
    String verifier = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    return new Pkce(verifier, challengeOf(verifier));
  }

  /**
   * The S256 challenge of {@code verifier}: base64url of its SHA-256, without padding.
   *
   * @param verifier the code verifier
   * @return the challenge
   */
  public static String challengeOf(String verifier) {
    try {
      byte[] digest =
          MessageDigest.getInstance("SHA-256").digest(verifier.getBytes(StandardCharsets.US_ASCII));
      return Base64.getUrlEncoder().withoutPadding().encodeToString(digest);
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException("SHA-256 is not available", e);
    }
  }

  /** Masks the verifier, so the value is safe to log. */
  @Override
  public String toString() {
    return "Pkce[verifier=***, challenge=" + challenge + "]";
  }
}
