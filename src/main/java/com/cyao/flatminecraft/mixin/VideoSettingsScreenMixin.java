package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.client.ClientConfig;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//? if >=1.20.5 {
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
//?} else {
/*import net.minecraft.client.gui.screens.VideoSettingsScreen;
*///?}

/** Adds the "2D Camera" button, and in a 2D world the playable width, to Options > Video Settings. */
@Mixin(VideoSettingsScreen.class)
@MixinEnvironment(type = MixinEnvironment.Env.CLIENT)
public abstract class VideoSettingsScreenMixin {
	//? if >=26 {
	/*@Inject(method = "preferenceOptions", at = @At("RETURN"), cancellable = true)
	*///?} else {
	@Inject(method = "options", at = @At("RETURN"), cancellable = true)
	//?}
	private static void addCameraOption(CallbackInfoReturnable<OptionInstance<?>[]> cir) {
		List<OptionInstance<?>> options = new ArrayList<>(Arrays.asList(cir.getReturnValue()));
		options.add(ClientConfig.cameraModeOption());
		if (ClientConfig.canChangePlayableWidth()) {
			options.add(ClientConfig.playableWidthOption());
		}
		cir.setReturnValue(options.toArray(new OptionInstance<?>[0]));
	}
}
