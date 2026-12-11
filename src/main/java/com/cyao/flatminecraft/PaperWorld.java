package com.cyao.flatminecraft;

import com.cyao.flatminecraft.world.PaperWorldGenerator;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

/**
 * Decides whether a level is a 2D "paper world", where the 2D rules (position clamp, locked camera) apply.
 */
public final class PaperWorld {
	/** The strip of blocks that make up the 2D world. */
	public static final int MIN_Z = -1;
	public static final int MAX_Z = 1;
	/** Half the width of a player, so they stay inside the playable rows. */
	private static final double ENTITY_HALF_WIDTH = 0.3;

	/** Whether the level the client is currently in is a paper world, as last reported by the server. */
	private static volatile boolean clientActive = false;
	/** The playable width of that level, as last reported by the server. */
	private static volatile int clientPlayableWidth = PlayableWidth.DEFAULT;

	/** Set while this thread runs world generation that may create entities (structures, features, initial mobs). */
	private static final ThreadLocal<Boolean> GENERATING = ThreadLocal.withInitial(() -> false);

	private PaperWorld() {
	}

	public static boolean isActive(Level level) {
		if (level == null) {
			return false;
		}
		if (level.isClientSide()) {
			return clientActive;
		}
		return level instanceof ServerLevel serverLevel && isPaperWorld(serverLevel);
	}

	public static boolean isPaperWorld(ServerLevel level) {
		return level.getChunkSource().getGenerator() instanceof PaperWorldGenerator;
	}

	/** How many rows of the strip entities can be in, counted from the front row (Z = {@link #MIN_Z}, nearest the camera). */
	public static int playableWidth(Level level) {
		if (level.isClientSide()) {
			return clientPlayableWidth;
		}
		return level instanceof ServerLevel serverLevel ? PlayableWidth.get(serverLevel) : PlayableWidth.DEFAULT;
	}

	/** Keeps an entity's Z inside the playable rows. */
	public static double clampEntityZ(Level level, double z) {
		return Math.max(MIN_Z + ENTITY_HALF_WIDTH, Math.min(z, MIN_Z + playableWidth(level) - ENTITY_HALF_WIDTH));
	}

	public static int getClientPlayableWidth() {
		return clientPlayableWidth;
	}

	public static void setClientPlayableWidth(int width) {
		clientPlayableWidth = Math.max(PlayableWidth.MIN, Math.min(width, PlayableWidth.MAX));
	}

	public static boolean isClientActive() {
		return clientActive;
	}

	public static void setClientActive(boolean active) {
		clientActive = active;
	}

	public static boolean isGenerating() {
		return GENERATING.get();
	}

	public static void runGenerating(Runnable action) {
		boolean previous = GENERATING.get();
		GENERATING.set(true);
		try {
			action.run();
		} finally {
			GENERATING.set(previous);
		}
	}

	public static boolean isInStrip(int z) {
		return z >= MIN_Z && z <= MAX_Z;
	}
}
