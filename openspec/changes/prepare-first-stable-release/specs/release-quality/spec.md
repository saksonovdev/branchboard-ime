# Release Quality

## Purpose

Define the quality, verification and distribution gates a BranchBoard stable
release must satisfy.

## ADDED Requirements

### Requirement: No dead-end surfaces

Every visible settings entry, button and action in a stable build SHALL lead to
working functionality; placeholder screens and `TODO()` paths SHALL be hidden
or implemented.

#### Scenario: Settings navigation audit

- **WHEN** the release candidate settings and keyboard UI are traversed
- **THEN** no entry opens an empty screen, crashes or invokes an unimplemented path

### Requirement: Static checks pass

A stable release SHALL pass Android lint with zero errors, XML and placeholder
validation, Markdown/YAML/link checks, secret scanning and a clean diff check.

#### Scenario: Release check

- **WHEN** the release candidate is validated in CI or locally
- **THEN** lint reports zero errors and all structure, resource and secret checks succeed

### Requirement: Automated tests cover the release matrix

Unit and instrumentation tests SHALL cover core typing, subtype switching,
privacy controls, backup/restore and extension flows on the agreed Android API
and form-factor matrix.

#### Scenario: Release test run

- **WHEN** the release candidate test suite runs
- **THEN** unit tests and instrumentation tests pass on the agreed API levels and portrait/landscape configurations

### Requirement: Release artifacts are verifiable

Stable releases SHALL use a BranchBoard-owned version and signing key, provide
reproducible build instructions and checksums, and publish the signing
certificate hash.

#### Scenario: Verify a release APK

- **WHEN** a user downloads the stable APK
- **THEN** its signature, certificate hash and checksum match the published values and rebuilding from the tagged commit produces the documented result

### Requirement: Documentation matches the stable scope

README, ROADMAP, CONTRIBUTING, PRIVACY and store metadata SHALL describe the
actual feature set and known limitations of the stable release.

#### Scenario: Scope review

- **WHEN** the stable release is prepared
- **THEN** docs and store metadata no longer advertise unfinished features as available and link to the current backlog and OpenSpec tracking
