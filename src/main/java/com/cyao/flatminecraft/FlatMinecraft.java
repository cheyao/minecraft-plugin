package com.cyao.flatminecraft;

import com.cyao.flatminecraft.network.PaperWorldPayload;
import com.cyao.flatminecraft.platform.Platform;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.phys.AABB;
import net.minecraft.util.Mth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? if >=26
/*import net.minecraft.world.level.storage.LevelData;*/

//? fabric {
import com.cyao.flatminecraft.platform.fabric.FabricPlatform;
//?} neoforge {
/*import com.cyao.flatminecraft.platform.neoforge.NeoforgePlatform;
*///?} forge {
/*import com.cyao.flatminecraft.platform.forge.ForgePlatform;
*///?}

public class FlatMinecraft {
	public static final String MOD_ID = /*$ mod_id*/ "flat_minecraft";
	/** Namespace of the mod's content. Kept from 1.x (when it was the mod id) so existing worlds still load. */
	public static final String NAMESPACE = "flat-minecraft";
	public static final String MOD_VERSION = /*$ mod_version*/ "2.1.0";
	public static final String MOD_FRIENDLY_NAME = /*$ mod_name*/ "2D Minecraft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final Platform PLATFORM = createPlatformInstance();

	public static void onInitialize() {
		LOGGER.info("Initializing {} {} on {}", MOD_FRIENDLY_NAME, MOD_VERSION, xplat().loader());
		// From 26 on, game rules are registry entries, registered by the loader entrypoints
		//? if <26
		PlayableWidth.register();
	}

	public static void onInitializeClient() {
		LOGGER.info("Initializing {} client", MOD_FRIENDLY_NAME);
	}

	/** Called when a player joins, respawns or changes dimension. */
	public static void onPlayerEnteredLevel(ServerPlayer player) {
		syncPlayer(player);

		// Spawn searches check for room before the player is moved into the strip, so a spawning player can end up inside blocks
		ServerLevel level = (ServerLevel) player.level();
		if (PaperWorld.isPaperWorld(level) && !level.noCollision(player)) {
			player.teleportTo(player.getX(), findFreeY(level, player), player.getZ());
		}
	}

	/**
	 * Where to put a player stuck inside blocks. Under the open sky that's the surface; searching for the nearest gap would
	 * often end in a cave. Under a roof (the Nether), the top of the column is the roof, so take the nearest gap instead.
	 */
	private static double findFreeY(ServerLevel level, ServerPlayer player) {
		//? if >=1.21.2 {
		/*int minY = level.getMinY();
		*///?} else {
		int minY = level.getMinBuildHeight();
		//?}
		int maxY = minY + level.getHeight();

		if (!level.dimensionType().hasCeiling()) {
			// The hitbox can stand over several columns of different heights: stand on the highest
			AABB box = player.getBoundingBox();
			int surface = minY;
			for (int x = Mth.floor(box.minX); x <= Mth.floor(box.maxX); x++) {
				for (int z = Mth.floor(box.minZ); z <= Mth.floor(box.maxZ); z++) {
					if (PaperWorld.isInStrip(z)) {
						surface = Math.max(surface, level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z));
					}
				}
			}
			for (int y = surface; y < maxY; y++) {
				if (level.noCollision(player, box.move(0, y - player.getY(), 0))) {
					return y;
				}
			}
			return surface;
		}

