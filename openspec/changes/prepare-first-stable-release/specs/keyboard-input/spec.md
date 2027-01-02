# Keyboard Input

## Purpose

Ensure core typing, editing, subtype switching, clipboard actions and gestures
work reliably across supported Android versions and input fields.

## ADDED Requirements

### Requirement: Visible input actions work

Every keyboard action exposed in the keyboard UI or quick-action settings SHALL
execute its documented behavior, or SHALL be hidden from the stable build when
unimplemented.

#### Scenario: Subtype switching actions

- **WHEN** the user triggers show subtype picker, switch to previous subtype or switch to next subtype
- **THEN** the picker opens or the active subtype changes and the selection persists

#### Scenario: Unimplemented action

- **WHEN** an action has no working implementation in the active input path
- **THEN** the stable build does not expose that action in settings or keyboard UI

### Requirement: Editor behavior is consistent

Typing, deleting, selection, Enter/Search/Next and composing-region handling
SHALL follow the active editor contract for plain, multiline and web text fields.

#### Scenario: Common field types

- **WHEN** the user types, deletes and submits text in plain, multiline and web fields
- **THEN** characters, cursor movement and IME actions match the field's `EditorInfo`

#### Scenario: Rotation and subtype changes

- **WHEN** the device rotates or the active subtype changes while a field is focused
- **THEN** keyboard state and text input remain consistent without duplicated or lost characters

### Requirement: Clipboard actions work

Clipboard history, copy and paste actions SHALL operate through the active input
controller and SHALL respect clipboard privacy settings.

#### Scenario: Copy and paste

- **WHEN** the user copies text and triggers a clipboard paste action
- **THEN** the expected item is inserted, or the action explains why it is unavailable when clipboard history is disabled
