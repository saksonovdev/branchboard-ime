# Tasks

## 1. Scope and tracking

- [x] 1.1 Add OpenSpec configuration, the `prepare-first-stable-release` change and `backlog.md`; verify `npx --yes @fission-ai/openspec@2.3.0 validate --all` passes.
- [x] 1.2 Freeze the first stable scope: record in/out decisions for suggestions, spell checking, language packs and floating windows in `backlog.md` and README; verify no deferred feature is advertised as shipped.
- [ ] 1.3 Inventory every visible settings entry, quick action and placeholder screen in the release build and mark each as finish or hide in `backlog.md`; verify the inventory covers all routes in `Routes.kt`.

## 2. Localization and subtype management

- [ ] 2.1 Implement or hide subtype add/edit/delete/list flows in localization settings; verify adding, editing, selecting and deleting a subtype on a device/emulator.
- [x] 2.2 Implement or hide the language-pack manager entry and screen; verify opening it shows usable packs/actions or the entry is absent.
- [ ] 2.3 Replace hardcoded user-facing strings in restore and other settings screens with Android resources and add fallback-safe translations; verify all shipped screens have no hardcoded UI literals and XML/placeholder validation passes.

## 3. Core input, actions and privacy

- [ ] 3.1 Implement subtype picker, previous-subtype and next-subtype actions in the active input controller; verify each action through keyboard UI and quick actions and that selection persists.
- [ ] 3.2 Pass the active incognito state into NLP/learning paths and ensure no learning or persistence occurs while incognito is active; add a regression test and verify manually with suggestions/user dictionary.
- [ ] 3.3 Finish clipboard integration in the active input controller path and test copy/paste/clipboard history actions; verify disabled clipboard history is respected.
- [ ] 3.4 Audit typing, deletion, composition, selection, Enter/Search/Next and rotation behavior in plain, multiline and web fields; fix or hide broken paths and verify on the agreed API/form-factor matrix.
- [x] 3.5 Verify the release manifest and APK request no `INTERNET` permission and bundle no network-backed AI service; add an automated check or release test.

## 4. Suggestions, extensions and data lifecycle

- [x] 4.1 Decide and implement the minimum stable state for suggestions/spell checking: either finish and test a reliable baseline or hide the unfinished entries; verify no reachable `TODO()`/stub remains and update README.
- [ ] 4.2 Fix extension import acceptance and error handling so failed operations keep the indexed extension usable; verify valid/invalid import, edit, export and delete with tests.
- [ ] 4.3 Finish backup/restore round-trip verification for settings, keyboard files, user dictionary, extensions and selected clipboard data, including foreign-vendor and newer-version warnings; verify on a clean install.

## 5. Quality, tests and CI

- [x] 5.1 Fix the 52 baseline `:app:lintDebug` errors to zero and enable lint as a CI gate; verify `./gradlew :app:lintDebug` reports zero errors.
- [ ] 5.2 Expand unit tests for editor/state, backup/restore, extension lifecycle and identity behavior; verify `./gradlew :app:testDebugUnitTest` passes with the new coverage.
- [ ] 5.3 Add instrumentation tests for typing, subtype switching, incognito, clipboard and backup/restore, and run them on API 26/30/35/37 plus portrait/landscape where supported; record results in the release checklist.
- [ ] 5.4 Enable BranchBoard CI on PRs and `main` with build, unit tests, androidTest compilation, XML/placeholder/link checks and secret scanning; verify checks run and pass on a PR.
- [ ] 5.5 Enable the macrobenchmark module and record startup/input performance baselines; verify baseline profile generation and benchmark report.
- [ ] 5.6 Update README, ROADMAP, CONTRIBUTING, PRIVACY and store metadata to the verified stable scope and link `backlog.md`/OpenSpec; verify all relative links resolve.

## 6. Release engineering and publication

- [ ] 6.1 Choose the BranchBoard version name and `versionCode` and update Gradle/fastlane metadata; verify built debug/beta/release metadata shows the expected versions and application IDs.
- [ ] 6.2 Configure release signing and reproducible build instructions; publish the signing certificate hash and verify a rebuilt APK matches the documented result.
- [ ] 6.3 Build a release candidate and run the full release gate on clean devices: no dead-end surfaces, zero lint errors, all tests, backup/restore, upgrade/rollback and no-INTERNET check; record evidence in `backlog.md`.
- [ ] 6.4 Publish the first stable GitHub Release with notes/checksums and verify download, signature and update path; update `backlog.md` status.
- [ ] 6.5 Document the upstream sync policy and cadence; verify the next upstream sync re-runs the release checklist without changing BranchBoard identity.

## Workflow follow-up

- Archive the OpenSpec change and move confirmed requirements into `openspec/specs/` after the first stable release passes all gates.
- Keep `backlog.md` open items for deferred features and the next release.
