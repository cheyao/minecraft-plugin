package com.cyao.flatminecraft.mixin;

import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(StructurePiecesBuilder.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public interface StructurePiecesBuilderAccessor {
	@Accessor("pieces")
	List<StructurePiece> flat_minecraft$getPieces();
}
