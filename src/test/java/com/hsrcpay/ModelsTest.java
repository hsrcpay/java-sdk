package com.hsrcpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.hsrcpay.internal.Json;
import com.hsrcpay.model.Card;
import com.hsrcpay.model.EntitlementValue;
import com.hsrcpay.model.Limit;
import com.hsrcpay.model.NextAction;
import com.hsrcpay.model.Payment;
import com.hsrcpay.model.PaymentStatus;
import com.hsrcpay.model.Refund;
import com.hsrcpay.param.PayerIdentity;
import com.hsrcpay.param.UpdateCustomer;
import com.hsrcpay.testing.Samples;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** JSON mapping of the models and the semantics of params. */
class ModelsTest {
  private static JsonNode json(String text) throws Exception {
    return Json.MAPPER.readTree(text);
  }

  private static <T> T read(String text, Class<T> type) throws Exception {
    return Json.MAPPER.readValue(text, type);
  }

  @Test
  void enumsKeepUnknownValues() throws Exception {
    assertSame(PaymentStatus.SUCCEEDED, PaymentStatus.of("SUCCEEDED"));
    PaymentStatus future = read("\"ON_HOLD\"", PaymentStatus.class);
    assertEquals("ON_HOLD", future.value());
    assertEquals(PaymentStatus.of("ON_HOLD"), future);
    assertNotEquals(PaymentStatus.SUCCEEDED, future);
    assertEquals("\"ON_HOLD\"", Json.MAPPER.writeValueAsString(future));
    assertEquals("ON_HOLD", future.toString());
  }

  @Test
  void readsEveryNextAction() throws Exception {
    List<String> actions =
        List.of(
            "{\"type\":\"three_ds_form\",\"url\":\"https://api.hsrcpay.com/l/abc\"}",
            "{\"type\":\"redirect\",\"url\":\"https://pay.example/r\"}",
            "{\"type\":\"qr\",\"data\":\"qr-data\",\"expires_at\":\"2026-06-13T09:20:00.000Z\"}",
            "{\"type\":\"push_transfer\",\"address\":\"So1ana\",\"asset\":\"usdc\",\"network\":"
                + "\"solana\",\"amount\":\"25.000000\",\"expires_at\":\"2026-06-13T09:20:00.000Z\"}",
            "{\"type\":\"bank_app\",\"deeplink\":\"bank://pay\"}");
    for (String text : actions) {
      NextAction action = read(text, NextAction.class);
      assertEquals(json(text).get("type").asText(), action.type());
      assertEquals(json(text), Json.MAPPER.valueToTree(action), "round trip of " + text);
    }
    assertInstanceOf(NextAction.Redirect.class, read(actions.get(1), NextAction.class));
    NextAction.Qr qr = (NextAction.Qr) read(actions.get(2), NextAction.class);
    assertEquals("qr-data", qr.data());
    assertInstanceOf(NextAction.Unknown.class, read(actions.get(4), NextAction.class));
    assertInstanceOf(
        NextAction.Unknown.class, read("{\"type\":\"redirect\"}", NextAction.class), "no url");
  }

  @Test
  void limitReadsANumberOrUnlimited() throws Exception {
    assertEquals(Limit.of(5), read("5", Limit.class));
    Limit unlimited = read("\"unlimited\"", Limit.class);
    assertTrue(unlimited.isUnlimited());
    assertTrue(unlimited.value().isEmpty());
    assertEquals("\"unlimited\"", Json.MAPPER.writeValueAsString(Limit.UNLIMITED));
    assertEquals("5", Json.MAPPER.writeValueAsString(Limit.of(5)));
  }

  @Test
  void entitlementValuesAreTagged() throws Exception {
    assertSame(EntitlementValue.granted(), read("{\"type\":\"boolean\"}", EntitlementValue.class));
    EntitlementValue capacity =
        read("{\"type\":\"capacity\",\"limit\":\"unlimited\"}", EntitlementValue.class);
    assertInstanceOf(EntitlementValue.Capacity.class, capacity);
    assertEquals("capacity", capacity.type());
    EntitlementValue future = read("{\"type\":\"seats\",\"n\":3}", EntitlementValue.class);
    assertEquals(json("{\"type\":\"seats\",\"n\":3}"), Json.MAPPER.valueToTree(future));
  }

  @Test
  void decodesAFullPaymentAndIgnoresNewFields() throws Exception {
    JsonNode sample = Samples.json(Payment.class);
    ((com.fasterxml.jackson.databind.node.ObjectNode) sample).put("brand_new_field", 1);
    Payment payment = Json.MAPPER.treeToValue(sample, Payment.class);
    assertEquals("s", payment.id());
    assertEquals(payment, payment.toBuilder().build());
  }

  @Test
  void failsOnAMissingRequiredField() {
    assertThrows(Exception.class, () -> read("{\"object\":\"refund\"}", Refund.class));
  }

  @Test
  void modelListsAreImmutable() throws Exception {
    Page<Refund> page =
        Json.MAPPER.readValue(
            "{\"data\":["
                + Samples.json(Refund.class)
                + "],\"total\":3,\"page\":1,\"limit\":1,"
                + "\"pages\":3}",
            new TypeReference<Page<Refund>>() {});
    assertTrue(page.hasNext());
    assertThrows(UnsupportedOperationException.class, () -> page.data().clear());
  }

  @Test
  void paramsDistinguishUnsetFromNull() {
    PayerIdentity identity = PayerIdentity.builder().ipAddress("1.2.3.4").userAgent(null).build();
    assertTrue(identity.values().containsKey("user_agent"));
    assertNull(identity.value("user_agent"));

    UpdateCustomer update = UpdateCustomer.builder().name("Ada").name(null).build();
    assertFalse(update.values().containsKey("name"), "set(null) leaves the field out");

    UpdateCustomer extra = UpdateCustomer.builder().putExtra("beta_flag", true).build();
    assertEquals(Map.of("beta_flag", true), extra.values());
    assertEquals(UpdateCustomer.builder().putExtra("beta_flag", true).build(), extra);
    assertEquals("UpdateCustomer[beta_flag]", extra.toString());
  }

  @Test
  void cardsNeverPrintTheirNumber() {
    Card card =
        Card.builder().name("A").pan("4242424242424242").month("1").year("30").cvv("987").build();
    String text = card.toString();
    assertFalse(text.contains("424242"), text);
    assertFalse(text.contains("987"), text);
    assertTrue(text.contains("4242"), text);
    Card shortPan = Card.builder().name("A").pan("4242").month("1").year("30").cvv("12").build();
    assertFalse(shortPan.toString().contains("4242"), shortPan.toString());
  }
}
