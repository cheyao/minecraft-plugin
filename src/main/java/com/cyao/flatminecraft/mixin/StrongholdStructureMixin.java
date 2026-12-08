package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.world.PaperWorldGenerator;
import com.cyao.flatminecraft.world.StripStructures;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import net.minecraft.world.level.levelgen.structure.structures.StrongholdPieces;
import net.minecraft.world.level.levelgen.structure.structures.StrongholdStructure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

/**
 * The portal room is somewhere in the stronghold's maze, rarely on the strip. Shift the whole stronghold along Z so the
 * end portal is centred on the strip.
 */
@Mixin(StrongholdStructure.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public abstract class StrongholdStructureMixin {
	@Inject(method = "generatePieces", at = @At("TAIL"))
	private static void centrePortalOnStrip(StructurePiecesBuilder builder, Structure.GenerationContext context, CallbackInfo ci) {
		if (!(context.chunkGenerator() instanceof PaperWorldGenerator)) {
			return;
		}
		List<StructurePiece> pieces = ((StructurePiecesBuilderAccessor) builder).flat_minecraft$getPieces();
		for (StructurePiece piece : pieces) {
			if (piece instanceof StrongholdPieces.PortalRoom) {
				int portalZ = ((StructurePieceAccessor) piece).flat_minecraft$getWorldZ(StripStructures.PORTAL_LOCAL_X, StripStructures.PORTAL_LOCAL_Z);
				for (StructurePiece moved : pieces) {
					moved.move(0, 0, -portalZ);
				}
				return;
			}
		}
	}
}
