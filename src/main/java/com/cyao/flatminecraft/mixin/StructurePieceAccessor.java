package com.cyao.flatminecraft.mixin;

import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(StructurePiece.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public interface StructurePieceAccessor {
	@Invoker("getWorldZ")
	int flat_minecraft$getWorldZ(int x, int z);
}
