# 2D Minecraft

Avaliable for download on Modrinth and Curseforge: https://modrinth.com/mod/2d-minecraft, https://www.curseforge.com/minecraft/mc-mods/minecraft-2d

Have you ever wanted to play minecraft but 2D? Here you have it!

Play a unique minecraft experience with a 3 blocks wide world and a locked in place camera!

| Minecraft | Loaders                                                          |
|-----------|------------------------------------------------------------------|
| 26.4      | Fabric, NeoForge                                                 |
| 26.3      | Fabric, NeoForge                                                 |
| 1.21.1    | Fabric, NeoForge                                                 |
| 1.20.1    | Fabric, Forge (the Forge build also runs on NeoForge for 1.20.1) |

Create a world with the "2D world" world type; other world types
are left untouched. The Nether is 2D too, and the End is vanilla.
Strongholds always sit on the strip with their end portal centred on it, and
Nether fortresses and bastions are placed on the strip.

The camera can be changed in Options > Video Settings > 2D Camera, or from the
mod list (with Mod Menu on Fabric, or the Mods screen on NeoForge and Forge):

- **Locked (Side)** (default): fixed, looking straight at the strip.
- **Locked (Angled)**: looking down at the strip at an angle, turned towards the
  way you face; it swings to the mirrored angle when you turn around.
- **Third Person**: follows the mouse, always in third person.
- **Free**: like vanilla; F5 changes the perspective.

The strip is 3 blocks wide. How many of those rows players and mobs can walk in
is the `flat_minecraft:playable_width` game rule: 1, 2 (default) or 3, starting
from the front row. Set it under Game Rules when creating a world, or with
`/gamerule flat_minecraft:playable_width 3`.

I've seen a 2D Minecraft video when I was small and it always sucked in my head. So I made this mod.

It was quite complicated, no up to date docs on how to make a world preset was avaliable, so I had to dig through a sea of old discord messages and experiment a ton to find out how.

Anyways Java is easy, it's just slow C++


## Development

This mod uses [Stonecutter](https://stonecutter.kikugie.dev/) (based on
[stonecutter-mod-template](https://github.com/rotgruengelb/stonecutter-mod-template)) so one codebase
can target several Minecraft versions and loaders (see the table above).

* Mod metadata and per-version dependencies live in `stonecutter.properties.toml`.
* Supported versions/loaders are registered in `settings.gradle.kts`.
* Access wideners (Fabric) and access transformers (NeoForge/Forge) are per version:
  `src/main/resources/aw/<mc version>.accesswidener` and `src/main/resources/aw/<mc version>.cfg`.
* Sources use official Mojang mappings.

```bash
./gradlew buildAndCollect   # build every version into build/libs/
./gradlew runActiveClient   # run the active Stonecutter version
```

To add a Minecraft version: add `[fabric."<version>"]` and `[neoforge."<version>"]` tables to
`stonecutter.properties.toml`, add `match("<version>", "fabric", "neoforge")` to `settings.gradle.kts`, add
`aw/<version>.accesswidener` and `aw/<version>.cfg`, and guard
version-specific code with Stonecutter comments (`//? if >=1.21.4 { ... }`).
