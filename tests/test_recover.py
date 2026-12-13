import importlib.util
from pathlib import Path
import tempfile
import unittest

SPEC = importlib.util.spec_from_file_location('recover', Path(__file__).resolve().parents[1] / 'tools/recover.py')
recover = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(recover)
REPO = Path(__file__).resolve().parents[1]


class RecoveryTests(unittest.TestCase):
    def test_digest(self):
        with tempfile.TemporaryDirectory() as d:
            p = Path(d) / 'test'
            p.write_bytes(b'abc')
            self.assertEqual(recover.digest(p), 'ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad')

    def test_refuses_tracked_destination(self):
        with self.assertRaises(ValueError):
            recover.stage('missing', REPO / 'app')

    def test_refuses_overwrite(self):
        (REPO / '.local').mkdir(exist_ok=True)
        with tempfile.TemporaryDirectory(dir=REPO / '.local') as d:
            with self.assertRaises(FileExistsError):
                recover.stage('missing', d)

    def test_minimal_staging_preserves_source(self):
        with tempfile.TemporaryDirectory(dir=REPO / '.local') as d:
            root = Path(d) / 'input'
            (root / 'sources/demo').mkdir(parents=True)
            (root / 'sources/demo/Test.java').write_text('// copyright fixture\npackage demo; class Test {}\n')
            (root / 'resources').mkdir()
            (root / 'resources/AndroidManifest.xml').write_text('''<manifest xmlns:android="http://schemas.android.com/apk/res/android" package="demo" android:versionCode="1" android:versionName="1"><uses-sdk android:minSdkVersion="26" android:targetSdkVersion="33"/><application/></manifest>''')
            dest = Path(d) / 'project'
            recover.stage(root, dest)
            self.assertEqual((dest / 'app/src/main/java/demo/Test.java').read_bytes(), (root / 'sources/demo/Test.java').read_bytes())
            manifest = recover.ET.parse(dest / 'app/src/main/AndroidManifest.xml').getroot()
            self.assertIsNone(manifest.find('uses-sdk'))
            self.assertIn('compileSdk 33', (dest / 'app/build.gradle').read_text())


if __name__ == '__main__':
    unittest.main()
