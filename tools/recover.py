#!/usr/bin/env python3
"""Inventory an extracted decompiler archive and stage a PRIVATE recovery project.

No network requests, code execution from inputs, or publication. Standard library only.
"""
import argparse
from collections import Counter
import hashlib
import json
from pathlib import Path
import shutil
import xml.etree.ElementTree as ET

ANDROID = '{http://schemas.android.com/apk/res/android}'


def digest(path):
    with path.open('rb') as stream:
        return hashlib.file_digest(stream, 'sha256').hexdigest()


def inventory(root):
    root = Path(root)
    manifest = ET.parse(root / 'resources/AndroidManifest.xml').getroot()
    app = manifest.find('application')
    sdk = manifest.find('uses-sdk')
    files = sorted(p for p in root.rglob('*') if p.is_file())
    methods = json.loads((root / 'jadx-report.json').read_text())
    components = {}
    for kind in ('activity', 'activity-alias', 'service', 'receiver', 'provider', 'uses-library'):
        components[kind] = [dict(x.attrib) for x in app.findall(kind)]
    versions = {p.name: p.read_text(errors='replace').strip()
                for p in sorted((root / 'resources/META-INF').glob('*.version'))}
    return {
        'package': manifest.get('package'),
        'version_name': manifest.get(ANDROID + 'versionName'),
        'version_code': manifest.get(ANDROID + 'versionCode'),
        'sdk': {k.removeprefix(ANDROID): v for k, v in sdk.attrib.items()},
        'application': dict(app.attrib),
        'permissions': [dict(x.attrib) for x in manifest.findall('uses-permission')],
        'components': components,
        'java_files': len(list((root / 'sources').rglob('*.java'))),
        'smali_files': len(list((root / 'smali').rglob('*.smali'))),
        'native_libraries': [str(p.relative_to(root)) for p in files if p.suffix == '.so'],
        'assets': [str(p.relative_to(root)) for p in files if root / 'resources/assets' in p.parents],
        'dependency_version_markers': versions,
        'method_statuses': dict(Counter(m['status'] for m in methods['methods'])),
        'failed_methods': [m for m in methods['methods'] if m['status'] == 'failed'],
        'license_notice_paths': [str(p.relative_to(root)) for p in files
                                 if any(t in p.name.lower() for t in ('license', 'notice', 'copyright'))],
        'files': [{'path': str(p.relative_to(root)), 'bytes': p.stat().st_size,
                   'sha256': digest(p)}
                  for p in files],
    }


def stage(root, destination):
    """Mechanical layout recovery only. Never invent implementations or SDK versions."""
    root, destination = Path(root).resolve(), Path(destination).resolve()
    # Recovered material must remain under a directory ignored by this repository.
    repo = Path(__file__).resolve().parents[1]
    if repo / '.local' not in destination.parents:
        raise ValueError('Destination must be a new directory under repository .local/')
    if destination.exists():
        raise FileExistsError('Refusing to overwrite an existing recovery workspace')
    manifest = ET.parse(root / 'resources/AndroidManifest.xml')
    m = manifest.getroot()
    sdk = m.find('uses-sdk')
    minimum, target = int(sdk.get(ANDROID + 'minSdkVersion')), int(sdk.get(ANDROID + 'targetSdkVersion'))
    compile_sdk = int(m.get(ANDROID + 'compileSdkVersion', target))
    package = m.get('package')
    version_code, version_name = int(m.get(ANDROID + 'versionCode')), m.get(ANDROID + 'versionName')
    destination.mkdir(parents=True)
    main = destination / 'app/src/main'
    main.mkdir(parents=True)
    # Keep forensic Java verbatim, including R: decoded layouts/generated code can contain
    # numeric resource IDs. Removing R before an ID-remapping pass would lose evidence.
    shutil.copytree(root / 'sources', main / 'java')
    for src, dest in [('res', 'res'), ('assets', 'assets'), ('lib', 'jniLibs')]:
        if (root / 'resources' / src).exists():
            shutil.copytree(root / 'resources' / src, main / dest)
    # Build-owned attributes only; preserve original manifest separately in the evidence.
    m.remove(sdk)
    for key in list(m.attrib):
        if key in ('package', 'platformBuildVersionCode', 'platformBuildVersionName') or key in (
            ANDROID + 'versionCode', ANDROID + 'versionName', ANDROID + 'compileSdkVersion',
            ANDROID + 'compileSdkVersionCodename'):
            del m.attrib[key]
    ET.register_namespace('android', ANDROID[1:-1])
    manifest.write(main / 'AndroidManifest.xml', encoding='utf-8', xml_declaration=True)
    (destination / 'settings.gradle').write_text('''pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement { repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS); repositories { google(); mavenCentral() } }
rootProject.name = 'ZuiNotesRecovery'
include ':app'
''')
    (destination / 'build.gradle').write_text("plugins { id 'com.android.application' version '8.7.3' apply false }\n")
    (destination / 'gradle.properties').write_text('android.useAndroidX=true\nandroid.nonFinalResIds=false\nandroid.nonTransitiveRClass=false\n')
    (destination / 'app/build.gradle').write_text(f'''plugins {{ id 'com.android.application' }}
android {{
    namespace '{package}'
    compileSdk {compile_sdk}
    defaultConfig {{
        applicationId '{package}'
        minSdk {minimum}
        targetSdk {target}
        versionCode {version_code}
        versionName '{version_name}'
        ndk {{ abiFilters 'arm64-v8a', 'armeabi-v7a' }}
    }}
    buildFeatures {{ buildConfig = false }}
    compileOptions {{
        sourceCompatibility JavaVersion.VERSION_1_8
        targetCompatibility JavaVersion.VERSION_1_8
    }}
}}
// All recovered dependency implementations are currently in java/.
// Do not add Maven duplicates. Replace libraries one at a time after an API/ABI audit.
''')
    (destination / 'RECOVERY-STATUS.md').write_text('''# PRIVATE forensic staging project — NOT build verified

This is mechanical source/resource layout recovery, not original source.
AGP 8.7.3 is a reconstruction choice (requires Gradle 8.9 and JDK 17).
No Gradle wrapper was recovered or fabricated. Use a trusted Gradle 8.9 installation.
All emitted Java (including bundled libraries and generated classes) remains verbatim
for investigation. Do not mistake this intermediate state for maintainable source.
The input archive, smali, report, original manifest and notices remain in ../input
when using the documented destination. No input notices were deliberately stripped.
The decompiler reports 79 failed method reconstructions; throwing stubs remain.
Native code is binary-only. Original SDK dependency coordinates are not recovered.
R classes/numeric IDs require a coordinated resource-ID remapping pass.
Do not publish, enable cloud accounts, or use personal data in this workspace.
See repository docs for blockers and rights requirements.
''')


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('input', type=Path)
    parser.add_argument('--report', type=Path, required=True)
    parser.add_argument('--stage', type=Path)
    args = parser.parse_args()
    # Reports can contain sensitive metadata: use ignored local output as well.
    repo = Path(__file__).resolve().parents[1]
    if repo / '.local' not in args.report.resolve().parents:
        parser.error('Report must be under repository .local/')
    args.report.parent.mkdir(parents=True, exist_ok=True)
    args.report.write_text(json.dumps(inventory(args.input), indent=2) + '\n')
    if args.stage:
        stage(args.input, args.stage)


if __name__ == '__main__':
    main()
