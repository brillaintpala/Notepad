# Inspection and reconstruction findings

## Input and scope

Inspected the complete extracted file tree from the supplied Drive ZIP, not an
original APK. ZIP: 71,466,729 bytes; extracted: 301,102,002 bytes in 17,107 files.
No original signing key is present or needed. Packaged certificate/signature files
are evidence, not a usable signing key; they are not copied into the staged app.
The full archive remains a private workspace input. Following the owner’s approval,
the app namespace/resource subset is prepared for publication; see RIGHTS.md.

## Application

- Package: `com.zui.notes`; application: `com.zui.notes.NotesApplication`.
- Version code: 66050139; version name: `6.6.5.0139.240911_3.0.2_3.1.8_2.3.0`.
- Minimum SDK 26; target and original compile SDK 33.
- Manifest: 52 activities, 5 services, 6 receivers, 2 providers.
- Entry/UI classes include MainActivity, SplashActivity, EditActivity, PhotoViewActivity,
  settings and guide screens. Many activities belong to Lenovo account integration.
- Services cover sync, notes, list widgets, one-pixel UI, Room invalidation.
- Providers: AndroidX FileProvider and InitializationProvider.
- 40 permission declarations (includes repeated READ_CONTACTS), covering audio,
  camera, media/storage, contacts, network, accounts, telephony, overlay, notifications,
  foreground services, widgets, and Lenovo pen/cloud integration. Privileged phone
  state and signature/system integration are portability blockers, not permissions
  a normal debug app can assume it will receive.
- Optional platform library: `org.apache.http.legacy`.

Full attributes, component lists, permission declarations, version markers, assets,
and every file's SHA-256 are in the local `.local/inventory.json` report.

## Languages and dependencies

7,201 emitted Java files, including 582 under `com/zui/notes`; 7,216 smali files.
Kotlin runtime, coroutines and Kotlin metadata indicate Kotlin-origin code alongside
Java; original `.kt` files were not recovered. Native C/C++ implementation source
is not included; 34 `.so` files cover arm64-v8a and armeabi-v7a only.

Observed namespaces include AndroidX, Room, Hilt/Dagger, ARouter, Glide, Gson,
RxJava, OkHttp, Volley, Lenovo identity/cloud/stylus/speech, Tencent sharing,
Alibaba SDKs, MyScript iink and TED. These are evidence of bundled implementations,
not a verified original dependency graph or permission to redistribute them.
Version markers include AppCompat 1.4.1, core 1.8.0, Room 2.4.3, Material 1.5.0,
Hilt/Dagger 2.41, coroutines 1.6.1 and view binding 7.2.2. Markers do not establish
the complete original Gradle configuration. Some lifecycle markers differ by module.

Resources contain localized layouts/strings, density/night/tablet variants,
drawables, widget/provider XML, animations and raw resources. All decoded resource
XML parsed successfully with Python ElementTree; that is **not** AAPT validation.
15 assets include recognition models/configuration, parser dictionaries/archive,
mock notes JSON, and baseline profiles. No screenshots were verified.

## Recovery performed and remaining work

The local staging utility preserves emitted source bytes, organizes `java`, `res`,
`assets`, `jniLibs`, and moves manifest build attributes into Gradle. AGP 8.7.3 /
Gradle 8.9 is a proposed recovery toolchain, not recovered original configuration.
Original evidence remains separate; no implementation was invented.

This staging step intentionally does not pretend to be a maintainable final port:

1. JADX reports 76 errors, 84 warnings, 79 failed method reconstructions. Six failed
   methods belong to app classes: MemoAppDataViewModel, NotesEditText,
   SwipeMenuLayout and Logger. Recover these from smali and test behavior; do not
   accept decompiler throwing replacements as original behavior.
2. Replace bundled open-source library decompilations with licensed official
   dependencies, removing duplicate classes only after version/API comparison.
3. Obtain authorized OEM SDKs and native dependencies; determine which APIs require
   Lenovo firmware/services, certificates, recognition licenses or server access.
4. Reconcile generated R classes/numeric resource IDs with newly linked resources.
   Current staging retains them as evidence; AAPT compatibility is not established.
5. Audit Hilt/Room/ARouter generated code before choosing regeneration versus
   preservation. Do not run processors alongside duplicate recovered classes.
6. Review sensitive identifiers, account/cloud configuration and all SDK notices
   before publication. No complete secrets clearance has been asserted.
7. Preserve all notices and obtain missing license texts/redistribution grants.

No unnecessary files were deleted from the evidence. Smali/decompiler reports,
META-INF signatures and metadata are not included as runtime app build inputs.

## Owner-authorized public subset

The public module omits decompiled R and BuildConfig output, third-party Java,
assets and JNI binaries. Credential-bearing constant literals and their matching
occurrences were removed without printing them. These are security edits, not
recovered original behavior; integration features need replacement credentials.
The public resource tree retains merged library resources; a per-resource
attribution audit is still required before applying any license. All source files
retain their existing decompiler/copyright comments. See PUBLIC-SUBSET.json.
