# HSRCPay Java SDK

[![Maven Central](https://img.shields.io/maven-central/v/com.hsrcpay/hsrcpay-java.svg)](https://central.sonatype.com/artifact/com.hsrcpay/hsrcpay-java)
[![CI](https://github.com/hsrcpay/java-sdk/actions/workflows/ci.yaml/badge.svg)](https://github.com/hsrcpay/java-sdk/actions/workflows/ci.yaml)

The official Java SDK for [HSRCPay](https://hsrcpay.com), the payment orchestration platform: payments, checkout,
subscriptions, invoices and webhooks with typed requests and responses, built-in retries and idempotency.

- Typed parameters and responses for the whole v1 API a secret key can call, plus OAuth for installed plugins.
- Blocking `execute()` and non-blocking `executeAsync()` (`CompletableFuture`) on every call.
- One exception hierarchy, with the HTTP status, the API's error code and the request id.
- Safe automatic retries with backoff; `Retry-After` is honored.
- Java 17 or newer, Kotlin friendly. Two dependencies: Jackson and JSpecify (nullness annotations). HTTP uses the
  JDK's `java.net.http.HttpClient`.

## Install

Gradle (Kotlin DSL):

<!-- x-release-please-start-version -->
```kotlin
implementation("com.hsrcpay:hsrcpay-java:1.0.0-rc.1")
```

Maven:

```xml
<dependency>
  <groupId>com.hsrcpay</groupId>
  <artifactId>hsrcpay-java</artifactId>
  <version>1.0.0-rc.1</version>
</dependency>
```
<!-- x-release-please-end -->

## Quick start

```java
import com.hsrcpay.HsrcpayClient;
import com.hsrcpay.model.Card;
import com.hsrcpay.model.ConfirmedPayment;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.Payment;
import com.hsrcpay.model.PaymentMethodInput;
import com.hsrcpay.param.ConfirmPayment;
import com.hsrcpay.param.CreatePayment;

HsrcpayClient client = HsrcpayClient.create(System.getenv("HSRCPAY_API_KEY"));

// 25.00 USD: amounts are integers in minor units.
Payment payment =
    client.payments().create(CreatePayment.builder().amount(2500L).currency(Currency.USD).build()).execute();

Card card =
    Card.builder().name("Ada Lovelace").pan("4242424242424242").month("12").year("2030").cvv("123").build();
ConfirmedPayment confirmed =
    client.payments()
        .confirm(payment.id(), ConfirmPayment.builder(PaymentMethodInput.card(card)).build())
        .idempotencyKey("confirm-" + payment.id())
        .execute();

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
    HsrcpayClient.builder("sk_test_...")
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
| Catalog | `products()` with `prices()` and `features()`; `prices()`, `features()` |
| Checkout | `checkoutSessions()`, `paymentLinks()` |
| Billing | `subscriptions()`, `invoices()`, `billingSettings()`, `meters()`, `meterEvents()` |
| Account | `account()`, `webhooks()`, `reports()`, `search()` |

Packages: `com.hsrcpay` (clients, `Call`, `Page`, exceptions, `Webhook`), `com.hsrcpay.model` (responses, enums and
the value types you pass in), `com.hsrcpay.param` (request parameters), `com.hsrcpay.service` (the resource APIs)
and `com.hsrcpay.oauth`. Anything under `com.hsrcpay.internal` is not public API.

Every method returns a lazy `Call`. Nothing is sent until you run it, and you can adjust one call first:

```java
Payment payment =
    client.payments().retrieve("pmt_...").timeout(Duration.ofSeconds(5)).maxRetries(0).execute();

CompletableFuture<Payment> later = client.payments().retrieve("pmt_...").executeAsync();
```

Lists return a `Page<T>` with `data()`, `total()`, `page()`, `limit()`, `pages()` and `hasNext()`:

```java
Page<Customer> customers = client.customers().list(ListCustomers.builder().limit(50).build()).execute();
```

Parameters are immutable and built with `builder(..)`, which takes the required fields. A setter given `null` leaves
the field out; for the few fields the API lets you clear, the setter documents that `null` is sent. A field this SDK
does not know yet can be sent with `putExtra(key, value)`.

## Errors

Every exception is an unchecked `HsrcpayException` with a `kind()` and `isRetryable()`:

```java
try {
  Payment payment = client.payments().retrieve("pmt_...").execute();
} catch (HsrcpayApiException e) {
  if (e.kind() == ErrorKind.NOT_FOUND) {
    System.out.println("no such payment");
  } else {
    // The request id is what support asks for.
    System.err.println(e.getMessage() + " code=" + e.errorCode() + " request=" + e.requestId());
  }
} catch (HsrcpayException e) {
  // HsrcpayConnectionException, HsrcpayTimeoutException, HsrcpayValidationException, ...
  System.err.println(e.kind() + ": " + e.getMessage());
}
```

`executeAsync()` futures fail with the same exceptions. A declined card is not an error: `confirm` succeeds and
`confirmResult().ok()` is `false`.

## Retries and idempotency

A call that fails on the network, times out, or is answered with `429`, `502`, `503` or `504` is sent again with
exponential backoff (2 retries by default) when repeating it cannot have a second effect:

- every `GET`, `PUT` and `DELETE`, except saving a routing policy, which writes a new version each time;
- `payments().confirm(..)` when you give it an `.idempotencyKey(..)`. The API honors the key on this endpoint only,
  so a repeated confirm never charges twice.

Every other `POST` and `PATCH` is sent once. When the API asks to wait longer than 8 seconds (`Retry-After`), the
call fails at once, with the wait in `HsrcpayApiException.retryAfter()`.

## Webhooks

Verify a delivery on the exact bytes you received, before any JSON parsing:

```java
// `body` is the raw request body, `signature` the value of the X-Hsrcpay-Signature header.
WebhookEvent event = Webhook.constructEvent(body, signature, webhookSecret);
if (event.event().equals("payment.succeeded")) {
  System.out.println("payment " + event.metadata().subjectId() + " succeeded");
}
```

`Webhook.verifySignature(..)` only checks the signature. The scheme has no timestamp, so deduplicate on `event.id()`.

## OAuth for plugins

Plugins and platform connectors that merchants install use OAuth (authorization code with PKCE) instead of a
secret key:

```java
OAuth oauth = OAuth.builder("hsrcpay_myplugin").clientSecret(clientSecret).build();

Pkce pkce = Pkce.generate(); // keep pkce.verifier() with the user's session
URI consent = oauth.authorizeUrl("https://myplugin.example/callback", pkce.challenge(), state);

// On the callback, after checking `state`:
InstallationToken token = oauth.exchangeCode(code, pkce.verifier(), "https://myplugin.example/callback").execute();
HsrcpayClient client = HsrcpayClient.withAccessToken(token.accessToken()).build();
```

Access tokens live 15 minutes. Trade the refresh token for new ones with `oauth.refresh(..)`, and store the new
refresh token every time: each one works once.

## Kotlin

The SDK is plain Java with JSpecify nullness annotations, so Kotlin sees non-null and nullable types correctly:

```kotlin
val client = HsrcpayClient.create(System.getenv("HSRCPAY_API_KEY"))
val refund = client.refunds().retrieve("re_...").execute()
// In coroutines: client.refunds().retrieve("re_...").executeAsync().await() (kotlinx-coroutines-jdk8)
```

## Compatibility

The API can add fields and enum values at any time. Models ignore fields they do not know, and enums keep an
unknown value (`PaymentStatus.of("NEW_STATUS")`) instead of failing, so a running integration keeps working.
Secret values (keys, card numbers, CVVs, webhook secrets, tokens) are masked in every `toString()`.

## Development

```sh
./gradlew build          # format check, Checkstyle, Javadoc and tests
./gradlew spotlessApply  # format the code
```

The tests run against a local mock server, never against the live API. See [CONTRIBUTING.md](CONTRIBUTING.md).

## License

[HSRCPAY API Client License](LICENSE). Copyright Phine Up LLC.
