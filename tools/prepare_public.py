#!/usr/bin/env python3
"""Prepare the owner-authorized app subset; excludes bundled SDK source and binaries.

Run only after ownership/publication approval. Does not push or assign a license.
"""
from pathlib import Path
import json
import re
import shutil

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / '.local/input'
STAGED = ROOT / '.local/android-project'


def main():
    if (ROOT / 'app').exists():
        raise SystemExit('Refusing to overwrite app/')
    java = SOURCE / 'sources/com/zui/notes'
    # Collect credential-bearing constant values without printing them. Also remove
    # copies embedded in Kotlin metadata and other resources, not just declarations.
    credentials = set()
    pattern = re.compile(r'\b(?:APPKEY|WEIBO_APP_KEY|WEIXIN_App_Secret)\s*=\s*"([^"\n]+)"')
    for path in java.rglob('*.java'):
        credentials.update(pattern.findall(path.read_text()))
    for name in ('settings.gradle', 'build.gradle', 'gradle.properties'):
        shutil.copyfile(STAGED / name, ROOT / name)
    shutil.copytree(STAGED / 'app', ROOT / 'app', ignore=shutil.ignore_patterns('java', 'assets', 'jniLibs'))
    destination = ROOT / 'app/src/main/java/com/zui/notes'
    destination.mkdir(parents=True)
    omitted = []
    for path in java.rglob('*.java'):
        rel = path.relative_to(java)
        # Decompiled R/BuildConfig are build output, not maintainable source.
        if path.name in ('R.java', 'BuildConfig.java'):
            omitted.append(str(rel))
            continue
        target = destination / rel
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(path.read_bytes())
    edits = []
    for path in (ROOT / 'app').rglob('*'):
        if not path.is_file() or path.suffix not in ('.java', '.xml', '.gradle', '.properties'):
            continue
        text = path.read_text()
        updated = text
        for credential in sorted(credentials, key=len, reverse=True):
            updated = updated.replace(credential, '')
        if updated != text:
            path.write_text(updated)
            edits.append(str(path.relative_to(ROOT)))
    config = ROOT / 'app/build.gradle'
    config.write_text(config.read_text().replace('buildConfig = false', 'buildConfig = true').replace('// All recovered dependency implementations are currently in java/.\n// Do not add Maven duplicates. Replace libraries one at a time after an API/ABI audit.', '// Bundled SDK implementations/native binaries are deliberately excluded.\n// Dependency recovery is incomplete; see docs/DEPENDENCIES.md.'))
    (ROOT / 'docs/PUBLIC-SUBSET.json').write_text(json.dumps({
        'status': 'Owner-authorized partial recovery; not build verified',
        'included_namespace': 'com.zui.notes',
        'omitted_generated_classes': omitted,
        'credential_redaction_files': edits,
        'excluded': ['bundled SDK Java outside com.zui.notes', 'native libraries', 'recognition models', 'assets', 'signatures', 'smali'],
    }, indent=2) + '\n')
    # Ensure no collected literal remains anywhere in the proposed text app files.
    for path in (ROOT / 'app').rglob('*'):
        if path.is_file() and path.suffix in ('.java', '.xml', '.gradle', '.properties'):
            if any(value in path.read_text() for value in credentials):
                raise RuntimeError('Credential redaction failed')
    print('Prepared app namespace/resources; credential-bearing values removed without printing.')


if __name__ == '__main__':
    main()
