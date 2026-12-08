package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.world.PaperStructureState;
import com.cyao.flatminecraft.world.StripStructures;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.core.Holder;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.BuiltinStructures;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@Mixin(ChunkGeneratorStructureState.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public abstract class ChunkGeneratorStructureStateMixin implements PaperStructureState {
	@Shadow
	@Final
	private List<Holder<StructureSet>> possibleStructureSets;

	@Unique
	private volatile boolean paperWorld;

	@Unique
	private final Set<StructurePlacement> pinnedPlacements = Collections.newSetFromMap(new IdentityHashMap<>());

	@Override
	public void flat_minecraft$markPaperWorld() {
		// Blaze rods are needed for eyes of ender, so the strip must cross fortresses. Fortresses share their placement with bastions.
		for (Holder<StructureSet> set : this.possibleStructureSets) {
			if (set.value().structures().stream().anyMatch(entry -> entry.structure().is(BuiltinStructures.FORTRESS))) {
				this.pinnedPlacements.add(set.value().placement());
			}
		}
		this.paperWorld = true;
	}

	@Override
	public boolean flat_minecraft$isPaperWorld() {
		return this.paperWorld;
	}

	@Override
	public boolean flat_minecraft$isPinnedToStrip(StructurePlacement placement) {
		return this.paperWorld && this.pinnedPlacements.contains(placement);
	}

	// Strongholds (and any other ring placed structure)
	@Inject(method = "generateRingPositions", at = @At("RETURN"), cancellable = true)
	private void moveRingsOntoStrip(Holder<StructureSet> set, ConcentricRingsStructurePlacement placement, CallbackInfoReturnable<CompletableFuture<List<ChunkPos>>> cir) {
		if (this.paperWorld) {
			cir.setReturnValue(cir.getReturnValue().thenApply(StripStructures::ringPositionsOnStrip));
		}
	}
}
