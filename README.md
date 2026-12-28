# Top228 Client — Fabric 1.21.11

A client-side ClickGUI prototype styled with dark translucent panels and pink accents.

## Features implemented
- Right Shift opens/closes the ClickGUI.
- Five module columns, click-to-toggle states, text filtering, keyboard scrolling.
- Sprint module: holds sprint while moving forward (and not sneaking).

## Important
The other listed modules are UI toggles/placeholders in this first build; they do not implement combat cheats, packet manipulation, reach, ESP, or flight. Do not assume they work just because they can be toggled. Multiplayer servers may prohibit cheat clients.

## Build
Requires JDK 21 and an internet connection for Gradle/Fabric dependencies:

```bash
gradle build
```

The distributable JAR is produced in `build/libs/` (choose the JAR without `-dev`).

Minecraft: 1.21.11; Fabric Loader: 0.18.1; Fabric API: 0.141.3+1.21.11; Yarn: 1.21.11+build.5.


## Build JAR on GitHub (no Gradle installation needed)

1. Create a new repository on GitHub.
2. Upload the **contents** of this `Top228Client` folder (including the hidden `.github` folder) to the repository.
3. Open the repository's **Actions** tab.
4. Select **Build Top228 Client JAR** and click **Run workflow** (or push to `main`/`master`).
5. When the workflow finishes, open its run and download the artifact named
   `Top228Client-Minecraft-1.21.11` from the **Artifacts** section.

The compiled mod JAR is inside that downloaded artifact. Use the non-`-dev`,
non-`-sources` JAR in your Minecraft `mods` folder. This workflow builds the
existing source code; it does not add functionality to placeholder modules.
