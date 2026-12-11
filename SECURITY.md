# Security Policy

## Reporting a vulnerability

Please **do not** open a public issue. Report privately through GitHub's **Report a vulnerability** button
(Security tab, Advisories) on this repository, or email **info@phineup.com**.

Include a description, the affected SDK version, and reproduction steps. You can expect an acknowledgement within
7 days. Please allow reasonable time for a fix before public disclosure.

Never include real API keys, card data or customer data in a report. Rotate any key that was exposed.

## Supported versions

Only the latest released version receives security fixes.

## Scope

In scope: this SDK, its build and release pipeline. Vulnerabilities in the HSRCPay platform or API itself are
reported the same way and routed to the platform team.

## How releases are protected

- Artifacts are published to Maven Central only by the `Release` workflow of this repository, and every artifact
  is signed with the project's GPG key.
- The Maven Central token and the signing key live only in the repository's GitHub Actions secrets.
- `toString()` of the clients, card data, tokens and secrets is masked, so they do not end up in logs by accident.

## For SDK users

- Keep secret API keys (`sk_live_...`) on the server. Never ship them in apps you distribute.
- Use `sk_test_...` keys for development; they use the sandbox.
- Pin the SDK version in your build and watch the GitHub releases for security notes.
