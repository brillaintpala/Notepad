import { mkdir, copyFile } from "node:fs/promises";
await mkdir(new URL("./dist/", import.meta.url), { recursive: true });
for (const file of ["index.html", "styles.css", "app.mjs", "model.mjs"])
  await copyFile(
    new URL(file, import.meta.url),
    new URL("dist/" + file, import.meta.url),
  );
console.log(
  "Static web build written to web/dist; no Android APK is produced.",
);
