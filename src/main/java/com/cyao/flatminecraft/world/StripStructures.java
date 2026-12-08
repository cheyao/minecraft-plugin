package com.cyao.flatminecraft.world;

import com.cyao.flatminecraft.PaperWorld;
import net.minecraft.world.level.ChunkPos;

import java.util.ArrayList;
import java.util.List;

/** Moves structures of a paper world onto its strip, for the ones the game can't be finished without. */
public final class StripStructures {
	/** Chunk row that pinned structures start in. */
	public static final int STRIP_CHUNK_Z = 0;

	private StripStructures() {
	}

	/**
	 * Strongholds are placed in rings around the world origin, so almost none of them would cross the strip.
	 * Move each one onto the strip at the same distance from the origin, on the side of the origin it was on.
	 */
	public static List<ChunkPos> ringPositionsOnStrip(List<ChunkPos> positions) {
		List<ChunkPos> moved = new ArrayList<>(positions.size());
		for (ChunkPos pos : positions) {
			int x = pos.getMinBlockX() >> 4;
			int z = pos.getMinBlockZ() >> 4;
			int distance = (int) Math.round(Math.sqrt((double) x * x + (double) z * z));
			boolean positive = x != 0 ? x > 0 : z >= 0;
			moved.add(new ChunkPos(positive ? distance : -distance, STRIP_CHUNK_Z));
		}
		return moved;
	}

	/** Z of the centre of the portal ring in a stronghold portal room, in the room's local coordinates. */
	public static final int PORTAL_LOCAL_X = 5;
	public static final int PORTAL_LOCAL_Z = 10;

	/** The rows just outside the strip, where the end portal ring has frames the player can't reach. */
	public static boolean isPortalFrameRow(int z) {
		return z == PaperWorld.MIN_Z - 1 || z == PaperWorld.MAX_Z + 1;
	}
}
