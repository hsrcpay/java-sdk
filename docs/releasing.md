# Releasing (maintainers)

Releases are cut by [release-please](https://github.com/googleapis/release-please) from the Conventional Commits
on `main`. Nobody edits the version, tags or publishes by hand.

## How a release happens

1. Pull requests are squash merged into `main` with a Conventional Commit title (`feat: ...`, `fix: ...`,
   `feat!: ...` for a breaking change). CI checks the title.
2. On every push to `main` the `Release` workflow updates one open pull request, `chore(main): release X.Y.Z`,
   that bumps the version in `gradle.properties`, `HttpTransport.java` and `README.md` and adds the notes to
   `CHANGELOG.md`.
3. Merging that pull request creates the tag `vX.Y.Z` and the GitHub release. The same workflow run then builds
   and tests the tag again and publishes the signed artifacts to Maven Central
   (`./gradlew publishToMavenCentral`). They are searchable on central.sonatype.com within about 30 minutes.

## Versions

The project follows [Semantic Versioning](https://semver.org/). Releases are pre-releases for now
(`release-please-config.json`: `"versioning": "prerelease"`, `"prerelease-type": "rc"`), so each release
increments the suffix: `1.0.0-rc.1`, `1.0.0-rc.2`, ...

- To pick a version, merge a commit (an empty one is fine) whose message has the footer
  `Release-As: 1.0.0`. The first release used `Release-As: 1.0.0-rc.1`.
- After the stable `1.0.0`, remove `versioning`, `prerelease` and `prerelease-type` from
  `release-please-config.json` so releases follow the commits: `fix` is a patch, `feat` a minor, `!` a major.

## One-time setup (done)

### Maven Central

1. Account on [central.sonatype.com](https://central.sonatype.com) with the namespace `com.hsrcpay`, verified by
   a DNS TXT record on hsrcpay.com.
2. **Account > Generate User Token**. Its username and password are the repository secrets
   `MAVEN_CENTRAL_USERNAME` and `MAVEN_CENTRAL_PASSWORD`.

### GPG signing key

Maven Central requires every artifact to be signed.

```sh
gpg --full-generate-key                 # RSA 4096, no expiry, name "HSRCPay Release"
gpg --list-secret-keys --keyid-format=long
gpg --keyserver keyserver.ubuntu.com --send-keys <KEYID>   # Central checks the public key here
gpg --armor --export-secret-keys <KEYID>                   # the whole block is GPG_PRIVATE_KEY
```

The repository secrets are `GPG_PRIVATE_KEY` (the ASCII-armored private key, including the BEGIN and END lines)
and `GPG_PASSPHRASE`. Keep a backup of the key outside GitHub.

### GitHub

- **Settings > Actions > General > Workflow permissions**: allow GitHub Actions to create and approve pull
  requests (release-please opens the release pull request).
- Secrets: `MAVEN_CENTRAL_USERNAME`, `MAVEN_CENTRAL_PASSWORD`, `GPG_PRIVATE_KEY`, `GPG_PASSPHRASE`.

## When publishing fails

The tag and the GitHub release exist already. Fix the cause, then re-run the failed `publish` job of that
`Release` run. A version that reached Maven Central can never be replaced: release a new version instead.
