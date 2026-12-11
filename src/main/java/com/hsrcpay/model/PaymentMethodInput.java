package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonValue;
import com.hsrcpay.param.CryptoInput;
import com.hsrcpay.param.WalletInput;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * The payment method of a confirm: a saved method, card data, a provider-hosted card page, a wallet
 * or a crypto asset. Immutable.
 *
 * <pre>{@code
 * PaymentMethodInput card = PaymentMethodInput.card(
 *     Card.builder().name("Ada Lovelace").pan("4242424242424242")
 *         .month("12").year("2030").cvv("123").build());
 * PaymentMethodInput saved = PaymentMethodInput.saved("pm_test_1");
 * }</pre>
 */
public final class PaymentMethodInput {
  private final String kind;
  private final @Nullable Object data;
  private final boolean save;

  private PaymentMethodInput(String kind, @Nullable Object data, boolean save) {
    this.kind = kind;
    this.data = data;
    this.save = save;
  }

  /**
   * A saved payment method, sent as {@code { "id": .. }}.
   *
   * @param paymentMethodId the payment method id
   * @return the input
   */
  public static PaymentMethodInput saved(String paymentMethodId) {
    return new PaymentMethodInput(
        "saved", Objects.requireNonNull(paymentMethodId, "paymentMethodId"), false);
  }

  /**
   * Card data, not saved.
   *
   * @param card the card
   * @return the input
   */
  public static PaymentMethodInput card(Card card) {
    return new PaymentMethodInput("card", Objects.requireNonNull(card, "card"), false);
  }

  /**
   * A card the payment provider's own page collects. The request carries no card data and the card
   * cannot be saved.
   *
   * @return the input
   */
  public static PaymentMethodInput hostedCard() {
    return new PaymentMethodInput("hosted_card", null, false);
  }

  /**
   * A wallet such as Cash App Pay or Papara, not saved.
   *
   * @param wallet the wallet
   * @return the input
   */
  public static PaymentMethodInput wallet(WalletInput wallet) {
    return new PaymentMethodInput("wallet", Objects.requireNonNull(wallet, "wallet"), false);
  }

  /**
   * A crypto asset on a network, not saved.
   *
   * @param crypto the asset and network
   * @return the input
   */
  public static PaymentMethodInput crypto(CryptoInput crypto) {
    return new PaymentMethodInput("crypto", Objects.requireNonNull(crypto, "crypto"), false);
  }

  /**
   * Asks the API to save an inline card, wallet or crypto method for later payments. No effect on a
   * saved method or a hosted card.
   *
   * @param save whether to save the method
   * @return a copy with the flag
   */
  public PaymentMethodInput save(boolean save) {
    boolean inline = kind.equals("card") || kind.equals("wallet") || kind.equals("crypto");
    return new PaymentMethodInput(kind, data, inline && save);
  }

  /**
   * The wire form.
   *
   * @return the JSON object as a map
   */
  @JsonValue
  public Map<String, Object> toJson() {
    Map<String, Object> json = new LinkedHashMap<>();
    switch (kind) {
      case "saved" -> json.put("id", Objects.requireNonNull(data));
      case "hosted_card" -> {
        json.put("type", "card");
        json.put("hosted", true);
      }
      default -> {
        json.put("type", kind);
        json.put("data", Objects.requireNonNull(data));
        if (save) {
          json.put("save", true);
        }
      }
    }
    return json;
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof PaymentMethodInput that
        && that.kind.equals(kind)
        && Objects.equals(that.data, data)
        && that.save == save;
  }

  @Override
  public int hashCode() {
    return Objects.hash(kind, data, save);
  }

  @Override
  public String toString() {
    // The card record masks its own number; the other kinds hold no secrets.
    return "PaymentMethodInput[" + kind + (data == null ? "" : ", " + data) + "]";
  }
}
