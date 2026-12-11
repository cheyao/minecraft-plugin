package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.PaperWorld;
import com.cyao.flatminecraft.client.ClientConfig;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Options.class)
@MixinEnvironment(type = MixinEnvironment.Env.CLIENT)
public class OptionsMixin {
	@Inject(method = "getCameraType", at = @At("HEAD"), cancellable = true)
	private void forceThirdPerson(CallbackInfoReturnable<CameraType> cir) {
		if (PaperWorld.isClientActive() && ClientConfig.cameraMode().forceThirdPerson) {
			cir.setReturnValue(CameraType.THIRD_PERSON_BACK);
		}
	}
}
