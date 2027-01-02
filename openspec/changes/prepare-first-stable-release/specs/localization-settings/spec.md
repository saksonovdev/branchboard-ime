# Localization Settings

## Purpose

Provide complete keyboard subtype and language-pack management and
resource-backed user-facing text throughout the app.

## ADDED Requirements

### Requirement: Subtypes can be managed

Users SHALL be able to view, add, edit, delete and select keyboard subtypes
through settings, including locale, layout and NLP provider choices.

#### Scenario: Add and select subtype

- **WHEN** the user adds a subtype with a locale and layout and selects it
- **THEN** the subtype persists and becomes available for typing

#### Scenario: Edit and delete subtype

- **WHEN** the user edits or deletes an existing subtype
- **THEN** the change is reflected in the subtype list and input switcher without leaving orphaned references

### Requirement: Language pack management works or is hidden

The language-pack settings entry SHALL open a working manager for installed
packs, or SHALL be hidden from the stable build when the manager is not
implemented.

#### Scenario: Open language pack manager

- **WHEN** the user opens the language-pack entry in the stable build
- **THEN** installed packs are shown with their available actions, or the entry is not present

### Requirement: User-facing strings use resources

All user-facing text in shipped screens SHALL come from Android string
resources with valid placeholders and locale fallback.

#### Scenario: Settings and restore screens

- **WHEN** shipped screens such as restore and setup are inspected or rendered in another locale
- **THEN** no hardcoded user-facing English literals remain and missing translations fall back cleanly
