package com.cyao.flatminecraft.world;

import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;

/** Implemented on {@link net.minecraft.world.level.chunk.ChunkGeneratorStructureState} by a mixin. */
public interface PaperStructureState {
	/** Called by {@link PaperWorldGenerator} right after creating the state, before any structure position is computed. */
	void flat_minecraft$markPaperWorld();

	boolean flat_minecraft$isPaperWorld();

	/** Whether structures of this placement are moved onto the strip (Nether fortresses and bastions). */
	boolean flat_minecraft$isPinnedToStrip(StructurePlacement placement);
}
