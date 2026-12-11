package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.PaperWorld;
import com.cyao.flatminecraft.client.AngledCamera;
import com.cyao.flatminecraft.client.CameraMode;
import com.cyao.flatminecraft.client.ClientConfig;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
@MixinEnvironment(type = MixinEnvironment.Env.CLIENT)
public class CameraMixin {
	// With a fixed camera mode, the camera ignores the mouse and keeps the mode's angle. Yaw 0 looks along +Z at the strip,
	// from the -Z side.
	@ModifyVariable(method = "setRotation(FF)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
	private float setYaw(float yaw) {
		if (!isFixed()) {
			return yaw;
		}
		return ClientConfig.cameraMode() == CameraMode.ANGLED ? AngledCamera.yaw() : ClientConfig.cameraMode().yaw;
	}

	@ModifyVariable(method = "setRotation(FF)V", at = @At("HEAD"), ordinal = 1, argsOnly = true)
	private float setPitch(float pitch) {
		return isFixed() ? ClientConfig.cameraMode().pitch : pitch;
	}

	@Unique
	private static boolean isFixed() {
		return PaperWorld.isClientActive() && ClientConfig.cameraMode().fixed;
	}

	// Always detached, so the player gets rendered. In 26+ the camera reads this from Options#getCameraType (see OptionsMixin)
	//? if <26 {
	@ModifyVariable(method = "setup(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;ZZF)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
	private boolean thirdPerson(boolean detached) {
		return detached || (PaperWorld.isClientActive() && ClientConfig.cameraMode().forceThirdPerson);
	}
	//?}

	// With a fixed camera, pull it further back to show more of the strip, without clipping it against blocks
	//? if >=1.20.5 {
	@Inject(method = "getMaxZoom(F)F", at = @At("HEAD"), cancellable = true)
	private void offsetCamera(float maxZoom, CallbackInfoReturnable<Float> cir) {
		if (isFixed()) {
			cir.setReturnValue(maxZoom + 5.0f);
		}
	}
	//?} else {
	/*@Inject(method = "getMaxZoom(D)D", at = @At("HEAD"), cancellable = true)
	private void offsetCamera(double maxZoom, CallbackInfoReturnable<Double> cir) {
		if (isFixed()) {
			cir.setReturnValue(maxZoom + 5.0);
		}
	}
	*///?}
}
