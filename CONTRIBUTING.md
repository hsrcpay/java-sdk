# Contributing to hsrcpay-java

Thanks for helping improve the HSRCPay Java SDK. Please read the [Code of Conduct](CODE_OF_CONDUCT.md) first.

## Ground rules

- **Tests required.** Bug fixes need a regression test, features need tests. Tests run against the local mock
  server in `src/test/java/com/hsrcpay/testing`, never against the live API or the sandbox.
- **Generated code.** Everything under `src/main` is written by [sdkgen](https://github.com/hsrcpay/sdk-generator) from
  the HSRCPay OpenAPI document and `sdkgen.yaml`; never edit it by hand. A missing feature goes into the generator, the
  spec, or (for OAuth) `.sdkgen/templates`. The "Regenerate SDK" workflow does this every day.
- **Never break reading.** Models ignore unknown fields, and enums keep a new API value instead of failing.
- **Keep the dependency list short.** Jackson only. New runtime dependencies need a very good reason.

## Development

JDK 21 builds the project (the jar targets Java 17). The Gradle wrapper downloads everything else.

```sh
./gradlew spotlessApply  # google-java-format, tests only
./gradlew build          # format check, Checkstyle, Javadoc and tests
./gradlew test -PtestJava=17   # the tests on another installed JDK
HSRCPAY_OPENAPI=openapi.json sdkgen generate   # regenerate src/main
```

## Layout

- `com.hsrcpay`: the clients, one service per API resource, `Page`, the exceptions, `Webhook` and OAuth.
- `com.hsrcpay.models`: responses, enums and request parameters.
- `.sdkgen/templates`: the sources of the OAuth classes.
- `src/test/resources/com/hsrcpay/endpoints.json`: the request of every service method. `EndpointsTest` calls every
  method against the mock server and checks it; a method without a row fails.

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
