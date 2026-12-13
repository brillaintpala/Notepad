import {
  STORAGE_KEY,
  createNote,
  validateNotes,
  filterNotes,
  mergeNotes,
} from "./model.mjs";
const $ = (id) => document.getElementById(id);
const paths = {
  search: '<circle cx="10.5" cy="10.5" r="6.5"/><path d="m16 16 4 4"/>',
  settings:
    '<circle cx="12" cy="12" r="3"/><path d="m9 3 6 0 .6 2.3 2 1.2 2.4-.6 3 5.2-1.7 1.7v2.4L23 17l-3 5.2-2.4-.6-2 1.2L15 25H9l-.6-2.2-2-1.2-2.4.6L1 17l1.7-1.8v-2.4L1 11.1l3-5.2 2.4.6 2-1.2Z" transform="translate(2 -1) scale(.83)"/>',
  cloud:
    '<path d="M6 18a4 4 0 0 1-.4-8A6.5 6.5 0 0 1 18 9a4.5 4.5 0 0 1 0 9H6Z"/><path d="m9 13 3 3 3-3m-3 3V9"/>',
  plus: '<path d="M12 4v16M4 12h16"/>',
  back: '<path d="m14 5-7 7 7 7"/>',
  pin: '<path d="m9 3 9 5-3 3v5l-3 1-2-4-4-2 3-3V3Zm0 11-5 7"/>',
  share: '<path d="M12 15V3m-4 4 4-4 4 4M5 11v9h14v-9"/>',
  trash: '<path d="M4 6h16M9 6V3h6v3M6 6l1 15h10l1-15M10 10v7m4-7v7"/>',
  undo: '<path d="m8 4-5 5 5 5M3 9h10a7 7 0 0 1 0 14"/>',
  redo: '<path d="m16 4 5 5-5 5m5-5H11a7 7 0 0 0 0 14"/>',
  check:
    '<rect x="3" y="3" width="18" height="18" rx="5"/><path d="m7 12 3 3 7-7"/>',
  pen: '<path d="m4 16 12-12 4 4L8 20l-5 1 1-5Zm9-9 4 4M4 16l4 4"/>',
};
for (const el of document.querySelectorAll("[data-icon]"))
  el.innerHTML = `<svg viewBox="0 0 24 24" aria-hidden="true">${paths[el.dataset.icon]}</svg>`;
let notes = [],
  selected = null,
  trash = false,
  histories = new Map(),
  toastTimer,
  storageOK = true,
  saveMessage = "Saved on this device";
function toast(message) {
  $("toast").textContent = message;
  $("toast").hidden = false;
  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => ($("toast").hidden = true), 4500);
}
try {
  const raw = localStorage.getItem(STORAGE_KEY);
  if (raw) notes = validateNotes(JSON.parse(raw));
} catch {
  storageOK = false;
  saveMessage = "Not saved · export a backup";
  toast(
    "Saved data could not be read. Existing storage will not be overwritten. Export new work before leaving.",
  );
}
function persist() {
  if (!storageOK) {
    saveMessage = "Not saved · export a backup";
    $("save-state").textContent = saveMessage;
    return;
  }
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(notes));
    saveMessage = "Saved on this device";
    $("save-state").textContent = saveMessage;
  } catch {
    saveMessage = "Storage full · export a backup";
    $("save-state").textContent = saveMessage;
    toast("Could not save. Export a backup before closing this page.");
  }
}
const current = () => notes.find((n) => n.id === selected);
const date = (value, options) =>
  new Date(value).toLocaleDateString(undefined, options);
const time = (value) =>
  new Date(value).toLocaleTimeString(undefined, {
    hour: "2-digit",
    minute: "2-digit",
  });
