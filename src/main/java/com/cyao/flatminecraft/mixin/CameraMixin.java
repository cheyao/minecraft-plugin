package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.PaperWorld;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
@MixinEnvironment(type = MixinEnvironment.Env.CLIENT)
public class CameraMixin {
	// In a paper world the camera never rotates: it always looks along +Z at the strip, from the -Z side
	@ModifyVariable(method = "setRotation(FF)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
	private float setYaw(float yaw) {
		return PaperWorld.isClientActive() ? 0 : yaw;
	}

	@ModifyVariable(method = "setRotation(FF)V", at = @At("HEAD"), ordinal = 1, argsOnly = true)
	private float setPitch(float pitch) {
		return PaperWorld.isClientActive() ? 0 : pitch;
	}

	// Always detached, so the player gets rendered. In 26+ the camera reads this from Options#getCameraType (see OptionsMixin)
	//? if <26 {
	@ModifyVariable(method = "setup(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;ZZF)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
	private boolean thirdPerson(boolean detached) {
		return detached || PaperWorld.isClientActive();
	}
	//?}

	// Pull the camera further back, without clipping it against blocks
	//? if >=1.20.5 {
	@Inject(method = "getMaxZoom(F)F", at = @At("HEAD"), cancellable = true)
	private void offsetCamera(float maxZoom, CallbackInfoReturnable<Float> cir) {
		if (PaperWorld.isClientActive()) {
			cir.setReturnValue(maxZoom + 5.0f);
		}
	}
	//?} else {
	/*@Inject(method = "getMaxZoom(D)D", at = @At("HEAD"), cancellable = true)
	private void offsetCamera(double maxZoom, CallbackInfoReturnable<Double> cir) {
		if (PaperWorld.isClientActive()) {
			cir.setReturnValue(maxZoom + 5.0);
		}
	}
	*///?}
}