		for (int dy = 1; dy < level.getHeight(); dy++) {
			for (int signedDy : new int[]{dy, -dy}) {
				double y = player.getY() + signedDy;
				if (y >= minY && y < maxY && level.noCollision(player, player.getBoundingBox().move(0, signedDy, 0))) {
					return y;
				}
			}
		}
		return player.getY();
	}

	/** Tells the player's client whether the level it is now in is a paper world. */
	public static void syncPlayer(ServerPlayer player) {
		ServerLevel level = (ServerLevel) player.level();
		xplat().sendToPlayer(player, new PaperWorldPayload(PaperWorld.isPaperWorld(level), PlayableWidth.get(level)));
	}

	public static void onPlayableWidthChanged(MinecraftServer server) {
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			syncPlayer(player);
		}
	}

	/**
	 * The world spawn is picked by a climate search that knows nothing about the strip: it can be hundreds of blocks away
	 * from it, or on the strip but underground or underwater. Move it onto dry ground at the top of the strip.
	 * Players spawn on a random column around it, and when none of those are dry land (an ocean), on the spawn itself.
	 */
	public static void onServerStarted(MinecraftServer server) {
		//? if >=26 {
		/*LevelData.RespawnData respawn = server.getRespawnData();
		ServerLevel level = server.getLevel(respawn.dimension());
		if (level != null && PaperWorld.isPaperWorld(level) && !isGoodSpawn(level, respawn.pos())) {
			BlockPos spawn = findSpawnOnStrip(level, respawn.pos().getX());
			server.setRespawnData(LevelData.RespawnData.of(respawn.dimension(), spawn, respawn.yaw(), respawn.pitch()));
			LOGGER.info("Moved the world spawn onto the 2D strip: {}", spawn);
		}
		*///?} else {
		ServerLevel level = server.overworld();
		BlockPos current = level.getSharedSpawnPos();
		if (PaperWorld.isPaperWorld(level) && !isGoodSpawn(level, current)) {
			BlockPos spawn = findSpawnOnStrip(level, current.getX());
			level.setDefaultSpawnPos(spawn, level.getSharedSpawnAngle());
			LOGGER.info("Moved the world spawn onto the 2D strip: {}", spawn);
		}
		//?}
	}

	/** The front row of the strip, which is playable whatever the playable width. */
	private static final int SPAWN_Z = PaperWorld.MIN_Z;
	/** How far along the strip to look for dry land, in blocks each way. */
	private static final int SPAWN_SEARCH_DISTANCE = 1024;

	private static boolean isGoodSpawn(ServerLevel level, BlockPos pos) {
		return pos.getZ() == SPAWN_Z && pos.equals(dryGroundAt(level, pos.getX()));
	}

	/** The nearest dry ground along the strip, searching outwards from {@code x}. */
	private static BlockPos findSpawnOnStrip(ServerLevel level, int x) {
		for (int distance = 0; distance <= SPAWN_SEARCH_DISTANCE; distance++) {
			for (int candidate : distance == 0 ? new int[]{x} : new int[]{x + distance, x - distance}) {
				BlockPos pos = dryGroundAt(level, candidate);
				if (pos != null) {
					return pos;
				}
			}
		}
		// All ocean: spawn on the water
		ChunkAccess chunk = level.getChunk(x >> 4, SPAWN_Z >> 4);
		return new BlockPos(x, chunk.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x & 15, SPAWN_Z & 15) + 1, SPAWN_Z);
	}

	/** The position on top of the highest block of the column, if that block is solid ground rather than water or lava. */
	private static @Nullable BlockPos dryGroundAt(ServerLevel level, int x) {
		// Loads (and generates) the chunk: Level#getHeight would answer the bottom of the world for a chunk that isn't loaded
		ChunkAccess chunk = level.getChunk(x >> 4, SPAWN_Z >> 4);
		BlockPos top = new BlockPos(x, chunk.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x & 15, SPAWN_Z & 15), SPAWN_Z);
		BlockState state = level.getBlockState(top);
		if (!state.getFluidState().isEmpty() || !state.isFaceSturdy(level, top, Direction.UP)) {
			return null;
		}
		return top.above();
	}

	/** Client only. */
	public static void onClientPayload(PaperWorldPayload payload) {
		PaperWorld.setClientPlayableWidth(payload.playableWidth());
		PaperWorld.setClientActive(payload.active());
	}

	public static void onClientDisconnect() {
		PaperWorld.setClientActive(false);
		PaperWorld.setClientPlayableWidth(PlayableWidth.DEFAULT);
	}

	public static Platform xplat() {
		return PLATFORM;
	}

	private static Platform createPlatformInstance() {
		//? fabric {
		return new FabricPlatform();
		//?} neoforge {
		/*return new NeoforgePlatform();
		*///?} forge {
		/*return new ForgePlatform();
		*///?}
	}

	public static ResourceLocation id(String path) {
		//? if >=1.21 {
		return ResourceLocation.fromNamespaceAndPath(NAMESPACE, path);
		//?} else {
		/*return new ResourceLocation(NAMESPACE, path);
		*///?}
	}
}
