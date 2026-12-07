# KillPop

**Client-side Fabric mod for Minecraft Java 1.21.11**  
Author: **Vpa__**

KillPop displays a configurable visual effect and sound when the local player receives kill credit.

## Features
- Press **K** to open settings
- Separate Player Kills (PvP) and Mob Kills toggles
- Independent sound and visual-effect toggles
- Import PNG/JPG or animated GIF effects
- Import custom OGG audio (enable the generated KillPopCustomAudio resource pack)
- Resize and position controls, animation presets, speed and duration
- Test Player Kill and Test Mob Kill buttons
- Settings saved in `.minecraft/config/killpop.json`

## Limitations
- MP4/video playback is not implemented.
- Custom sound import supports OGG only, not MP3/WAV.
- Kill detection currently checks direct damage-source attacker attribution; indirect kills and server-specific kill-credit behavior may not be detected.
- The custom audio resource pack must be enabled in Minecraft's Resource Packs menu.

## Build
Use Java 21 and Fabric Loom. GitHub Actions workflow **Build KillPop** builds the JAR and uploads it as the `KillPop-dev-jar` artifact. After a successful run, download the artifact and place the JAR in `.minecraft/mods`. Install Fabric Loader and Fabric API for Minecraft 1.21.11.

**Build status:** source has not yet been verified by a successful CI build or a live Minecraft test.

## License
MIT
