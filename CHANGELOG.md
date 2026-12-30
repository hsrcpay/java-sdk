# Changelog

## [1.0.0-rc.6](https://github.com/hsrcpay/java-sdk/compare/v1.0.0-rc.5...v1.0.0-rc.6) (2026-12-30)


### Features

* unknown outcomes, longer payment timeouts and the current API ([#14](https://github.com/hsrcpay/java-sdk/issues/14)) ([467617f](https://github.com/hsrcpay/java-sdk/commit/467617f27188a3c8ff40515cce88590a6e7c50c5))

## [1.0.0-rc.5](https://github.com/hsrcpay/java-sdk/compare/v1.0.0-rc.4...v1.0.0-rc.5) (2026-12-28)


### ⚠ BREAKING CHANGES

* ConnectionToken and the actor type CONNECTOR ([#11](https://github.com/hsrcpay/java-sdk/issues/11))

### Features

* ConnectionToken and the actor type CONNECTOR ([#11](https://github.com/hsrcpay/java-sdk/issues/11)) ([7bc0922](https://github.com/hsrcpay/java-sdk/commit/7bc09228c29dfb216018d3cef011023f416196e8))

## [1.0.0-rc.4](https://github.com/hsrcpay/java-sdk/compare/v1.0.0-rc.3...v1.0.0-rc.4) (2026-12-26)


### ⚠ BREAKING CHANGES

* the parameters follow the API, see UPGRADING.md.
    - UpdateCustomerParams has no address, city, state and zip any more. Use the customer addresses calls.
    - Amounts of checkout sessions, customer credits, pending invoice items and invoice lines are integers.
    - Payment link amounts are text of digits.
    - Invoice line periods and billingCycleAnchor are ISO 8601 text.
    - includeStats and includeArchived are boolean. guest and hasActiveSubscription are BooleanText.
    - RetrievePaymentProviderParamsSandboxMode is now BooleanText.
    - Updating an account returns AccountUpdateResult. The card preferences of a confirmation have their own type.
    - A query flag set to false is sent. It was left out before.

### Features

* account requirements, card lookup, typed amounts and false query flags ([#8](https://github.com/hsrcpay/java-sdk/issues/8)) ([100741b](https://github.com/hsrcpay/java-sdk/commit/100741bdfba4bff29d41009835a8650b69e39dbe))

## [1.0.0-rc.3](https://github.com/hsrcpay/java-sdk/compare/v1.0.0-rc.2...v1.0.0-rc.3) (2026-12-23)


### Features

* regenerate from the HSRCPay API 2026-12-19 ([3a67e9c](https://github.com/hsrcpay/java-sdk/commit/3a67e9cd0b3e51401c70ca0a869b0bda327b896a))
* regenerate from the HSRCPay API 2026-12-19 ([fc18569](https://github.com/hsrcpay/java-sdk/commit/fc185695ac39e52aa8734386ddd8e57e3d15187b))

## [1.0.0-rc.2](https://github.com/hsrcpay/java-sdk/compare/v1.0.0-rc.1...v1.0.0-rc.2) (2026-12-22)


### ⚠ BREAKING CHANGES

* names and signatures change. UPGRADING.md lists each one.

### Features

* generate the SDK from the OpenAPI document with sdkgen ([#4](https://github.com/hsrcpay/java-sdk/issues/4)) ([73bdfc1](https://github.com/hsrcpay/java-sdk/commit/73bdfc1859e81325864de7158b06256e04d44368))

## 1.0.0-rc.1 (2026-12-11)


### Features

* HSRCPay Java SDK ([20346b7](https://github.com/hsrcpay/java-sdk/commit/20346b741a4c33c106175223bbcbfd9f3fb6a3c9))
