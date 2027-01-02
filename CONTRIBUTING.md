# Contributing to BranchBoard

Send issues and pull requests to
[saksonovdev/branchboard-ime](https://github.com/saksonovdev/branchboard-ime).
Please write in English, follow the [code of conduct](CODE_OF_CONDUCT.md) and
respect the licenses of the code and assets you submit.
[AI-assisted work is welcome](AI_POLICY.md). The same checks apply to everyone.

## Report a problem

1. Search [existing issues](https://github.com/saksonovdev/branchboard-ime/issues?q=is%3Aissue)
   for the same behavior, including closed issues.
2. Choose a [bug report](https://github.com/saksonovdev/branchboard-ime/issues/new?template=bug_report.yml),
   [crash report](https://github.com/saksonovdev/branchboard-ime/issues/new?template=crash_report.yml)
   or [feature request](https://github.com/saksonovdev/branchboard-ime/issues/new?template=feature_request.yml).
3. Give a minimal example. For a bug, include the build from **About**,
   your Android version, the layout and the expected and actual results.
   For a crash, copy the report from the crash screen and remove sensitive
   information before sharing it.

Use sample text in screenshots. Never include passwords, personal messages,
clipboard history, real contact details or private files.

## Build and test

Install Git, JDK 17 or 21, the Android SDK command-line tools, platform tools,
Rust via `rustup`, and Ninja. Set `ANDROID_HOME` to your SDK directory and
put `sdkmanager`, `adb`, `cargo` and `rustup` on your `PATH`.
Check [SDK levels](gradle.properties) and [tool versions](gradle/tools.versions.toml)
when updating your checkout.

From the repository root, install the SDK components and build a debug APK:

```sh
sdkmanager "platforms;android-37.0" "build-tools;36.0.0" "ndk;29.0.14206865" "cmake;4.1.2"
rustup toolchain install 1.93.0
export RUSTUP_TOOLCHAIN=1.93.0
./gradlew :app:assembleDebug :app:testDebugUnitTest
```

The native build installs Rust targets for the supported Android ABIs.
The first build needs network access to download tools and dependencies.
The APK is at `app/build/outputs/apk/debug/app-debug.apk`.

To run the device tests, connect one test device or start an emulator
running Android 8.0 or later, then run:

```sh
./gradlew :app:connectedDebugAndroidTest
```

When changing keyboard setup, verify that Android lists BranchBoard and
FlorisBoard separately. Enable both, switch between them in a text field
and confirm that each opens its own settings.

## Submit a change

- Discuss substantial changes in an issue before starting work.
- Keep each pull request focused. Add tests for the behavior you change.
- Put UI text in Android resources. Preserve placeholders such as `{app_name}`.
  Translation fixes are welcome in pull requests; describe the affected screen
  and locale.
- Include the commands you ran, Android versions you tested and any checks
  you could not complete. For UI changes, include sanitized screenshots.
- Track planned and in-progress work in [backlog.md](backlog.md) and OpenSpec.
  Update task checkboxes only after verification and run
  `npx --yes @fission-ai/openspec@2.3.0 validate --all`.
- Select **`saksonovdev/branchboard-ime` → `main`** as the base.
  Check both fields in GitHub before submitting.

The fork retains FlorisBoard's Kotlin namespace and native bindings.
Use `BuildConfig.APPLICATION_ID` or `context.packageName` for runtime package
checks. A component name pairs that installation ID with the fully qualified
Kotlin class name.
