# Ownership, publication approval and licensing status

The requester confirmed: “My own app proceed” after being informed of the input's
Lenovo/ZUI identity, third-party components and public repository destination.
This is recorded as the requester's ownership assertion and approval to publish the
app recovery subset, not independent verification of legal title or an SDK grant.

No open-source license has been selected or assigned. Publicly viewable source is
not automatically open source. Existing notices must be preserved. No third-party
code is claimed as the requester's original work.

## Publication scope

- Recovered Java under `com.zui.notes`, excluding decompiled R/BuildConfig outputs.
- Decoded app resource tree (including merged library resources; attribution audit
  remains necessary before any licensed release).
- Proposed Gradle configuration, recovery tools and documentation.
- Embedded credential values removed; no production signing keys included.

Bundled SDK Java outside `com.zui.notes`, native binaries, recognition data/models,
assets, signatures, smali and forensic input archives are not published. The local
input evidence remains unchanged. See PUBLIC-SUBSET.json for source omissions and
redacted file paths, without disclosing credential values.

The requester should rotate embedded integration credentials exposed in the APK.
Fresh credentials must be supplied through ignored local configuration, not Git.
A pattern/literal scan is not proof that every possible secret has been identified.

## Before an open-source release

Review third-party code/resource notices, confirm grants for every included or
required SDK/model/artwork, and choose a license only for code the requester is
entitled to license. Obtain vendor permissions or replace restricted integrations
with documented feature changes. Do not claim that this partial public upload is
a completed, legally cleared, build-verified open-source release.

Existing repository: https://github.com/brillaintpala/Notepad . The Arena branch
remains `arena/3534f249-notepad`; no duplicate repository or branch is needed.
