# HSRCPay Java SDK

[![Maven Central](https://img.shields.io/maven-central/v/com.hsrcpay/hsrcpay-java.svg)](https://central.sonatype.com/artifact/com.hsrcpay/hsrcpay-java)
[![CI](https://github.com/hsrcpay/java-sdk/actions/workflows/ci.yaml/badge.svg)](https://github.com/hsrcpay/java-sdk/actions/workflows/ci.yaml)

The official Java SDK for [HSRCPay](https://hsrcpay.com), the payment orchestration platform: payments, checkout,
subscriptions, invoices and webhooks with typed requests and responses, built-in retries and idempotency.

- Typed parameters and responses for the merchant v1 API, customer wallets included, plus OAuth for installed plugins.
- One exception hierarchy, with the HTTP status, the API's error code and the request id.
- Safe automatic retries with backoff and idempotency keys; `Retry-After` is honored.
- Java 17 or newer, Kotlin friendly. One dependency: Jackson. HTTP uses the JDK's `java.net.http.HttpClient`.

The client code is generated from the HSRCPay OpenAPI document with
[sdkgen](https://github.com/hsrcpay/sdk-generator). Coming from an earlier release candidate? See
[UPGRADING.md](UPGRADING.md).

## Install

Gradle (Kotlin DSL):

<!-- x-release-please-start-version -->
```kotlin
implementation("com.hsrcpay:hsrcpay-java:1.0.0-rc.5")
```

Maven:

```xml
<dependency>
  <groupId>com.hsrcpay</groupId>
  <artifactId>hsrcpay-java</artifactId>
  <version>1.0.0-rc.5</version>
</dependency>
```
<!-- x-release-please-end -->

## Quick start

```java
import com.hsrcpay.HsrcpayClient;
import com.hsrcpay.RequestOptions;
import com.hsrcpay.models.*;

HsrcpayClient client = HsrcpayClient.builder().apiKey(System.getenv("HSRCPAY_API_KEY")).build();

// 25.00 USD: amounts are integers in minor units.
Payment payment =
    client.payments().create(CreatePaymentParams.builder().amount(2500L).currency(Currency.USD).build());

NewPaymentMethod card =
    NewPaymentMethod.builder()
        .type(NewPaymentMethodType.CARD)
        .data(
            CardData.builder()
                .name("Ada Lovelace")
                .pan("4242424242424242")
                .month("12")
                .year("2030")
                .cvv("123")
                .build())
        .build();
PaymentConfirmResult confirmed =
    client
        .payments()
        .confirm(
            payment.id(),
            ConfirmPaymentParams.builder().paymentMethod(card).build(),
            RequestOptions.builder().idempotencyKey("confirm-" + payment.id()).build());

System.out.println(confirmed.payment().id() + " is " + confirmed.payment().status());
```

A key that contains `_test_` works in the sandbox; there is no separate environment option.

## Clients

| Client | Key | Where | What it can do |
| --- | --- | --- | --- |
| `HsrcpayClient` | secret, `sk_...` | your server | everything below |
| `HsrcpayPublicClient` | publishable, `pk_...` | a browser or app, through your code | read and confirm a payment, and the hosted checkout steps of a session token |

Clients are thread-safe and hold one connection pool: create one and reuse it.

```java
HsrcpayClient client =
    HsrcpayClient.builder()
        .apiKey("sk_test_...")
        .timeout(Duration.ofSeconds(20))
        .maxRetries(3)
        .build();
```

The builder also takes `baseUrl(..)`, `retryDelay(..)` and your own `httpClient(..)` (proxy, executor, TLS).

## Resources

| Area | Accessors on `HsrcpayClient` |
| --- | --- |
| Payments | `payments()`, `charges()`, `refunds()`, `transactions()`, `disputes()` |
| Routing | `routingPlans()`, `routingPolicy()`, `paymentProviders()`, `paymentProviderConfigs()` |
| Customers | `customers()` with `addresses()`, `credits()`, `entitlements()`; `paymentMethods()`, `entitlements()` |
| Wallets | `wallets()` with `transactions()`, `grants()`, `holds()`, `autoTopUp()`; `walletGiftCodes()` |
| Catalog | `products()` with `prices()` and `features()`; `prices()`, `features()` |
| Checkout | `checkoutSessions()`, `paymentLinks()` |
| Billing | `subscriptions()`, `invoices()`, `billingSettings()`, `meters()`, `meterEvents()` |
| Account | `account()` with `requirements()`; `webhooks()`, `reports()`, `search()` |

`payments().lookupCard(..)` takes the first 6 to 8 digits of a card number and returns the card facts and installment
counts. A full card number is refused before anything is sent.

Packages: `com.hsrcpay` (clients, services, `Page`, exceptions, `Webhook`, `OAuth`) and `com.hsrcpay.models`
(responses, enums and request parameters).

A method sends its request at once and returns the result. Pass `RequestOptions` last to adjust one call:

```java
Payment payment =
    client
        .payments()
        .retrieve("pay_...", null, RequestOptions.builder().timeout(Duration.ofSeconds(5)).maxRetries(0).build());
```

To run calls in the background, use your own executor: `CompletableFuture.supplyAsync(() -> client.payments()
.retrieve("pay_..."), executor)`.

Lists return a `Page<T>` with `data()`, `total()`, `page()`, `limit()`, `pages()`, `hasNextPage()` and `nextPage()`.
Iterating a page walks every item of every page:

```java
for (Customer customer : client.customers().list(ListCustomersParams.builder().limit(50.0).build())) {
  System.out.println(customer.id());
}
```

Only the fields you set are sent. A setter given `null` sends `null`, which clears the field where the API allows it.
A missing or invalid field throws a `ValidationException` before anything is sent.

## Wallets

```java
Wallet wallet =
    client
        .wallets()
        .create(CreateWalletParams.builder().currency(Currency.TRY).customerId("cus_...").build());
// Add 50.00 TRY. The key makes a repeated call return the first result.
client.wallets().credit(wallet.id(), CreditWalletParams.builder().amount(5000L).idempotencyKey("welcome-42").build());
```

Put wallet ids in `walletIds(..)` of a checkout session to let its customer pay with them. Do so only for a customer you
have signed in: whoever holds the checkout link can spend the wallet.

## Errors

Every exception is an unchecked `HsrcpayException`; `ErrorKind.of(e)` and `ErrorKind.isRetryable(e)` classify it:

```java
try {
  client.payments().retrieve("pay_...");
} catch (NotFoundException e) {
  System.out.println("no such payment");
} catch (ApiException e) {
  // The message ends with the request id, which support asks for.
  System.err.println(e.getMessage() + " code=" + e.errorCode().orElse("none"));
} catch (HsrcpayException e) {
  // ConnectionException, TimeoutException, ValidationException, ...
  System.err.println(ErrorKind.of(e) + ": " + e.getMessage());
}
```

## Retries and idempotency

A call that fails on the network, times out, or is answered with `429`, `502`, `503` or `504` is sent again with
exponential backoff (2 retries by default) when repeating it cannot have a second effect: every `GET`, `PUT` and
`DELETE`, and every `POST` the API deduplicates. Such a `POST` carries an `Idempotency-Key`, yours or a random one.
`PATCH` is sent once. When the API asks to wait longer than 8 seconds (`Retry-After`), the call fails at once, with the
wait in `ApiException.retryAfter()`.

A `409` with `idempotency_key_in_use` means that an earlier attempt is still running, so the SDK repeats the call with the
same key. If it is still running after the last retry, the call throws `OutcomeUnknownException`. That exception,
`TimeoutException` and `ConnectionException` carry the key in `idempotencyKey()`. The API may have applied such a call.
Repeat it with that key; a new key can charge twice.

Without a timeout of your own an attempt gets 30 seconds, and `payments().confirm`, `capture` and `refund` get 130.

## Webhooks

Verify a delivery on the exact bytes you received, before any JSON parsing:

```java
// `body` is the raw request body, `signature` the value of the X-Hsrcpay-Signature header.
JsonNode event = Webhook.constructEvent(body, signature, webhookSecret);
if (event.path("event").asText().equals("payment.succeeded")) {
  System.out.println("payment " + event.at("/data/object/id").asText() + " succeeded");
}
```

`Webhook.verifySignature(..)` only checks the signature. Deliveries are retried, so deduplicate on the event `id`. Pass a
list of secrets while you rotate one.

## OAuth for plugins

Plugins and platform connectors that merchants install use OAuth (authorization code with PKCE) instead of a
secret key:

```java
OAuth oauth = OAuth.builder("hsrcpay_myplugin").clientSecret(clientSecret).build();

Pkce pkce = Pkce.generate(); // keep pkce.verifier() with the user's session
URI consent = oauth.authorizeUrl("https://myplugin.example/callback", pkce.challenge(), state);

// On the callback, after checking `state`:
ConnectionToken token = oauth.exchangeCode(code, pkce.verifier(), "https://myplugin.example/callback");
HsrcpayClient client = HsrcpayClient.withAccessToken(token.accessToken()).build();
```

Access tokens live 15 minutes. Trade the refresh token for new ones with `oauth.refresh(..)`, and store the new
refresh token every time: each one works once.

## Compatibility

The API can add fields and enum values at any time. Models ignore fields they do not know, and enums keep an
unknown value (`PaymentStatus.of("NEW_STATUS")`) instead of failing, so a running integration keeps working. Any field
of a response can be `null`. Request parameters and OAuth tokens never print their values in `toString()`; responses
do, so do not log a `WebhookSecret`.

## Development

```sh
./gradlew build          # format check, Checkstyle, Javadoc and tests
./gradlew spotlessApply  # format the tests
HSRCPAY_OPENAPI=openapi.json sdkgen generate   # regenerate src/main
```

The tests run against a local mock server, never against the live API. See [CONTRIBUTING.md](CONTRIBUTING.md).

## License

[HSRCPAY API Client License](LICENSE). Copyright Phine Up LLC.
