# Notepad

APK-to-Android recovery investigation for Lenovo/ZUI Notes (`com.zui.notes`).
**Owner-authorized partial recovery. Not build-verified; no open-source license assigned.**
The original repository contained only this README heading; no existing application
source was replaced. No license has been assigned.

## What is available

- `tools/recover.py`: repeatable, local-only inventory and Android Studio layout staging.
- `tests/`: standard-library tests for the staging utility (Python 3.11+).
- [Inspection and reconstruction findings](docs/INSPECTION.md).
- [Build/run procedure and actual verification status](docs/BUILD.md).
- [Rights and publication gate](docs/RIGHTS.md).
- [Contributing](CONTRIBUTING.md).

The public `app/` contains the recovered `com.zui.notes` Java subset and decoded
resources, with embedded credential values removed. Bundled SDK source, assets,
native libraries, smali, the downloaded ZIP and full forensic inventory are ignored,
not presented as our original code.
Full forensic inputs in the current workspace reside in `.local/input`, `.local/android-project`,
and `.local/inventory.json`; the ZIP is in `google_drive/`.

## Reproduce locally

Obtain the authorized decompiler archive and extract it to `.local/input` (its root
must contain `sources/`, `resources/`, `smali/`, and `jadx-report.json`). Do not run
scripts or binaries from an untrusted archive. Validate extraction paths first.

```sh
python3 -m unittest discover -s tests -v
python3 tools/recover.py .local/input --report .local/inventory.json --stage .local/android-project
```

Staging refuses to overwrite an existing project. It rearranges emitted Java,
resources, assets, and JNI binaries, preserves evidence, and supplies a **proposed**
Gradle configuration. It is not a conversion of invalid decompiler output into
compilable source. Open the staged directory in Android Studio only for investigation.

The requester has asserted app ownership and approved publication. Third-party
redistribution review and license selection remain open. Build execution is blocked by
a missing Java/Gradle/Android SDK toolchain here; source-level blockers also remain.
No installable APK or verified screenshots are available.

## Public Android Studio project

Open the repository root in Android Studio to inspect the partial `app` module.
The public subset has no production credentials, vendor binaries, recognition
assets, or bundled SDK Java. It is not expected to compile until the documented
[dependency recovery](docs/DEPENDENCIES.md) and source/resource repairs are complete.
The local forensic staging copy contains more evidence but is not a release either.

## Editable web version

A parallel HTML/CSS/JavaScript implementation is available in [`web/`](web/README.md).
Run `cd web && npm ci && npm start` for the tablet/phone notes UI. It includes local
editing, search, pinning, trash/restore, sketches and backup import/export. This is
a documented approximation based on recovered layouts, not a verified 1:1 replica.
See [web mapping and limits](docs/WEB-RECONSTRUCTION.md) and the web README for the
future Android-wrapper path. The recovered Android module remains unchanged.
