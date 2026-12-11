package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.hsrcpay.internal.Json;
import org.jspecify.annotations.Nullable;

/**
 * What the customer does next while a payment is {@code REQUIRES_ACTION}. Check the subtype:
 *
 * <pre>{@code
 * if (payment.nextAction() instanceof NextAction.Redirect redirect) {
 *   sendTo(redirect.url());
 * }
 * }</pre>
 */
public sealed interface NextAction
    permits NextAction.ThreeDsForm,
        NextAction.Redirect,
        NextAction.Qr,
        NextAction.PushTransfer,
        NextAction.Unknown {

  /**
   * The {@code type} of the action, for example {@code redirect}.
   *
   * @return the type
   */
  String type();

  /**
   * The action as the API sends it.
   *
   * @return the JSON object
   */
  @JsonValue
  JsonNode toJson();

  /**
   * Reads an action. A new type, or a known type with a shape this SDK cannot read, is kept as
   * {@link Unknown}.
   *
   * @param node the JSON object
   * @return the action
   */
  @JsonCreator
  static NextAction fromJson(JsonNode node) {
    String type = node.path("type").asText("");
    try {
      NextAction action =
          switch (type) {
            case "three_ds_form" -> new ThreeDsForm(required(node, "url"));
            case "redirect" -> new Redirect(required(node, "url"));
            case "qr" -> new Qr(required(node, "data"), optional(node, "expires_at"));
            case "push_transfer" ->
                new PushTransfer(
                    required(node, "address"),
                    required(node, "asset"),
                    required(node, "network"),
                    required(node, "amount"),
                    required(node, "expires_at"),
                    optional(node, "memo"));
            default -> null;
          };
      return action != null ? action : new Unknown(node);
    } catch (IllegalArgumentException e) {
      return new Unknown(node);
    }
  }

  private static String required(JsonNode node, String field) {
    JsonNode value = node.get(field);
    if (value == null || !value.isTextual()) {
      throw new IllegalArgumentException(field);
    }
    return value.asText();
  }

  private static @Nullable String optional(JsonNode node, String field) {
    JsonNode value = node.get(field);
    if (value == null || value.isNull()) {
      return null;
    }
    if (!value.isTextual()) {
      throw new IllegalArgumentException(field);
    }
    return value.asText();
  }

  /**
   * Open the one-time {@code url} of a 3D Secure form.
   *
   * @param url one-time URL of the form
   */
  record ThreeDsForm(String url) implements NextAction {
    @Override
    public String type() {
      return "three_ds_form";
    }

    @Override
    public JsonNode toJson() {
      return Json.MAPPER.createObjectNode().put("type", type()).put("url", url);
    }
  }

  /**
   * Open the one-time {@code url} of a provider or wallet page.
   *
   * @param url one-time URL of the page
   */
  record Redirect(String url) implements NextAction {
    @Override
    public String type() {
      return "redirect";
    }

    @Override
    public JsonNode toJson() {
      return Json.MAPPER.createObjectNode().put("type", type()).put("url", url);
    }
  }

  /**
   * Show {@code data} as a QR code to scan with the wallet app.
   *
   * @param data QR code content
   * @param expiresAt when the code expires, ISO 8601
   */
  record Qr(String data, @Nullable String expiresAt) implements NextAction {
    @Override
    public String type() {
      return "qr";
    }

    @Override
    public JsonNode toJson() {
      ObjectNode node = Json.MAPPER.createObjectNode().put("type", type()).put("data", data);
      if (expiresAt != null) {
        node.put("expires_at", expiresAt);
      }
      return node;
    }
  }

  /**
   * Send a crypto transfer to a deposit address.
   *
   * @param address deposit address
   * @param asset asset code, for example {@code usdc}
   * @param network network, for example {@code solana}
   * @param amount asset amount, as a decimal string
   * @param expiresAt when the deposit expires, ISO 8601
   * @param memo memo or tag some networks need
   */
  record PushTransfer(
      String address,
      String asset,
      String network,
      String amount,
      String expiresAt,
      @Nullable String memo)
      implements NextAction {
    @Override
    public String type() {
      return "push_transfer";
    }

    @Override
    public JsonNode toJson() {
      ObjectNode node =
          Json.MAPPER
              .createObjectNode()
              .put("type", type())
              .put("address", address)
              .put("asset", asset)
              .put("network", network)
              .put("amount", amount)
              .put("expires_at", expiresAt);
      if (memo != null) {
        node.put("memo", memo);
      }
      return node;
    }
  }

  /**
   * An action this version of the SDK does not know yet, as sent.
   *
   * @param json the action as the API sent it
   */
  record Unknown(JsonNode json) implements NextAction {
    @Override
    public String type() {
      return json.path("type").asText("");
    }

    @Override
    public JsonNode toJson() {
      return json;
    }
  }
}
