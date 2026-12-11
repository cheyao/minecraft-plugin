# 2.1.0

A rewrite of 2D Minecraft. Create a world with the 2D world world type to play.

## New Dependencies

- On Fabric, [Mod Menu](https://modrinth.com/mod/modmenu) is optional and adds a settings button to the mod list.

## What's New

- Minecraft 26.4 support (Fabric and NeoForge).

- New camera modes:
  - Locked (Side) (default)
  - Locked (Angled)
  - Third Person
  - Free
- Walkable width: walk in 1, 2 (default) or 3 rows of the strip, starting from the front row. Change it in the settings while playing (singleplayer, or as an operator), under Game Rules when creating a world, or with `/gamerule flat_minecraft:playable_width <1-3>`.
- **Settings** are in Options > Video Settings, and in the mod list (Mod Menu on Fabric, the Mods screen on NeoForge and Forge).
- **Only 2D worlds are affected**: normal worlds and the End play like vanilla, and the camera switches automatically when you change dimension.
- **Servers are supported**: install the mod on both the server and the client. Players without the mod can still join, but see the world in 3D.

