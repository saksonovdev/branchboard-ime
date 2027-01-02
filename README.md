<img src=".github/repo_icon.png" align="left" width="80" height="80" alt="BranchBoard icon">

# BranchBoard

BranchBoard is a customizable keyboard for Android 8.0 and later. It is an
independently maintained fork of [FlorisBoard](https://github.com/florisboard/florisboard).
You can keep both keyboards installed and switch between them in Android.

BranchBoard includes keyboard layouts, themes, gestures, emoji and clipboard
history. Word suggestions, spell checking and language-pack management are not
included in the first stable release and are hidden from its settings while
under development. Floating-window mode remains experimental and is not part
of the documented first-stable feature set. The keyboard runs without the
Android Internet permission. See [Privacy](PRIVACY.md) for details on storage,
backups and external links.

## Try a development build

This fork has no published release yet. To build it locally, install the
[build tools](CONTRIBUTING.md#build-and-test) and run:

```sh
git clone https://github.com/saksonovdev/branchboard-ime.git
cd branchboard-ime
./gradlew :app:assembleDebug
adb install -r -t app/build/outputs/apk/debug/app-debug.apk
```

Open **BranchBoard Debug**. Follow the setup steps to enable the keyboard
and select it as your input method. Open a text field and use Android's
keyboard switcher to return to your previous keyboard at any time.

| Variant | Android application ID |
| --- | --- |
| Release | `io.github.saksonovdev.branchboard` |
| Beta | `io.github.saksonovdev.branchboard.beta` |
| Debug | `io.github.saksonovdev.branchboard.debug` |

Each installation has its own settings and app storage. Debug builds use a
local development key. An update to the same application ID must use the
same signing key.

## Contribute

[Report a problem or suggest a feature](https://github.com/saksonovdev/branchboard-ime/issues)
and send pull requests to **`saksonovdev/branchboard-ime`**. Check the target
repository before submitting: GitHub may suggest the upstream project.

BranchBoard welcomes AI-assisted contributions under the same review,
testing and licensing rules as all other work. Disclosure is optional.
See the [contribution guide](CONTRIBUTING.md), [AI policy](AI_POLICY.md)
and [code of conduct](CODE_OF_CONDUCT.md).

## Development tracking

Progress toward the first stable release is tracked in [backlog.md](backlog.md)
and the [OpenSpec change](openspec/changes/prepare-first-stable-release/proposal.md).
Validate the specifications with:

```sh
npx --yes @fission-ai/openspec@2.3.0 validate --all
```

## Credits and license

BranchBoard started from [FlorisBoard commit `9093de6d`](https://github.com/florisboard/florisboard/tree/9093de6d931686152ad0570b82fe5cbde10bd8cb).
The fork changes the Android application ID, launcher artwork, project links,
documentation and contribution rules. It keeps the original Kotlin namespace,
service classes and extension formats.

- Copyright 2020–2026 The FlorisBoard Contributors.
- Copyright 2027 The BranchBoard Contributors.

The code is available under the [Apache License 2.0](LICENSE).
Third-party components and assets retain their respective licenses.
In the app, open **About** to read the project and library licenses.

The [historical FlorisBoard AI policy](https://github.com/florisboard/florisboard/blob/9093de6d931686152ad0570b82fe5cbde10bd8cb/AI_POLICY.md)
credits Gusted and the FlorisBoard contributors under
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
BranchBoard has its own [AI policy](AI_POLICY.md).

Thanks to the [FlorisBoard contributors](https://github.com/florisboard/florisboard/graphs/contributors),
to Nikolay Anzarov (BloodRaven0) for the original FlorisBoard
icons and to [Ali](https://github.com/4H1R) for the external
[FlorisBoard Addons Store](https://beta.addons.florisboard.org).
BranchBoard uses its own keyboard-and-branch icon.

The project builds on [AndroidX](https://github.com/androidx/androidx),
[AboutLibraries](https://github.com/mikepenz/AboutLibraries),
[Material Icons](https://github.com/google/material-design-icons),
[JetPref](https://github.com/patrickgold/jetpref),
[Kotlin coroutines](https://github.com/Kotlin/kotlinx.coroutines) and
[Kotlin serialization](https://github.com/Kotlin/kotlinx.serialization).
