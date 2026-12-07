# KillPop

**Client-side Fabric mod for Minecraft Java 1.21.11**  
Author: **Vpa__**

KillPop shows a configurable visual effect and sound when the local player gets kill credit.

## Included in this source build

- Fabric client project for Minecraft **1.21.11** / Java 21
- Press **K** to open settings
- Separate toggles for **Player Kills (PvP)** and **Mob Kills**
- Separate sound and visual-effect toggles
- Default supplied white silhouette image and Among Us kill sound (MP3 converted to OGG)
- Import a custom **PNG, JPG, or animated GIF** from the settings screen
- Import a custom **OGG** sound from the settings screen
- GIF frames are decoded and cycled as an in-game HUD texture
- Image size, X/Y position, animation preset, speed, and duration controls
- Test Player Kill / Test Mob Kill buttons
- Settings persisted in `.minecraft/config/killpop.json`

## Custom media

Open settings with **K**.

- **Choose Image / GIF** copies the selected PNG/JPG/GIF into `.minecraft/config/killpop/media/` and uses it for the HUD effect. GIFs are animated; very large GIFs may use more memory (the loader caps decoding at 120 frames).
- **Choose OGG Sound** creates/updates a resource pack at `.minecraft/resourcepacks/KillPopCustomAudio`. After choosing a sound, open Options → Resource Packs and enable **KillPop Custom Audio**, then press **F3+T** (or reload resources) if it was already enabled. Minecraft's native resource sound system uses OGG; MP3/WAV are not accepted by this picker.
- **Reset Media to Defaults** returns to the packaged image and Among Us sound.

## Build on GitHub

1. Create a GitHub repository named `KillPop`.
2. Upload the **contents** of this folder, including `.github`.
3. Open **Actions** and run **Build KillPop** (or push to `main`).
4. Download the `KillPop-dev-jar` artifact from the completed workflow.
5. Put the JAR in `.minecraft/mods`. Install Fabric Loader and Fabric API for Minecraft 1.21.11 first.

Java 21 is required. This source has not yet been compiled or tested in a live Minecraft client in this environment; the GitHub Actions build is the next verification step.

## Known limitations

- Kill detection currently relies on direct damage-source attacker attribution. Indirect kills (some projectiles, fire, fall damage, pets, and server-specific kill-credit rules) may not be detected.
- Custom video/MP4 playback is not implemented.
- Custom audio import currently supports OGG only. Convert MP3/WAV to OGG before importing.
- The custom audio pack must be enabled once in Minecraft's Resource Packs menu.

## License

MIT
