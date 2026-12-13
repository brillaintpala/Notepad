# Notes web reconstruction

Editable HTML, CSS and plain JavaScript implementation informed by the recovered
ZUI Notes tablet layouts. **Not a verified 1:1 replica or the original source.**
No framework, CDN, remote fonts, analytics or backend is required at runtime.

![Web tablet screenshot with synthetic demonstration notes](../docs/images/web-tablet.png)

The screenshot shows this web implementation, not the original Android application.
Demo text was entered for the screenshot only; the app starts with an empty library.

## Run and edit

Node.js 22+ recommended:

```sh
cd web
npm ci
npm start
# Open http://localhost:3000 on the development machine
```

The server binds to 0.0.0.0 and works through Arena's live-preview proxy. Browser
code uses relative URLs; no browser request targets a separate localhost backend.
Runtime assets have no network dependency. `npm run build` copies static assets to
`dist/`; deploy that folder using any ordinary static HTTPS server.

| File | Edit here for |
| --- | --- |
| `index.html` | Screens, accessible labels, menus and controls |
| `styles.css` | Layout, colours, typography, breakpoints, light/dark themes |
| `app.mjs` | UI events, note editing, sketching, persistence and import/export |
| `model.mjs` | Data validation, search, ordering and backup merge rules |
| `model.test.mjs` | Data-layer regression tests |
| `e2e/notes.spec.mjs` | Browser workflows on tablet and phone viewports |

## Working features

Create/edit notes; local autosave; search; pinned ordering; recently deleted and
restore/permanent deletion; per-session undo/redo; checklist **text insertion**;
basic pointer/stylus sketches; text export; validated JSON backup import/export;
light/dark/system appearance; responsive tablet split view and phone navigation.
Checklist items are plain text, not rich interactive Android checklist widgets.

Use **Settings → Export all notes** to back up text, sketches and recently deleted
notes. Text export does not include sketches. Imports merge IDs, keeping the newer
updated version. Import cap: 20 MB / 5,000 notes. Browser storage limits are lower
on some devices. Failed saves are visible; corrupt saved data is not silently
replaced. Another tab writing notes blocks local autosave until reload, so export
local edits first. Import/export is for this web schema, not the original APK DB.

Storage is browser-profile/origin-specific and not encrypted. Clearing site data,
changing preview URL or uninstalling a future wrapper may lose notes. It is not a
cloud backup. Do not use sensitive production notes in this prototype.

## Verification

```sh
npm test
npm run build
npx playwright install chromium
npm run test:e2e
```

`CHROMIUM_PATH=/path/to/chromium npm run test:e2e` supports a compatible preinstalled
browser. The browser-test server URL is local to Node, never shipped to clients.
The sandbox blocked the standard Playwright browser CDN; testing used an npm-hosted
Chromium binary and its bundled libraries instead. Those binaries are not committed.

## Fidelity / missing features

See [the source-to-web mapping](../docs/WEB-RECONSTRUCTION.md). No device screenshots
or running original app were available for pixel comparison. The HTML is hand
reconstructed from Android XML; Java business logic was not transpiled. Toolbar
icons are newly drawn SVG, not extracted OEM artwork. Cloud/account login, native
recognition/OCR/MyScript, audio recording, images, rich text, Android widgets,
Android permissions and OEM services are not implemented. Unsupported controls
are not presented as working buttons. Browser ink is not native handwriting parity.

## Package as Android later

A web wrapper is a **new app**, not automatic conversion back into the recovered
Java app. `capacitor.config.json` proposes a distinct application ID to avoid
replacing the OEM install. On a development machine with Android Studio/JDK/SDK:

```sh
cd web
npm install @capacitor/core @capacitor/android
npm install -D @capacitor/cli
npm run build
npx cap add android
npx cap sync android
npx cap open android
```

Build/run the generated `web/android` project in Android Studio. It is ignored in
this repository until reviewed. After web edits: `npm run build && npx cap sync android`.
The Capacitor toolchain and APK build have **not** been executed or verified here.
Review file-download/file-import handling on WebView and implement native file
sharing/storage plugins as needed; do not assume browser download behaviour works
unchanged inside Android. Test stylus, keyboard, back navigation, process death,
data migration, backups and accessibility on actual tablets. Signing keys stay local.
Do not expose arbitrary JavaScript bridges or load untrusted remote content.
