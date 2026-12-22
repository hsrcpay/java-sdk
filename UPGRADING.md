# Upgrading from 1.0.0-rc.1

The SDK is now generated from the HSRCPay OpenAPI document with sdkgen. It covers the current API, including customer
wallets, and changes the Java surface.

| Before | Now |
|---|---|
| `com.hsrcpay.model`, `com.hsrcpay.param` | `com.hsrcpay.models` |
| `com.hsrcpay.service.Payments` | `com.hsrcpay.PaymentsService` |
| `com.hsrcpay.oauth.OAuth`, `Pkce`, ... | `com.hsrcpay.OAuth`, `Pkce`, ... |
| `HsrcpayClient.create(key)`, `builder(key)` | `HsrcpayClient.builder().apiKey(key).build()` |
| `payments().retrieve(id).execute()` | `payments().retrieve(id)` |
| `.executeAsync()` | removed; run the call on your own executor |
| `.idempotencyKey(k)`, `.timeout(d)` on the call | `RequestOptions.builder()...build()` as the last argument |
| `CreatePayment`, `ListCustomers` | `CreatePaymentParams`, `ListCustomersParams` |
| `CreateCustomer.builder("Ada")` | `CreateCustomerParams.builder().name("Ada")`; a missing field throws when sent |
| `PaymentMethodInput.card(card)`, `Card` | `NewPaymentMethod` with `CardData` |
| `PaymentMethodInput.saved(id)` | `SavedPaymentMethod.builder().id(id).build()` |
| `putExtra(key, value)` | removed |
| A setter given `null` leaves the field out | it sends `null`; do not call the setter to leave it out |
| `ConfirmedPayment` | `PaymentConfirmResult` |
| `page.hasNext()` | `page.hasNextPage()`; iterating a page walks every page |
| `HsrcpayApiException`, `HsrcpayValidationException`, ... | `ApiException`, `ValidationException`, ...; `ApiException` has one subclass per status |
| `e.kind()`, `e.isRetryable()` on every exception | `ErrorKind.of(e)`, `ErrorKind.isRetryable(e)` |
| `Webhook.verifySignature` returns a boolean | throws `WebhookSignatureException` |
| `Webhook.constructEvent` returns `WebhookEvent` | returns a Jackson `JsonNode` |
| JSpecify annotations | removed, with the dependency |
| No retry of `POST` calls other than a confirm with your own key | Calls the API deduplicates get a random `Idempotency-Key` and are retried |
