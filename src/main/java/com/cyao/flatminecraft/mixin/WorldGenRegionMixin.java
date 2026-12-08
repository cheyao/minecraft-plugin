package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.PaperWorld;
import com.cyao.flatminecraft.world.StripStructures;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EndPortalFrameBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Features (trees, ores, ...) and structures are placed through the {@link WorldGenRegion}.
 * In a paper world, drop everything they place outside the strip so nothing floats in front of or behind it.
 */
@Mixin(WorldGenRegion.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public abstract class WorldGenRegionMixin {
	@Shadow
	@Final
	private ServerLevel level;

	@Inject(method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z", at = @At("HEAD"), cancellable = true)
	private void keepBlocksInStrip(BlockPos pos, BlockState state, int flags, int recursionLeft, CallbackInfoReturnable<Boolean> cir) {
		if (PaperWorld.isInStrip(pos.getZ()) || !PaperWorld.isPaperWorld(this.level)) {
			return;
		}
		// The end portal ring is 5 blocks wide, one more than the strip on each side. Keep those frames, already filled
		// with an eye since the player can't reach them.
		if (StripStructures.isPortalFrameRow(pos.getZ()) && state.is(Blocks.END_PORTAL_FRAME)) {
			if (!state.getValue(EndPortalFrameBlock.HAS_EYE)) {
				cir.setReturnValue(((WorldGenRegion) (Object) this).setBlock(pos, state.setValue(EndPortalFrameBlock.HAS_EYE, true), flags, recursionLeft));
			}
			return;
		}
		cir.setReturnValue(false);
	}

	@Inject(method = "addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
	private void keepEntitiesInStrip(Entity entity, CallbackInfoReturnable<Boolean> cir) {
		if (!PaperWorld.isInStrip(Mth.floor(entity.getZ())) && PaperWorld.isPaperWorld(this.level)) {
			cir.setReturnValue(false);
		}
	}
}