function renderList() {
  const visible = filterNotes(notes, $("search").value, trash);
  $("note-count").textContent =
    `${visible.length} ${visible.length === 1 ? "note" : "notes"}`;
  $("note-list").replaceChildren();
  for (const note of visible) {
    const item = document.createElement("div");
    item.setAttribute("role", "listitem");
    const button = document.createElement("button");
    button.className = "note-card" + (note.id === selected ? " active" : "");
    button.setAttribute("aria-current", String(note.id === selected));
    const title = document.createElement("h3");
    title.textContent = note.title.trim() || "Untitled note";
    const body = document.createElement("p");
    body.textContent =
      note.body.trim() ||
      (note.strokes.length ? "Handwritten sketch" : "No additional text");
    const stamp = document.createElement("time");
    stamp.dateTime = note.updated;
    stamp.textContent =
      date(note.updated, { month: "short", day: "numeric" }) +
      "  " +
      time(note.updated);
    button.append(title, body, stamp);
    if (note.pinned) {
      const mark = document.createElement("span");
      mark.className = "pin-indicator";
      mark.textContent = "⌖";
      mark.setAttribute("aria-label", "Pinned");
      button.append(mark);
    }
    button.onclick = () => openNote(note.id);
    item.append(button);
    $("note-list").append(item);
  }
  if (!visible.length) {
    const p = document.createElement("p");
    p.className = "list-empty";
    p.textContent = $("search").value
      ? "No matching notes. Try another search."
      : trash
        ? "No recently deleted notes."
        : "No notes yet.\nTap + to capture a thought.";
    $("note-list").append(p);
  }
}
function counters() {
  const n = current();
  if (!n) return;
  const count = n.body.trim() ? n.body.trim().split(/\s+/u).length : 0;
  $("word-count").textContent = `${count} ${count === 1 ? "word" : "words"}`;
}
function renderDrawing() {
  $("drawing").replaceChildren();
  for (const stroke of current()?.strokes || []) {
    const line = document.createElementNS(
      "http://www.w3.org/2000/svg",
      "polyline",
    );
    line.setAttribute(
      "points",
      stroke.map(([x, y]) => `${x * 1000},${y * 500}`).join(" "),
    );
    $("drawing").append(line);
  }
}
function renderEditor() {
  const n = current();
  $("editor").hidden = !n;
  $("empty-state").hidden = !!n;
  if (!n) {
    document.body.classList.remove("editing");
    return;
  }
  $("note-title").value = n.title;
  $("note-body").value = n.body;
  $("note-title").readOnly = $("note-body").readOnly = n.deleted;
  $("note-date").textContent = date(n.created, {
    year: "numeric",
    month: "long",
    day: "numeric",
  });
  $("note-time").textContent = time(n.updated);
  $("trash-banner").hidden = !n.deleted;
  $("pin").setAttribute("aria-pressed", String(n.pinned));
  $("pin").disabled = n.deleted;
  $("delete-note").disabled = n.deleted;
  for (const id of ["checklist", "draw-toggle", "clear-drawing"])
    $(id).disabled = n.deleted;
  $("drawing-wrap").hidden = !n.strokes.length;
  $("draw-toggle").setAttribute(
    "aria-pressed",
    String(!$("drawing-wrap").hidden),
  );
  $("save-state").textContent = saveMessage;
  counters();
  renderDrawing();
  historyButtons();
}
function openNote(id) {
  selected = id;
  document.body.classList.add("editing");
  renderList();
  renderEditor();
}
function addNote() {
  const n = createNote();
  notes.unshift(n);
  selected = n.id;
  trash = false;
  $("collection").value = "notes";
  $("search").value = "";
  persist();
  openNote(n.id);
  $("note-title").focus();
}
function snapshot(n) {
  return JSON.stringify({ title: n.title, body: n.body, strokes: n.strokes });
}
function remember() {
  const n = current();
  if (!n || n.deleted) return;
  const h = histories.get(n.id) || { undo: [], redo: [] };
  h.undo.push(snapshot(n));
  if (h.undo.length > 100) h.undo.shift();
  h.redo = [];
  histories.set(n.id, h);
}
function changed() {
  const n = current();
  n.updated = new Date().toISOString();
  persist();
  counters();
  historyButtons();
  renderList();
}
function historyButtons() {
  const h = histories.get(selected);
  $("undo").disabled = !h?.undo.length || current()?.deleted;
  $("redo").disabled = !h?.redo.length || current()?.deleted;
}
function moveHistory(from, to) {
  const n = current(),
    h = histories.get(selected);
  if (!n || n.deleted || !h?.[from].length) return;
  h[to].push(snapshot(n));
  Object.assign(n, JSON.parse(h[from].pop()));
  changed();
  renderEditor();
}
$("undo").onclick = () => moveHistory("undo", "redo");
$("redo").onclick = () => moveHistory("redo", "undo");
for (const [id, key] of [
  ["note-title", "title"],
  ["note-body", "body"],
])
  $(id).addEventListener("input", () => {
    const n = current();
    if (!n || n.deleted) return;
    remember();
    n[key] = $(id).value;
    changed();
  });
