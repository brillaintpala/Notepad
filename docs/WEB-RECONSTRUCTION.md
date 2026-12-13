# Android-to-web reconstruction mapping

## Scope and provenance

The user requested an editable web equivalent after approving app ownership and
publication. This is a parallel implementation under `web/`, not a change to the
recovered Android module. It remains on the Arena session's fixed branch
`arena/3534f249-notepad`; no `html` branch was created or selected.

The recovered archive, not third-party web articles, is the primary reference.
No unsupported claim of official Lenovo endorsement or complete OEM behaviour is
made. These sources are available in this repository:

| Recovered reference | Web use | Fidelity boundary |
| --- | --- | --- |
| `app/src/main/res/layout/activity_main.xml` | 35% tablet list pane, title, note list, separate editor | CSS breakpoints and browser empty-state illustration are reconstructed |
| `app/src/main/res/layout/title_bar_layout.xml` | Search and settings actions | Newly drawn SVG icons |
| `app/src/main/res/layout/title_activity_edit.xml` | Date/header, back, export | Native sharing replaced with text download |
| `app/src/main/res/layout/edit_bottom_bar.xml` | Undo/redo, checklist insertion, pen | No image/audio or native recognition integration |
| `app/src/main/res/values/colors.xml` | List `#f7f7f7`, selected `#ededed`, primary text `#191919`, accent `#596dff` | Browser dark palette is an approximation |
| Recovered Java / manifest inventory | Notes, editing, widgets/account dependency awareness | Java logic/database not converted or executed |

The layout has 35% list width at ordinary tablet sizes; very wide viewports cap
it to improve editability. HTML semantics, local browser storage, JSON schema,
empty-state copy, import/export, theme controls and simple sketching are new web
implementations, not recovered source or verified OEM behaviour.

## Verification record

- Static build generated with `npm run build` (no APK produced).
- Six Node model tests cover identity, search/trash/pin sorting, malformed backup
  rejection, merge precedence, plain-text handling and sketch validation.
- Sixteen Playwright workflow tests passed across tablet 1280×800 and phone
  390×844 viewports, including create/reload, undo/redo, trash/restore, search,
  theme/export, import validation, sketch persistence and corrupt-storage protection.
- Web screenshot uses synthetic notes entered for demonstration, not personal data.
- No pixel-diff comparison with the original app; no original-app launch verified.
- No Android wrapper compilation, installation or native integration verified.

## Before calling this a 1:1 replica

Obtain authorized screenshots/screen recordings of the exact APK/version at known
screen density, font scale, tablet/phone sizes and light/night themes. Catalogue
all screens, menus, note types, gesture/stylus states and offline/error conditions.
Then implement the missing functions and compare screenshots and workflows on
physical devices. A good-looking browser implementation is not evidence of parity.
