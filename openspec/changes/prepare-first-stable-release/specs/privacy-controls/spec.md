# Privacy Controls

## Purpose

Keep keyboard input on-device and ensure privacy controls, especially incognito
mode, actually prevent learning and persistence.

## ADDED Requirements

### Requirement: Incognito mode disables learning

While incognito mode is active, the keyboard SHALL NOT train or persist user
input in language models, dictionaries, suggestions or clipboard history.

#### Scenario: Incognito active

- **WHEN** incognito mode is active and the user types text
- **THEN** no words from that session are learned or written to persistent suggestion or dictionary stores

#### Scenario: Leaving incognito mode

- **WHEN** incognito mode is turned off
- **THEN** normal learning resumes without training on the private session

### Requirement: Keyboard stays offline

The default BranchBoard build SHALL NOT request Android's `INTERNET` permission
or contact a network service for typing, suggestions or AI processing.

#### Scenario: Release manifest check

- **WHEN** a release manifest or APK is inspected
- **THEN** it contains no `android.permission.INTERNET` permission and no bundled network-backed AI service
