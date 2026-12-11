package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.hsrcpay.internal.Json;
import com.hsrcpay.param.SampleCard;
import java.util.Objects;

/** The payment method of a sample payment, tagged by {@code kind}. Immutable. */
public final class SampleMethod {
  private final ObjectNode json;

  private SampleMethod(ObjectNode json) {
    this.json = json;
  }

  /**
   * A card.
   *
   * @param card facts of the card
   * @return the method
   */
  public static SampleMethod card(SampleCard card) {
    ObjectNode node = Json.MAPPER.createObjectNode().put("kind", "card");
    node.setAll((ObjectNode) Json.MAPPER.valueToTree(Objects.requireNonNull(card, "card")));
    return new SampleMethod(node);
  }

  /**
   * A crypto asset.
   *
   * @param asset asset code, for example {@code usdc}
   * @param network network, for example {@code solana}
   * @return the method
   */
  public static SampleMethod crypto(String asset, String network) {
    return new SampleMethod(
        Json.MAPPER
            .createObjectNode()
            .put("kind", "crypto")
            .put("asset", Objects.requireNonNull(asset, "asset"))
            .put("network", Objects.requireNonNull(network, "network")));
  }

  /**
   * A wallet.
   *
   * @param methodKey method key, for example {@code wallet:cash_app_pay}
   * @return the method
   */
  public static SampleMethod wallet(String methodKey) {
    return keyed("wallet", methodKey);
  }

  /**
   * A bank debit.
   *
   * @param methodKey method key
   * @return the method
   */
  public static SampleMethod bankDebit(String methodKey) {
    return keyed("bank_debit", methodKey);
  }

  /**
   * A bank transfer.
   *
   * @param methodKey method key
   * @return the method
   */
  public static SampleMethod bankTransfer(String methodKey) {
    return keyed("bank_transfer", methodKey);
  }

  private static SampleMethod keyed(String kind, String methodKey) {
    return new SampleMethod(
        Json.MAPPER
            .createObjectNode()
            .put("kind", kind)
            .put("method_key", Objects.requireNonNull(methodKey, "methodKey")));
  }

  /**
   * The wire form.
   *
   * @return a copy of the JSON object
   */
  @JsonValue
  public ObjectNode toJson() {
    return json.deepCopy();
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof SampleMethod that && that.json.equals(json);
  }

  @Override
  public int hashCode() {
    return json.hashCode();
  }

  @Override
  public String toString() {
    return "SampleMethod" + json;
  }
}
