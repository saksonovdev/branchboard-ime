# BranchBoard backlog

Track work toward the first stable release.

- **Milestone:** BranchBoard 1.0 (first stable release)
- **Base:** FlorisBoard 0.6.0-alpha02 (`9093de6d`)
- **OpenSpec change:** [`prepare-first-stable-release`](openspec/changes/prepare-first-stable-release/proposal.md)
- **Granular tasks and verification:** [`tasks.md`](openspec/changes/prepare-first-stable-release/tasks.md)

Status legend: `[x]` done and verified, `[ ]` open. Priorities: **P0** release
blocker, **P1** quality/polish, **P2** release engineering. Update this file
together with the OpenSpec task checkboxes; validate with:

```sh
npx --yes @fission-ai/openspec@2.3.0 validate --all
```

## Done

- [x] Establish BranchBoard as a separate installable Android keyboard with its own application ID, variants, metadata and post-review cleanup (PR #1, merge `1026b526`).
- [x] Remove inherited upstream-only translation/Crowdin workflows and accept translation fixes under `CONTRIBUTING.md`.
- [x] Add OpenSpec configuration and the `prepare-first-stable-release` change.
- [x] Record the release plan and initial audit findings in this backlog.

## P0 — Release blockers

### Scope freeze and dead ends

- [ ] Freeze the 1.0 scope: decide what happens to suggestions, spell checking, language packs and floating windows; hide unfinished surfaces by default.
- [ ] Inventory every route/settings entry/quick action and mark each as finish or hide; no visible button may open an empty screen or `TODO()` path.

### Localization and subtypes

- [ ] Implement or hide subtype management: add, edit, delete, list and select subtypes in settings (`SubtypeEditorScreen` and `LocalizationScreen` are currently incomplete).
- [x] Hide the unfinished language-pack manager entry from localization settings until the manager is implemented; verify no UI entry navigates to the empty screen.
- [ ] Replace hardcoded user-facing strings in restore/settings screens with Android resources and fallback-safe translations. Restore screen is done; remaining settings screens still need an audit.

### Core input and privacy

- [ ] Subtype picker, previous-subtype and next-subtype actions are implemented in the active input controller; device/UI verification is pending.
- [ ] Incognito state is wired into NLP providers and clipboard suggestions; regression coverage and device verification are pending.
- [ ] Finish clipboard integration in the active input path and verify clipboard privacy settings.
- [ ] Verify typing/editing/submission/rotation on plain, multiline and web fields; verify gesture/pointer behavior beyond phone portrait.
- [ ] Verify and automate the no-`INTERNET`-permission and offline-only guarantee.

### Suggestions, extensions and backup

- [ ] Decide and finish or hide suggestions/spell checking (`LanguagePackExtension`, `FlorisSpellCheckerService` and `UserDictionary.reset()` have unfinished stubs).
- [ ] Fix extension import/error handling so a failed edit/import does not corrupt an indexed extension; hide unfinished dependency management.
- [ ] Verify complete backup/restore round trip on a clean install, including settings, keyboard files, user dictionary, extensions, selected clipboard data and foreign-vendor warnings.

## P1 — Quality and polish

- [ ] Fix all 52 baseline `:app:lintDebug` errors to zero and gate lint in CI.
- [ ] Expand unit tests for editor/state, backup/restore, extensions and identity.
- [ ] Add instrumentation coverage for typing, subtype switching, incognito, clipboard and backup/restore on API 26/30/35/37 and portrait/landscape.
- [ ] Enable BranchBoard CI on PRs and `main` with build, tests, androidTest compilation, XML/placeholder/link checks and secret scanning.
- [ ] Enable macrobenchmark and baseline profile; record startup/input performance baselines.
- [ ] Polish setup, About, crash dialog, themes, RTL, font scale/accessibility and settings navigation.
- [ ] Update README, ROADMAP, CONTRIBUTING, PRIVACY and store metadata to the verified 1.0 scope; clean stale upstream changelog/metadata references.

## P2 — Release engineering

- [ ] Choose a BranchBoard-owned `versionName`/`versionCode` instead of inheriting upstream alpha numbers.
- [ ] Configure release signing, key backup and reproducible build verification; publish certificate hash and checksums.
- [ ] Build a release candidate and record the full release gate evidence (no dead ends, zero lint errors, tests, upgrade/rollback, backup/restore, no INTERNET permission).
- [ ] Publish the first stable GitHub Release with release notes and verify download/signature/update path.
- [ ] Document upstream sync policy and cadence; verify a sync preserves BranchBoard identity and re-runs release checks.

## 1.0 release gate

- [ ] No visible dead-end screens, empty entries or reachable `TODO()` behavior.
- [ ] Incognito does not learn or persist; release APK has no `INTERNET` permission.
- [ ] Subtype management, backup/restore and extension lifecycle are verified or hidden.
- [ ] `lintDebug`: zero errors; unit and instrumentation tests pass on the agreed matrix.
- [ ] Signed, reproducible release APK verified on a clean device; certificate hash and checksums published.
- [ ] Documentation and store metadata match the shipped feature set; OpenSpec change archived and `openspec/specs/` updated.
