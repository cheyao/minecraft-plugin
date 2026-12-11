package com.cyao.flatminecraft.mixin;
//? if >=26 {

/*import com.cyao.flatminecraft.FlatMinecraft;
import com.cyao.flatminecraft.PlayableWidth;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.gamerules.GameRule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/^* Tells the clients when the playable width game rule changes. ^/
@Mixin(MinecraftServer.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public abstract class MinecraftServerMixin {
	@Inject(method = "onGameRuleChanged", at = @At("TAIL"))
	private <T> void syncPlayableWidth(GameRule<T> rule, T value, CallbackInfo ci) {
		if (rule == PlayableWidth.rule) {
			FlatMinecraft.onPlayableWidthChanged((MinecraftServer) (Object) this);
		}
	}
}
*///?}
