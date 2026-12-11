# Contributing to hsrcpay-java

Thanks for helping improve the HSRCPay Java SDK. Please read the [Code of Conduct](CODE_OF_CONDUCT.md) first.

## Ground rules

- **Tests required.** Bug fixes need a regression test, features need tests. Tests run against the local mock
  server in `src/test/java/com/hsrcpay/testing`, never against the live API or the sandbox.
- **The API is the contract.** Request and response types mirror the HSRCPay API. The SDK does not copy the API's
  value rules (minimums, patterns): the API validates and answers clearly.
- **Never break reading.** Models ignore unknown fields, and string enums extend `ApiEnum` so that a new API value
  is kept instead of failing.
- **Keep the dependency list short.** Jackson and JSpecify only. New runtime dependencies need a very good reason.
- **Document public types and methods.** Javadoc runs with `-Werror`.
- **Mask secrets.** A type that holds a key, a card number, a CVV, a token or a webhook secret masks it in
  `toString()`.

## Development

JDK 21 builds the project (the jar targets Java 17). The Gradle wrapper downloads everything else.

```sh
./gradlew spotlessApply  # google-java-format
./gradlew build          # format check, Checkstyle, Javadoc and tests
./gradlew test -PtestJava=17   # the tests on another installed JDK
```

## Layout

- `com.hsrcpay`: the clients, `Call`, `Page`, `Params`, `ApiEnum`, the exceptions and `Webhook`.
- `com.hsrcpay.internal`: transport, retries, request building and JSON. Not public API.
- `com.hsrcpay.model`: responses and enums; `com.hsrcpay.param`: request parameters.
- `com.hsrcpay.service`: one class per API resource. `Refunds` is the smallest complete example.
- `com.hsrcpay.oauth`: OAuth for installed plugins.
- `src/test/resources/com/hsrcpay/endpoints.tsv`: the route of every service method. `EndpointsTest` calls every
  method against the mock server and checks it. Add a row when you add a method.

## Branching and releases

`main` is the only long-lived branch. Open pull requests against `main`; they are squash merged, and the pull
request title must be a [Conventional Commit](https://www.conventionalcommits.org/) (`feat: ...`, `fix: ...`)
because it becomes the release note. Releases are cut by release-please; see [docs/releasing.md](docs/releasing.md).

## Pull request process

1. Open an issue first for large changes or new API surface.
2. Create a topic branch from `main`, keep the pull request small and focused.
3. Fill in the pull request template and make sure CI is green.
4. A maintainer review (see `.github/CODEOWNERS`) is required before merge.

## Licensing

This repository is under the [HSRCPAY API Client License](LICENSE). By submitting a contribution you confirm that you
have the right to submit it and that it is provided under the same license.

## Security

Do not open public issues for vulnerabilities. See [SECURITY.md](SECURITY.md).
