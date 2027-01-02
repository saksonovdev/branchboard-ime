# Data Lifecycle

## Purpose

Make backup, restore and extension lifecycle operations safe, complete and
recoverable without corrupting user data.

## ADDED Requirements

### Requirement: Backup and restore preserve data

Backup and restore SHALL round-trip settings, keyboard files, user dictionary
and selected clipboard data, and SHALL warn accurately about foreign or newer
backups.

#### Scenario: Round trip on clean install

- **WHEN** a user exports a backup and restores it on a clean BranchBoard install
- **THEN** selected settings, dictionaries, extensions and clipboard items are restored

#### Scenario: Foreign backup

- **WHEN** a backup from FlorisBoard or another vendor is selected
- **THEN** the UI shows the different-vendor warning and validates the archive before restoring

### Requirement: Extension lifecycle is safe

Import, update, edit, export and delete operations on extensions SHALL validate
manifests and SHALL NOT corrupt an indexed extension when an operation fails.

#### Scenario: Valid and invalid import

- **WHEN** a user imports a valid or invalid extension archive
- **THEN** a valid archive is imported and an invalid one is rejected with a visible error without changing existing extensions

#### Scenario: Failed edit keeps extension usable

- **WHEN** editing or saving an extension fails
- **THEN** the previous working extension remains indexed and usable

### Requirement: Unfinished extension surfaces are hidden

Extension features without working implementations, including dependency
management, SHALL NOT be presented as functional in the stable build.

#### Scenario: Open extension editor

- **WHEN** a user opens an extension from the stable UI
- **THEN** only implemented edit actions are available and unfinished controls are hidden or disabled with an explanation
