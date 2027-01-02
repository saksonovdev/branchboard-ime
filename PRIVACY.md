# BranchBoard privacy

BranchBoard processes keyboard input on your device. It sends the text you
enter to the app that owns the active text field. That app controls what
happens to the text next. The BranchBoard APK does not request Android's
Internet permission.

## What stays on the device

BranchBoard stores settings, layouts and user dictionary entries in app
storage. Features such as clipboard history can also retain copied content.
Check your clipboard settings before copying sensitive information.
Android's system clipboard and any system services you choose, such as a
spell checker, have their own data handling rules.

## Backups and sharing

- Android may back up preferences, keyboard files and the user dictionary
  or transfer them to another device. This depends on your Android settings.
  See the [backup rules](app/src/main/res/xml/backup_rules.xml) and
  [Android 12+ rules](app/src/main/res/xml-v31/backup_rules.xml).
- If you export a backup, protect the file. It may include clipboard items
  if you select them for export.
- Notifications can take you to a local crash report. You choose whether
  to share it. Review logs and screenshots before posting them in
  [public issues](https://github.com/saksonovdev/branchboard-ime/issues).
- Links to GitHub and the external FlorisBoard Addons Store open in another
  app. The destination service's privacy policy applies when you visit it.
