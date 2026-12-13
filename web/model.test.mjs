import { test } from "node:test";
import assert from "node:assert/strict";
import {
  createNote,
  validateNotes,
  filterNotes,
  mergeNotes,
} from "./model.mjs";
test("creates a valid empty note with distinct IDs", () => {
  const a = createNote();
  assert.notEqual(a.id, createNote().id);
  assert.deepEqual(validateNotes([a]), [a]);
});
test("search is case insensitive, excludes trash, pins sort first", () => {
  const a = { ...createNote(), title: "Shopping" },
    b = { ...createNote(), title: "SHOP", pinned: true },
    c = { ...createNote(), title: "shop", deleted: true };
  assert.deepEqual(
    filterNotes([a, b, c], "shop").map((n) => n.id),
    [b.id, a.id],
  );
  assert.equal(filterNotes([a, b, c], "", true)[0].id, c.id);
});
test("import rejects malformed notes, duplicate IDs and invalid ink", () => {
  const n = createNote();
  for (const value of [
    {},
    [{}],
    [n, n],
    [{ ...n, strokes: [[[Infinity, 0]]] }],
    [{ ...n, body: null }],
    [{ ...n, updated: "invalid" }],
  ])
    assert.throws(() => validateNotes(value));
});
test("merge keeps newer matching notes and accepts new IDs", () => {
  const a = { ...createNote(), updated: "2026-01-01T00:00:00Z" },
    b = { ...a, title: "new", updated: "2026-02-01T00:00:00Z" },
    c = createNote();
  assert.equal(mergeNotes([a], [b, c]).length, 2);
  assert.equal(mergeNotes([b], [a])[0].title, "new");
});
test("HTML remains plain text and unknown fields are discarded", () => {
  const n = {
    ...createNote(),
    body: "<script>alert(1)</script>",
    injected: true,
  };
  const [safe] = validateNotes([n]);
  assert.equal(safe.body, n.body);
  assert.equal(safe.injected, undefined);
});
test("valid normalized sketch data survives backup validation", () => {
  const n = {
    ...createNote(),
    strokes: [
      [
        [0, 0],
        [1, 0.5],
      ],
    ],
  };
  assert.deepEqual(validateNotes([n])[0].strokes, n.strokes);
});
