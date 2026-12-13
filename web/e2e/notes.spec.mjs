import { test, expect } from "@playwright/test";
test.beforeEach(async ({ page }) => {
  await page.goto("/");
});
test("create, edit and reload a saved note", async ({ page }) => {
  await page.getByRole("button", { name: "New note", exact: true }).click();
  await page
    .getByRole("textbox", { name: "Note title", exact: true })
    .fill("Weekend plans");
  await page
    .getByRole("textbox", { name: "Note content", exact: true })
    .fill("Visit the library");
  await expect(page.locator("#save-state")).toHaveText("Saved on this device");
  await page.reload();
  await page.getByRole("button", { name: /Weekend plans/ }).click();
  await expect(
    page.getByRole("textbox", { name: "Note content", exact: true }),
  ).toHaveValue("Visit the library");
});
test("undo, redo, trash and restore", async ({ page }) => {
  await page.locator("#new-note").click();
  await page.locator("#note-title").fill("A note");
  await page.locator("#note-body").fill("Remember this");
  await page.getByRole("button", { name: "Undo edit" }).click();
  await expect(page.locator("#note-body")).toHaveValue("");
  await page.getByRole("button", { name: "Redo edit" }).click();
  await expect(page.locator("#note-body")).toHaveValue("Remember this");
  await page
    .getByRole("button", { name: "Move note to recently deleted" })
    .click();
  await page.getByLabel("Collection", { exact: true }).selectOption("trash");
  await page.getByRole("button", { name: /A note/ }).click();
  await expect(page.locator("#note-body")).toHaveAttribute("readonly", "");
  await page.getByRole("button", { name: "Restore note" }).click();
  await expect(page.locator("#trash-banner")).toBeHidden();
  await expect(page.locator("#note-body")).toHaveValue("Remember this");
});
test("search treats HTML as text and filters notes", async ({ page }, info) => {
  await page.locator("#new-note").click();
  await page.locator("#note-title").fill("<img src=x onerror=alert(1)>");
  if (info.project.name === "phone")
    await page.getByRole("button", { name: "Back to notes" }).click();
  await page.getByRole("button", { name: "Search notes", exact: true }).click();
  await page.getByRole("searchbox", { name: "Search notes" }).fill("missing");
  await expect(page.locator("#note-count")).toHaveText("0 notes");
  await page.getByRole("searchbox", { name: "Search notes" }).fill("onerror");
  await expect(page.locator("#note-count")).toHaveText("1 note");
  await expect(page.locator("#note-list img")).toHaveCount(0);
});
test("theme and JSON backup export", async ({ page }) => {
  await page.locator("#settings-open").click();
  await page.getByLabel("Appearance").selectOption("dark");
  await expect(page.locator("html")).toHaveAttribute("data-theme", "dark");
  const event = page.waitForEvent("download");
  await page.locator("#export-all").click();
  expect((await event).suggestedFilename()).toMatch(/^notes-backup-.*\.json$/);
});
test("no horizontal page overflow", async ({ page }) => {
  expect(
    await page.evaluate(
      () => document.documentElement.scrollWidth <= innerWidth,
    ),
  ).toBe(true);
  await page.locator("#new-note").click();
  expect(
    await page.evaluate(
      () => document.documentElement.scrollWidth <= innerWidth,
    ),
  ).toBe(true);
});
test("imports a valid JSON backup and rejects malformed backup", async ({
  page,
}) => {
  await page.locator("#settings-open").click();
  const note = {
    id: "import-example",
    title: "Imported note",
    body: "Backup text",
    created: "2026-01-01T00:00:00Z",
    updated: "2026-01-01T00:00:00Z",
    strokes: [],
    pinned: false,
    deleted: false,
  };
  await page
    .locator("#import-file")
    .setInputFiles({
      name: "backup.json",
      mimeType: "application/json",
      buffer: Buffer.from(JSON.stringify([note])),
    });
  await page.getByRole("button", { name: "Close settings" }).click();
  await page.getByRole("button", { name: /Imported note/ }).click();
  await expect(page.locator("#note-body")).toHaveValue("Backup text");
  await page
    .locator("#import-file")
    .setInputFiles({
      name: "bad.json",
      mimeType: "application/json",
      buffer: Buffer.from("[{}]"),
    });
  await expect(page.locator("#toast")).toContainText("Import failed");
  await expect(page.locator("#note-body")).toHaveValue("Backup text");
});
test("browser ink persists after reload", async ({ page }) => {
  await page.locator("#new-note").click();
  await page.locator("#note-title").fill("Sketch example");
  await page.locator("#draw-toggle").click();
  const box = await page.locator("#drawing").boundingBox();
  await page.mouse.move(box.x + 20, box.y + 20);
  await page.mouse.down();
  await page.mouse.move(box.x + 90, box.y + 45, { steps: 8 });
  await page.mouse.up();
  await expect(page.locator("#drawing polyline")).toHaveCount(1);
  await page.reload();
  await page.getByRole("button", { name: /Sketch example/ }).click();
  await expect(page.locator("#drawing polyline")).toHaveCount(1);
});
test("corrupt saved data is not silently overwritten", async ({ page }) => {
  await page.evaluate(() =>
    localStorage.setItem("zui-notes-web-v1", "invalid-json"),
  );
  await page.reload();
  await page.locator("#new-note").click();
  await page.locator("#note-title").fill("Unsaved draft");
  await expect(page.locator("#save-state")).toContainText("Not saved");
  expect(
    await page.evaluate(() => localStorage.getItem("zui-notes-web-v1")),
  ).toBe("invalid-json");
});
