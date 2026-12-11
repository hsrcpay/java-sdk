package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.hsrcpay.testing.MockServer;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/** Every error body shape the API sends maps to one {@link HsrcpayApiException}. */
class ErrorsTest {
  private MockServer server;
  private HsrcpayClient client;

  @BeforeEach
  void start() {
    server = new MockServer();
    client = new TestClients().builder(server).maxRetries(0).build();
  }

  @AfterEach
  void stop() {
    server.close();
  }

  private HsrcpayApiException fail(int status, String body) {
    server.reply(status, body);
    return assertThrows(
        HsrcpayApiException.class, () -> client.customers().retrieve("cus_1").execute());
  }

  @Test
  void readsTheStandardEnvelope() {
    HsrcpayApiException error =
        fail(
            422,
            "{\"success\":false,\"message\":\"Validation failed\",\"error\":{\"message\":\"email"
                + " is invalid\",\"code\":4220,\"details\":{\"code\":\"invalid_email\",\"field\":"
                + "\"email\"}}}");
    assertEquals(422, error.status());
    assertEquals("email is invalid", error.apiMessage());
    assertEquals(4220L, error.code());
    assertEquals("invalid_email", error.errorCode());
    assertEquals("email", error.details().get("field").asText());
    assertEquals(ErrorKind.INVALID_REQUEST, error.kind());
  }

  @Test
  void readsABareCodeBody() {
    HsrcpayApiException error = fail(400, "{\"code\":\"amount_too_small\",\"field\":\"amount\"}");
    assertEquals("amount_too_small", error.errorCode());
    assertEquals("amount_too_small", error.apiMessage());
    assertEquals("amount", error.details().get("field").asText());
  }

  @Test
  void readsAPlainStringError() {
    HsrcpayApiException error = fail(500, "{\"success\":false,\"error\":\"database down\"}");
    assertEquals("database down", error.apiMessage());
    assertNull(error.errorCode());
    assertEquals(ErrorKind.SERVER, error.kind());
  }

  @Test
  void keepsASnippetOfANonJsonBody() {
    HsrcpayApiException error = fail(502, "<html>" + "x".repeat(500) + "</html>");
    assertEquals(200, error.apiMessage().length());
    assertNull(error.body());
  }

  @Test
  void fallsBackToTheReasonPhrase() {
    HsrcpayApiException error = fail(403, "");
    assertEquals("Forbidden", error.apiMessage());
    assertEquals(ErrorKind.PERMISSION, error.kind());
  }

  static Stream<Arguments> kinds() {
    return Stream.of(
        Arguments.of(400, ErrorKind.INVALID_REQUEST),
        Arguments.of(401, ErrorKind.AUTHENTICATION),
        Arguments.of(403, ErrorKind.PERMISSION),
        Arguments.of(404, ErrorKind.NOT_FOUND),
        Arguments.of(409, ErrorKind.CONFLICT),
        Arguments.of(422, ErrorKind.INVALID_REQUEST),
        Arguments.of(429, ErrorKind.RATE_LIMITED),
        Arguments.of(500, ErrorKind.SERVER),
        Arguments.of(503, ErrorKind.SERVER));
  }

  @ParameterizedTest
  @MethodSource("kinds")
  void mapsStatusToKind(int status, ErrorKind kind) {
    assertEquals(kind, fail(status, "{}").kind());
  }

  @Test
  void validationErrorsAreNotRetryable() {
    HsrcpayValidationException error =
        assertThrows(
            HsrcpayValidationException.class, () -> client.customers().retrieve("").execute());
    assertEquals(ErrorKind.VALIDATION, error.kind());
    assertEquals(false, error.isRetryable());
    assertEquals("invalid arguments: an id argument is empty", error.getMessage());
  }
}
