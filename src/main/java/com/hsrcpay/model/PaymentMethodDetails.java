package com.hsrcpay.model;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * The kind-specific fields of a payment method, read with the shape of its {@code kind}. See {@link
 * PaymentMethod#typedDetails()}.
 */
public sealed interface PaymentMethodDetails
    permits PaymentMethodDetails.Card,
        PaymentMethodDetails.Wallet,
        PaymentMethodDetails.BankDebit,
        PaymentMethodDetails.BankTransfer,
        PaymentMethodDetails.Crypto,
        PaymentMethodDetails.Other {

  /**
   * A card.
   *
   * @param details the card fields
   */
  record Card(CardDetails details) implements PaymentMethodDetails {}

  /**
   * A wallet.
   *
   * @param details the wallet fields
   */
  record Wallet(WalletDetails details) implements PaymentMethodDetails {}

  /**
   * A bank debit.
   *
   * @param details the bank debit fields
   */
  record BankDebit(BankDebitDetails details) implements PaymentMethodDetails {}

  /**
   * A bank transfer.
   *
   * @param details the bank transfer fields
   */
  record BankTransfer(BankTransferDetails details) implements PaymentMethodDetails {}

  /**
   * A crypto asset on one network.
   *
   * @param details the crypto fields
   */
  record Crypto(CryptoDetails details) implements PaymentMethodDetails {}

  /**
   * A kind or shape this version of the SDK does not know yet.
   *
   * @param json the details as sent
   */
  record Other(JsonNode json) implements PaymentMethodDetails {}
}
