# Stabilize BranchBoard for its first stable release

## Why

BranchBoard starts from FlorisBoard 0.6.0-alpha02, where the active keyboard3
input path and several settings screens are unfinished. Releasing without an
explicit scope and release gates would ship visible dead ends, incomplete
privacy behavior and unverifiable builds.

## What Changes

- Freeze the first stable release scope and hide or finish every incomplete
  user-facing feature.
- Complete subtype and language-pack management, input actions, clipboard
  integration and incognito privacy behavior.
- Make extension and backup/restore flows safe and fully localized.
- Raise quality gates: zero lint errors, expanded tests, CI matrix,
  reproducible signed releases and up-to-date docs/store metadata.
- Track progress in `backlog.md` and this OpenSpec change until the first
  stable release is published.

## Capabilities

### New Capabilities

- `keyboard-input`: core typing, editing, subtype switching, clipboard and
  gesture actions.
- `privacy-controls`: incognito learning behavior and offline/no-permission
  guarantees.
- `localization-settings`: subtype management, language-pack management and
  resource-backed UI strings.
- `data-lifecycle`: backup/restore and extension import/edit/export safety.
- `release-quality`: no dead-end surfaces, static checks, test matrix,
  reproducible artifacts and docs scope.

### Modified Capabilities

None.

## Impact

Updates input controller, NLP manager, settings/localization, backup/restore,
extension lifecycle, CI workflows, release configuration, docs and store
metadata. Keeps the BranchBoard application ID, Kotlin namespace and extension
format compatibility unchanged.
