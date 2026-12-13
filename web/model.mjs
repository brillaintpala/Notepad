export const STORAGE_KEY = "zui-notes-web-v1";
export function createNote() {
  const now = new Date().toISOString();
  return {
    id: crypto.randomUUID(),
    title: "",
    body: "",
    pinned: false,
    deleted: false,
    created: now,
    updated: now,
    strokes: [],
  };
}
export function validateNotes(value) {
  if (!Array.isArray(value) || value.length > 5000)
    throw new Error("Expected an array of up to 5,000 notes.");
  const ids = new Set();
  return value.map((n) => {
    if (
      !n ||
      typeof n.id !== "string" ||
      !n.id ||
      ids.has(n.id) ||
      typeof n.title !== "string" ||
      typeof n.body !== "string" ||
      n.title.length > 1000 ||
      n.body.length > 1000000 ||
      !Number.isFinite(Date.parse(n.created)) ||
      !Number.isFinite(Date.parse(n.updated))
    )
      throw new Error("Invalid note or duplicate note ID.");
    ids.add(n.id);
    const strokes = n.strokes ?? [];
    if (
      !Array.isArray(strokes) ||
      strokes.length > 1000 ||
      strokes.some(
        (s) =>
          !Array.isArray(s) ||
          s.length > 10000 ||
          s.some(
            (p) =>
              !Array.isArray(p) ||
              p.length !== 2 ||
              p.some((v) => !Number.isFinite(v) || v < 0 || v > 1),
          ),
      )
    )
      throw new Error("Invalid drawing data.");
    return {
      id: n.id,
      title: n.title,
      body: n.body,
      pinned: n.pinned === true,
      deleted: n.deleted === true,
      created: n.created,
      updated: n.updated,
      strokes,
    };
  });
}
export function filterNotes(notes, query = "", trash = false) {
  const q = query.toLocaleLowerCase();
  return notes
    .filter(
      (n) =>
        n.deleted === trash &&
        `${n.title}\n${n.body}`.toLocaleLowerCase().includes(q),
    )
    .sort(
      (a, b) =>
        Number(b.pinned) - Number(a.pinned) ||
        Date.parse(b.updated) - Date.parse(a.updated),
    );
}
export function mergeNotes(current, incoming) {
  const map = new Map(current.map((n) => [n.id, n]));
  for (const n of validateNotes(incoming))
    if (
      !map.has(n.id) ||
      Date.parse(n.updated) > Date.parse(map.get(n.id).updated)
    )
      map.set(n.id, n);
  return validateNotes([...map.values()]);
}
