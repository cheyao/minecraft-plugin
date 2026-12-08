package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.PaperWorld;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Nothing can be placed outside the strip of a paper world: no water or lava flowing out of its edges into the void,
 * no blocks pushed out by pistons. Removing blocks (placing air) is still allowed.
 */
@Mixin(Level.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public abstract class LevelMixin {
	@Inject(method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z", at = @At("HEAD"), cancellable = true)
	private void keepBlocksInStrip(BlockPos pos, BlockState state, int flags, int recursionLeft, CallbackInfoReturnable<Boolean> cir) {
		if (!PaperWorld.isInStrip(pos.getZ()) && !state.isAir() && (Object) this instanceof ServerLevel level && PaperWorld.isPaperWorld(level)) {
			cir.setReturnValue(false);
		}
	}
}
