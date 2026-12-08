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
	/** Range entity positions are clamped to. Lower Z is towards the camera. */
	public static final double MIN_ENTITY_Z = -1.0;
	public static final double MAX_ENTITY_Z = 0.5;

	/** Whether the level the client is currently in is a paper world, as last reported by the server. */
	private static volatile boolean clientActive = false;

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
