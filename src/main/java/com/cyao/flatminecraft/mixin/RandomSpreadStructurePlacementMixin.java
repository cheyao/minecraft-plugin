package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.world.PaperStructureState;
import com.cyao.flatminecraft.world.StripStructures;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Structures are placed once per square region of chunks, at a random chunk inside it.
 * For pinned placements, the regions crossed by the strip put their structure on the strip instead.
 */
@Mixin(RandomSpreadStructurePlacement.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public abstract class RandomSpreadStructurePlacementMixin {
	@Shadow
	public abstract int spacing();

	@Shadow
	public abstract ChunkPos getPotentialStructureChunk(long seed, int chunkX, int chunkZ);

	@Inject(method = "isPlacementChunk", at = @At("HEAD"), cancellable = true)
	private void pinToStrip(ChunkGeneratorStructureState state, int chunkX, int chunkZ, CallbackInfoReturnable<Boolean> cir) {
		if (!((PaperStructureState) state).flat_minecraft$isPinnedToStrip((RandomSpreadStructurePlacement) (Object) this)) {
			return;
		}
		if (Math.floorDiv(chunkZ, this.spacing()) == Math.floorDiv(StripStructures.STRIP_CHUNK_Z, this.spacing())) {
			ChunkPos potential = this.getPotentialStructureChunk(state.getLevelSeed(), chunkX, chunkZ);
			cir.setReturnValue(chunkZ == StripStructures.STRIP_CHUNK_Z && chunkX == potential.getMinBlockX() >> 4);
		}
	}
}
