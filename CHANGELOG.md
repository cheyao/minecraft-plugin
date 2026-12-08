# 2.0.0

A rewrite of 2D Minecraft. Create a world with the 2D world world type to play.

## Versions and loaders

- Now available for Minecraft **1.20.1**, **1.21.1** and **26.3**.
- Supports **Fabric**, **NeoForge** (1.21.1 and 26.3) and **Forge** (1.20.1; the Forge jar also runs on NeoForge 1.20.1).

## Whats New

- 2D Nether
- Complete game
  - Stronghold is now on the strip
  - The end portal is always centred on the strip.
  - Nether fortresses and bastions are placed on the strip, so you can find blaze rods and piglins.
- Now normal worlds and the End play like vanilla, and the camera switches automatically when you change dimension.
- Servers are supported. Install the mod on both the server and the client. Players without the mod can still join, but see the world in 3D.

## Changes

- The world spawn fixed
- Water, lava and blocks moved by pistons can no longer escape the strip into the void
- Trees, ores and structures no longer float in front of or behind the strip
- Chunks far from the strip skip terrain, cave and decoration generation, so worlds generate faster

## Notes

- `/locate structure` can point to the wrong place for Nether fortresses and bastions in a 2D Nether. But normally just change the last coordinate to 0 and it should work. (From Experience)

