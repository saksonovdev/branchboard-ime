# Design

## Context

BranchBoard is an independently maintained fork of FlorisBoard at
0.6.0-alpha02 (`9093de6d`). The identity PR is merged, but no stable release
exists yet. The active keyboard path uses `keyboard3` (`ImeController`,
`ImeWindow`, `ImeRootView`). The release review found these concrete gaps:

- Localization settings: `SubtypeEditorScreen` is an empty composable, the
  subtype list is commented out in `LocalizationScreen`, and
  `LanguagePackManagerScreen` is empty.
- Input actions: `ImeController` has no-op subtype picker/switch actions and
  TODO paths around clipboard integration; pointer handling is mainly
  validated for phone portrait.
- Privacy: `NlpManager` passes `isPrivateSession = false`, so incognito mode
  does not prevent learning.
- NLP/extensions: `LanguagePackExtension` is commented out/stubbed,
  `FlorisSpellCheckerService` has a TODO, `UserDictionary.reset()` is TODO,
  and extension error handling/dependencies are incomplete.
- Backup UI: restore feedback includes hardcoded English strings; vendor and
  version warnings need clean-install verification.
- Quality: `:app:lintDebug` has 52 baseline errors; CI only builds debug;
  instrumentation tests cover identity only.

## Goals / Non-Goals

**Goals:**

- Ship a stable release with an explicit feature set, no dead-end UI and
  reliable core typing.
- Enforce privacy guarantees: incognito mode does not learn and the default
  build stays offline.
- Establish automated verification, release signing/reproducibility and
  current documentation.

**Non-Goals:**

- Completing the full upstream FlorisBoard 0.6/0.7 roadmap (for example full
  predictive-text parity, a floating keyboard, glide reimplementation, emoji
  rework or a physical-keyboard overhaul) unless explicitly brought into
  release scope.
- Changing the BranchBoard application ID, Kotlin namespace, IME service class
  names or extension file format.
- Adding network-backed or AI services to the keyboard.

## Decisions

1. **Scope freeze before feature work.** Apply a hide-or-finish rule: an
   unfinished feature is either completed and verified or hidden from the
   stable build. Default for 1.0: if suggestions/spell checking, language pack
   management or floating windows cannot be verified, hide or exclude them and
   leave them in the backlog. Alternative: block the release on all inherited
   alpha features; rejected because that turns the fork into a full upstream
   0.6 rewrite.
2. **Fix the active keyboard3 path, not revive legacy code.** Implement input
   actions, state and privacy fixes in the active `ImeController` and
   `NlpManager` path. Alternative: switch back to the legacy keyboard engine;
   rejected because it loses recent upstream input fixes.
3. **Track release work with one OpenSpec change plus `backlog.md`.** OpenSpec
   holds testable requirements and the ordered task checklist; `backlog.md`
   gives the human-readable priority overview and release gate. Update
   checkboxes only after verification and archive the change after release.
4. **Use BranchBoard-owned release identity.** Choose an independent
   `versionName`/`versionCode`, a release signing key and reproducible build
   instructions; publish checksums and the certificate hash. Keep debug, beta
   and Obtainium metadata aligned with the variant application IDs.
5. **Make verification a release gate.** Require zero lint errors, expanded
   unit and instrumentation tests on the agreed API/form-factor matrix, an
   explicit manifest check for no `INTERNET` permission, resource/XML/secret
   checks, and active CI on PRs and `main`.

## Risks / Trade-offs

- [Hidden features reduce 1.0 scope] -> State the scope clearly in README and
  release notes, and keep deferred items in `backlog.md`.
- [Upstream keyboard3 churn] -> Keep identity/localization changes isolated and
  sync upstream deliberately, re-running the release checklist after each sync.
- [Emulator matrix cost/time] -> Prioritize API 26/30/35/37 and key phone/tablet
  orientations; automate what CI can run and record manual checks.
- [Translation quality gaps] -> Enforce resource and placeholder checks,
  fall back to English for missing strings and avoid promising full locale
  coverage for 1.0.
- [Signing key loss blocks updates] -> Document key storage/backup and verify
  reproducible releases before publishing.

## Migration Plan

No data migration from FlorisBoard is required because application IDs differ.
Restoring a FlorisBoard backup shows the existing different-vendor warning;
BranchBoard debug/beta data remains in its own package. Release candidates use
the beta track before stable; rollback is installing the previous signed build
with the same application ID and compatible version code.

## Open Questions

- Confirm the first stable version label (`0.1.0` or `1.0.0`) before tagging;
  this plan and docs use "1.0" as the milestone name.
