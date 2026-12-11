package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.hsrcpay.internal.Json;
import com.hsrcpay.param.CreateCryptoPaymentMethod;
import java.util.Objects;

/**
 * The body of {@code paymentMethods().create(...)}: a wallet or a crypto method, tagged with {@code
 * kind}. The service builds it; you pass a {@link CreateWalletPaymentMethod} or a {@link
 * CreateCryptoPaymentMethod}.
 */
public final class CreatePaymentMethod {
  private final String kind;
  private final Object method;

  private CreatePaymentMethod(String kind, Object method) {
    this.kind = kind;
    this.method = Objects.requireNonNull(method, "method");
  }

  /**
   * A wallet such as Cash App Pay or Papara.
   *
   * @param wallet the wallet method
   * @return the body
   */
  public static CreatePaymentMethod wallet(CreateWalletPaymentMethod wallet) {
    return new CreatePaymentMethod("wallet", wallet);
  }

  /**
   * A crypto asset on one network.
   *
   * @param crypto the crypto method
   * @return the body
   */
  public static CreatePaymentMethod crypto(CreateCryptoPaymentMethod crypto) {
    return new CreatePaymentMethod("crypto", crypto);
  }

  /**
   * The wire form: the method's fields plus {@code kind}.
   *
   * @return the JSON object
   */
  @JsonValue
  public ObjectNode toJson() {
    ObjectNode node = Json.MAPPER.createObjectNode().put("kind", kind);
    node.setAll((ObjectNode) Json.MAPPER.valueToTree(method));
    return node;
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof CreatePaymentMethod that
        && that.kind.equals(kind)
        && that.method.equals(method);
  }

  @Override
  public int hashCode() {
    return Objects.hash(kind, method);
  }

  @Override
  public String toString() {
    return "CreatePaymentMethod[" + kind + ", " + method + "]";
  }
}