$("new-note").onclick = $("empty-new").onclick = addNote;
$("search-toggle").onclick = () => {
  $("search-box").hidden = !$("search-box").hidden;
  if (!$("search-box").hidden) $("search").focus();
  else {
    $("search").value = "";
    renderList();
  }
};
$("search").oninput = renderList;
$("collection").onchange = () => {
  trash = $("collection").value === "trash";
  selected = null;
  renderList();
  renderEditor();
};
$("back").onclick = () => document.body.classList.remove("editing");
$("pin").onclick = () => {
  const n = current();
  if (n && !n.deleted) {
    n.pinned = !n.pinned;
    changed();
    renderEditor();
  }
};
$("delete-note").onclick = () => {
  const n = current();
  if (!n) return;
  n.deleted = true;
  n.updated = new Date().toISOString();
  selected = null;
  persist();
  renderList();
  renderEditor();
  toast("Moved to Recently deleted. Restore it from the collection menu.");
};
$("restore").onclick = () => {
  const n = current();
  n.deleted = false;
  n.updated = new Date().toISOString();
  trash = false;
  $("collection").value = "notes";
  persist();
  openNote(n.id);
};
$("permanent-delete").onclick = () => {
  if (!confirm("Permanently delete this note? This cannot be undone.")) return;
  notes = notes.filter((n) => n.id !== selected);
  histories.delete(selected);
  selected = null;
  persist();
  renderList();
  renderEditor();
};
$("checklist").onclick = () => {
  const n = current();
  if (!n || n.deleted) return;
  remember();
  const body = $("note-body");
  const pos = body.selectionStart;
  n.body =
    n.body.slice(0, pos) +
    (pos && n.body[pos - 1] !== "\n" ? "\n" : "") +
    "☐ " +
    n.body.slice(body.selectionEnd);
  body.value = n.body;
  changed();
  body.focus();
};
$("draw-toggle").onclick = () => {
  $("drawing-wrap").hidden = !$("drawing-wrap").hidden;
  $("draw-toggle").setAttribute(
    "aria-pressed",
    String(!$("drawing-wrap").hidden),
  );
};
$("clear-drawing").onclick = () => {
  if (!current()?.strokes.length) return;
  remember();
  current().strokes = [];
  changed();
  renderDrawing();
};
let stroke = null;
function point(e) {
  const r = $("drawing").getBoundingClientRect();
  return [
    Math.max(0, Math.min(1, (e.clientX - r.left) / r.width)),
    Math.max(0, Math.min(1, (e.clientY - r.top) / r.height)),
  ];
}
$("drawing").onpointerdown = (e) => {
  if (!current() || current().deleted || e.button !== 0) return;
  if (current().strokes.length >= 1000) {
    toast("Sketch limit reached. Create another note.");
    return;
  }
  remember();
  stroke = [point(e)];
  current().strokes.push(stroke);
  $("drawing").setPointerCapture(e.pointerId);
  renderDrawing();
};
$("drawing").onpointermove = (e) => {
  if (!stroke || stroke.length >= 10000) return;
  stroke.push(point(e));
  renderDrawing();
};
function finishStroke() {
  if (!stroke) return;
  if (stroke.length === 1) stroke.push([...stroke[0]]);
  stroke = null;
  changed();
  renderDrawing();
}
$("drawing").onpointerup =
  $("drawing").onpointercancel =
  $("drawing").onlostpointercapture =
    finishStroke;
function download(data, name, type) {
  const url = URL.createObjectURL(new Blob([data], { type }));
  const a = document.createElement("a");
  a.href = url;
  a.download = name;
  document.body.append(a);
  a.click();
  a.remove();
  setTimeout(() => URL.revokeObjectURL(url), 1000);
}
$("download-note").onclick = () => {
  const n = current();
  download(
    `${n.title || "Untitled note"}\n\n${n.body}`,
    `${(n.title || "note").replace(/[^\p{L}\p{N} _-]/gu, "").slice(0, 60) || "note"}.txt`,
    "text/plain;charset=utf-8",
  );
  toast("Text exported. Use JSON backup to preserve sketches.");
};
$("export-all").onclick = () => {
  download(
    JSON.stringify(notes, null, 2),
    `notes-backup-${new Date().toISOString().slice(0, 10)}.json`,
    "application/json",
  );
  toast("Backup exported, including sketches and recently deleted notes.");
};
$("import-all").onclick = () => $("import-file").click();
$("import-file").onchange = async (e) => {
  const file = e.target.files[0];
  if (!file) return;
  try {
    if (file.size > 20 * 1024 * 1024)
      throw new Error("Backup exceeds the 20 MB import limit.");
    notes = mergeNotes(notes, JSON.parse(await file.text()));
    selected = null;
    histories.clear();
    persist();
    renderList();
    renderEditor();
    toast("Backup merged. Newer versions of matching notes were kept.");
  } catch (err) {
    toast("Import failed: " + err.message);
  } finally {
    e.target.value = "";
  }
};
$("settings-open").onclick = () => $("settings").showModal();
const media = matchMedia("(prefers-color-scheme: dark)");
let preference = "light";
try {
  const saved = localStorage.getItem("zui-notes-theme");
  if (["light", "dark", "system"].includes(saved)) preference = saved;
} catch {
  /* Storage warning already shown by note loading. */
}
function applyTheme() {
  document.documentElement.dataset.theme =
    preference === "system" ? (media.matches ? "dark" : "light") : preference;
}
$("theme").value = preference;
$("theme").onchange = () => {
  preference = $("theme").value;
  applyTheme();
  try {
    localStorage.setItem("zui-notes-theme", preference);
  } catch {
    toast("Theme preference could not be saved.");
  }
};
media.addEventListener("change", applyTheme);
applyTheme();
document.addEventListener("keydown", (e) => {
  if ((e.ctrlKey || e.metaKey) && e.altKey && e.key.toLowerCase() === "n") {
    e.preventDefault();
    addNote();
  }
});
// Never silently overwrite another tab's changes. Reload after exporting local edits.
window.addEventListener("storage", (e) => {
  if (e.key === STORAGE_KEY) {
    storageOK = false;
    saveMessage = "Another tab changed notes · reload";
    $("save-state").textContent = saveMessage;
    toast(
      "Notes changed in another tab. Export local work, then reload to avoid overwriting it.",
    );
  }
});
renderList();
renderEditor();
